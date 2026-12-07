# -*- coding: utf-8 -*-
import numpy as np
import struct
import matplotlib.pyplot as plt
import os

print(os.getcwd())
def readMNISTdata():
    with open('t10k-images-idx3-ubyte', 'rb') as f:
        magic, size = struct.unpack(">II", f.read(8))
        nrows, ncols = struct.unpack(">II", f.read(8))
        test_data = np.fromfile(f, dtype=np.dtype(np.uint8).newbyteorder('>'))
        test_data = test_data.reshape((size, nrows*ncols))

    with open('t10k-labels-idx1-ubyte', 'rb') as f:
        magic, size = struct.unpack(">II", f.read(8))
        test_labels = np.fromfile(
            f, dtype=np.dtype(np.uint8).newbyteorder('>'))
        test_labels = test_labels.reshape((size, 1))

    with open('train-images-idx3-ubyte', 'rb') as f:
        magic, size = struct.unpack(">II", f.read(8))
        nrows, ncols = struct.unpack(">II", f.read(8))
        train_data = np.fromfile(f, dtype=np.dtype(np.uint8).newbyteorder('>'))
        train_data = train_data.reshape((size, nrows*ncols))

    with open('train-labels-idx1-ubyte', 'rb') as f:
        magic, size = struct.unpack(">II", f.read(8))
        train_labels = np.fromfile(
            f, dtype=np.dtype(np.uint8).newbyteorder('>'))
        train_labels = train_labels.reshape((size, 1))

    # augmenting a constant feature of 1 (absorbing the bias term)
    train_data = np.concatenate(
        (np.ones([train_data.shape[0], 1]), train_data), axis=1)
    test_data = np.concatenate(
        (np.ones([test_data.shape[0], 1]),  test_data), axis=1)
    _random_indices = np.arange(len(train_data))
    np.random.shuffle(_random_indices)
    train_labels = train_labels[_random_indices]
    train_data = train_data[_random_indices]

    X_train = train_data[:50000] / 256
    t_train = train_labels[:50000]

    X_val = train_data[50000:] / 256
    t_val = train_labels[50000:]

    return X_train, t_train, X_val, t_val, test_data / 256, test_labels


def softmax(z):
    z -= np.max(z, axis=1, keepdims=True)
    exp_z = np.exp(z)
    return exp_z/np.sum(exp_z, axis=1, keepdims=True)

def one_hot(t, num_classes):
    #t = t.flatten().astype(int)
    t = np.asarray(t, dtype=int).reshape(-1)
    return np.eye(num_classes)[t]

def predict(X, W, t=None):
    # X_new: Nsample x (d+1)
    # W: (d+1) x K

    # TODO Your code here
    logits = X @ W
    y = softmax(logits)
    t_hat = np.argmax(y, axis=1)
    loss = None
    acc = None
    if t is not None:
        t = np.asarray(t).flatten().astype(int)
        T = one_hot(t, y.shape[1])
        eps = 1e-16
        log_y = np.log(np.clip(y, eps, 1.0))
        loss = -np.sum(T * log_y) / X.shape[0]
        acc = np.mean(t_hat == t)

    return y, t_hat, loss, acc


def train(X_train, y_train, X_val, t_val):
    global alpha, batch_size, MaxEpoch, decay
    N_train, D = X_train.shape
    N_class = 10
    W = np.zeros((D, N_class))
    N_val = X_val.shape[0]
    train_losses = []
    valid_accs = []

    best_acc = 0
    best_epoch = 0
    W_best = None
    for epoch in range(MaxEpoch):
        indices = np.random.permutation(N_train)
        X_train = X_train[indices]
        y_train = y_train[indices]
        for start in range(0, N_train, batch_size):
            end = start + batch_size
            xb = X_train[start:end]
            tb = y_train[start:end]
            T = one_hot(tb,N_class)

            y, _, _, _ = predict(xb, W)
            wd = xb.T @ (y - T) / xb.shape[0] + decay * W
            W -= alpha * wd
        _, _, train_loss, _ = predict(X_train, W, y_train)
        _, _, _, valid_acc = predict(X_val, W, t_val)
        train_losses.append(train_loss)
        valid_accs.append(valid_acc)
        if valid_acc > best_acc:
            best_epoch = epoch
            best_acc = valid_acc
            W_best = W
        print(f"Epoch {epoch+1:02d}: TrainLoss:{train_loss:0.4f}, ValidAccuracy:{valid_acc:0.4f}")
    # TODO Your code here

    return best_epoch, best_acc,  W_best, train_losses, valid_accs


##############################
# Main code starts here
X_train, t_train, X_val, t_val, X_test, t_test = readMNISTdata()


print(X_train.shape, t_train.shape, X_val.shape,
      t_val.shape, X_test.shape, t_test.shape)


N_class = 10

alpha = 0.1      # learning rate
batch_size = 100    # batch size
MaxEpoch = 50        # Maximum epoch
decay = 0.          # weight decay


# TODO: report 3 number, plot 2 curves
epoch_best, acc_best,  W_best, train_losses, valid_accs = train(X_train, t_train, X_val, t_val)
_, _, _, acc_test = predict(X_test, W_best, t_test)
print("\nBest epoch:", epoch_best)
print(f"Best accuracy:{acc_best:.4f}")
print(f"Validation accuracy:{acc_test:.4f}")

plt.figure()
plt.plot(train_losses, label='Train Loss')
plt.xlabel('Epoch')
plt.ylabel('Cross Entropy')
plt.title('Train Loss Curve')
plt.legend()
plt.savefig('train_loss_curve.png')

plt.figure()
plt.plot(valid_accs, label='Valid Accuracy')
plt.xlabel('Epoch')
plt.ylabel('Accuracy')
plt.title('Valid Accuracy Curve')
plt.legend()
plt.savefig('val_accuracy_curve.png')
