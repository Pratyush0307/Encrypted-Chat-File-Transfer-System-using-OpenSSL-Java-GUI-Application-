# 🔐 Encrypted Chat File Transfer System using OpenSSL

## 📌 Overview

This project is a secure peer-to-peer file transfer application that ensures safe communication using end-to-end encryption. It allows users to send and receive files over a network using strong cryptographic techniques implemented via OpenSSL and Java.

The system supports both **AES (symmetric encryption)** and **RSA (asymmetric encryption)**, giving flexibility based on use case and security requirements.

---

## 🚀 Features

* 🔒 End-to-end encrypted file transfer
* 🔁 Supports both AES and RSA encryption
* 🌐 Peer-to-peer communication using Java Sockets
* ⚡ Multi-threaded architecture for simultaneous send/receive
* 🖥️ User-friendly GUI built with Java Swing
* 📊 Real-time status logs (file sent, decryption success, errors)
* 🔑 Secure authentication using shared keys or private keys

---

## 🛠️ Tech Stack

* **Language:** Java (JDK 17+)
* **GUI:** Java Swing, AWT
* **Security:** OpenSSL (AES, RSA)
* **Networking:** Java Socket Programming
* **Process Handling:** ProcessBuilder API

---

## ⚙️ How It Works

1. User selects encryption type (AES or RSA) from GUI
2. Sender inputs receiver IP and port
3. File is encrypted using OpenSSL
4. Encrypted file is transmitted over socket connection
5. Receiver decrypts file using shared password (AES) or private key (RSA)

---

## ▶️ How to Run

1. Install Java (JDK 17+) and verify:

   ```
   java -version
   javac -version
   ```

2. Install OpenSSL and ensure it is available in PATH:

   ```
   openssl version
   ```

3. Open a terminal in the project root (same folder as `GUI.java`).

4. Compile all Java files into an output directory (required because files use `package src;`):

   ```
   mkdir out
   javac -d out *.java
   ```

5. Run the Swing GUI:

   ```
   java -cp out src.GUI
   ```

6. In the GUI, to test locally on one machine:
   - Start the receiver first: select method, set port (for example `5000`), click **Listen**.
   - On sender side: choose file, set IP to `127.0.0.1`, same port, then click **Encrypt & Send**.

7. Optional: run the console demo flow instead of GUI:

   ```
   java -cp out src.Main
   ```

---

## 📸 Screenshots

![alt text](image.png)

---

## 🔐 Security Concepts Used

* AES (Advanced Encryption Standard)
* RSA Encryption
* Secure Key Exchange
* Data Integrity Verification

---

## 📌 Future Improvements

* Add file integrity checks (hash verification)
* Improve UI/UX
* Add secure key exchange protocol
* Support large file transfers with chunking

---

## 👨‍💻 Author

Pratyush Mohanty
