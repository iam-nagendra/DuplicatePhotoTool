# DuplicatePhotoTool
Java Swing app to segregate duplicate photos
# Duplicate Photo Segregator

A lightweight Java Swing application that scans a folder for duplicate photos and moves them into a separate `duplicates` folder. It uses MD5 hashing to detect identical files based on content.

## 🚀 Features

- Select any folder using a GUI file chooser
- Detect duplicate images using file checksum
- Automatically move duplicates to a `duplicates` subfolder
- Simple and intuitive interface

## 🛠 Technologies Used

- Java SE 8+
- Swing (GUI)
- MD5 hashing (via `MessageDigest`)
- IntelliJ IDEA / VS Code (recommended IDEs)

## 📦 How to Run

### Option 1: Compile and Run Manually

```bash
javac DuplicatePhotoGUI.java
java DuplicatePhotoGUI
