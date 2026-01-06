# Proxy Pattern Implementation

This project demonstrates a simple implementation of the Proxy design pattern in Java.

## Overview

The Proxy pattern provides a surrogate or placeholder for another object to control access to it. In this example, we implement a Virtual Proxy for lazy loading of images.

## Classes

- **Image.java**: Interface defining the `display()` method.
- **RealImage.java**: The real subject that simulates loading an image from disk.
- **ProxyImage.java**: The proxy that controls access to RealImage, implementing lazy loading.
- **Main.java**: Tests the proxy pattern by creating a ProxyImage and calling display() multiple times.

## How to Run

1. Compile the Java files:
   ```
   javac src/main/java/rabih/rajaa/*.java
   ```

2. Run the program:
   ```
   java -cp src/main/java rabih.rajaa.Main
   ```

## Expected Output

```
Testing Proxy Pattern:
First display:
Loading test_image.jpg from disk
Displaying test_image.jpg
Second display:
Displaying test_image.jpg
```

The first call to `display()` loads the image from disk, while the second call uses the cached image without reloading.

## Pattern Benefits

- **Lazy Loading**: The real object is only created when needed.
- **Access Control**: The proxy can add additional logic before delegating to the real object.
- **Caching**: Reduces expensive operations by caching results.
