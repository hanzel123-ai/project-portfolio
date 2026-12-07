
import torch
import torch.nn as nn
import torch.optim as optim
from torchvision import datasets, transforms
from torch.utils.data import DataLoader
import matplotlib.pyplot as plt
import pandas as pd
import seaborn as sns
from sklearn.metrics import confusion_matrix
import random

from vgg16 import VGG16
from resnet50 import ResNet50
from googlenet import GoogleNet

def show_predictions(model, dataloader, class_names, device, num_images=6):
    model.eval()
    images_shown = 0
    plt.figure(figsize=(15, 8))
    with torch.no_grad():
        for inputs, labels in dataloader:
            inputs = inputs.to(device)
            outputs = model(inputs)
            _, preds = torch.max(outputs, 1)

            for j in range(inputs.size(0)):
                if images_shown >= num_images:
                    break
                img = inputs[j].cpu()
                img = img.permute(1, 2, 0) * torch.tensor([0.229, 0.224, 0.225]) + torch.tensor([0.485, 0.456, 0.406])
                img = img.clip(0, 1)

                plt.subplot(2, 3, images_shown + 1)
                plt.imshow(img)
                plt.title(f"Pred: {class_names[preds[j]]}")
                plt.axis('off')
                images_shown += 1
            if images_shown >= num_images:
                break
    plt.tight_layout()
    plt.show()

def collect_predictions(model, dataloader, class_names, device):
    model.eval()
    y_true = []
    y_pred = []
    with torch.no_grad():
        for inputs, labels in dataloader:
            inputs = inputs.to(device)
            outputs = model(inputs)
            _, preds = torch.max(outputs, 1)
            y_true.extend(labels.cpu().numpy())
            y_pred.extend(preds.cpu().numpy())
    return y_true, y_pred

def main():
    train_dir = "./Train"
    test_dir = "./Test"
    batch_size = 16
    num_epochs = 30
    random.seed(42)

    transform = transforms.Compose([
        transforms.Resize((224, 224)),
        transforms.ToTensor(),
        transforms.Normalize(mean=[0.485, 0.456, 0.406],
                             std=[0.229, 0.224, 0.225])
    ])

    train_dataset = datasets.ImageFolder(root=train_dir, transform=transform)
    train_loader = DataLoader(train_dataset, batch_size=batch_size, shuffle=True, num_workers=2)
    test_dataset = datasets.ImageFolder(root=test_dir, transform=transform)
    test_loader = DataLoader(test_dataset, batch_size=batch_size, shuffle=False, num_workers=2)

    num_classes = len(train_dataset.classes)
    print("Detected classes:", train_dataset.classes)
    print("Number of classes:", num_classes)

    device = torch.device("cuda" if torch.cuda.is_available() else "cpu")
    print("Using device:", device)

    models_to_train = {
        "VGG16": VGG16(num_classes=num_classes),
        "ResNet50": ResNet50(num_classes=num_classes),
        "GoogleNet": GoogleNet(num_classes=num_classes)
    }

    criterion = nn.CrossEntropyLoss()
    val_accuracies = {}
    history = {}
    patience = 5
    min_delta = 0.001
    warmup_epochs = 5

    for name, model in models_to_train.items():
        print(f"\n============= Training {name} =============")
        model = model.to(device)
        optimizer = optim.SGD(model.parameters(), lr=0.001, momentum=0.9)
        best_acc = 0.0
        trigger_times = 0
        epoch_train_accs = []
        epoch_test_accs = []

        for epoch in range(num_epochs):
            model.train()
            correct = 0
            total = 0
            running_loss = 0.0

            for inputs, labels in train_loader:
                inputs, labels = inputs.to(device), labels.to(device)
                optimizer.zero_grad()
                outputs = model(inputs)
                loss = criterion(outputs, labels)
                loss.backward()
                optimizer.step()

                running_loss += loss.item() * inputs.size(0)
                _, predicted = torch.max(outputs, 1)
                total += labels.size(0)
                correct += (predicted == labels).sum().item()

            epoch_loss = running_loss / len(train_dataset)
            train_acc = correct / total
            epoch_train_accs.append(train_acc)

            model.eval()
            correct_test = 0
            total_test = 0
            with torch.no_grad():
                for inputs, labels in test_loader:
                    inputs, labels = inputs.to(device), labels.to(device)
                    outputs = model(inputs)
                    _, predicted = torch.max(outputs, 1)
                    total_test += labels.size(0)
                    correct_test += (predicted == labels).sum().item()

            test_acc = correct_test / total_test
            epoch_test_accs.append(test_acc)

            print(f"Epoch {epoch+1}/{num_epochs} | Loss: {epoch_loss:.4f} | Train Acc: {train_acc:.4f} | Test Acc: {test_acc:.4f}")

            if epoch >= warmup_epochs:
                if (test_acc - best_acc) > min_delta:
                    best_acc = test_acc
                    trigger_times = 0
                else:
                    trigger_times += 1
                    if trigger_times >= patience:
                        print("Early stopping!")
                        break
            else:
                if test_acc > best_acc:
                    best_acc = test_acc

        history[name] = {"train_acc": epoch_train_accs, "test_acc": epoch_test_accs}
        val_accuracies[name] = best_acc
        torch.save(model.state_dict(), f"{name}_final.pth")
        print(f"Finished training {name} — saved as {name}_final.pth")

    # Plot accuracy curves
    plt.figure(figsize=(12, 6))
    for name in history:
        plt.plot(history[name]["train_acc"], label=f"{name} Train")
        plt.plot(history[name]["test_acc"], linestyle="--", label=f"{name} Test")
    plt.xlabel("Epoch")
    plt.ylabel("Accuracy")
    plt.title("Train vs Test Accuracy")
    plt.legend()
    plt.grid(True)
    plt.tight_layout()
    plt.show()

    best_model_name = max(val_accuracies, key=val_accuracies.get)
    print(f"\nBest model is: {best_model_name} with Test Acc: {val_accuracies[best_model_name]:.4f}")
    best_model = models_to_train[best_model_name]

    show_predictions(best_model, test_loader, train_dataset.classes, device)

    y_true, y_pred = collect_predictions(best_model, test_loader, train_dataset.classes, device)
    y_true_train, y_pred_train = collect_predictions(best_model, train_loader, train_dataset.classes, device)

    cm_train = confusion_matrix(y_true_train, y_pred_train)
    plt.figure(figsize=(8, 6))
    sns.heatmap(cm_train, annot=True, fmt='d', cmap='Greens',
                xticklabels=train_dataset.classes,
                yticklabels=train_dataset.classes)
    plt.xlabel('Predicted Label')
    plt.ylabel('True Label')
    plt.title(f'Confusion Matrix on Train Set ({best_model_name})')
    plt.tight_layout()
    plt.show()

    cm = confusion_matrix(y_true, y_pred)
    plt.figure(figsize=(8, 6))
    sns.heatmap(cm, annot=True, fmt='d', cmap='Blues',
                xticklabels=train_dataset.classes,
                yticklabels=train_dataset.classes)
    plt.xlabel('Predicted Label')
    plt.ylabel('True Label')
    plt.title(f'Confusion Matrix on Test Set ({best_model_name})')
    plt.tight_layout()
    plt.show()

if __name__ == "__main__":
    main()
