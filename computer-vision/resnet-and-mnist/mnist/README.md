# MNIST softmax regression in NumPy

A ten-class handwritten digit classifier trained with mini-batch gradient descent and cross-entropy. The script reads IDX images and labels and splits the training set into 50,000 training and 10,000 validation examples. The two PNGs show training loss and validation accuracy.

Install NumPy and Matplotlib. Place the four uncompressed MNIST IDX files (`train-images-idx3-ubyte`, `train-labels-idx1-ubyte`, `t10k-images-idx3-ubyte`, `t10k-labels-idx1-ubyte`) beside the script. Run `python train_mnist.py` from that directory.
