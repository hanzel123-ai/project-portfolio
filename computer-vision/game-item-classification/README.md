# Game item image classification

Compare VGG16, GoogLeNet and ResNet50 on CS:GO item images. The inspected dataset has 33 classes, 827 training images and 66 test images, each 512 by 384 pixels. The archived course report says 34 classes; the counts here are based on the class directories.

The images are included under `Train/<class>/` and `Test/<class>/` next to `main.py`. Install the packages imported by the training script and run `python main.py` from the repository root. The saved plots and course report document the original experiment.

The script uses test accuracy for early stopping and architecture selection. The report's 100% figure therefore does not measure generalisation on an independent holdout set.
