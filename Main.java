package src;

import java.io.File;
import java.nio.file.Files;

public class Main {



    public static void main(String[] args) {
        try {
            // Create required directories if they don't exist
            new File("temp").mkdirs();

            // Start receiver in a separate thread
            Thread receiverThread = new Thread(() -> {
                try {
                    System.out.println("Receiver listening on port 5000...");
                    Receiver.receiveFile(5000, "temp/received.enc");
                    System.out.println("File received.");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
            receiverThread.start();

            // Wait for the receiver to start
            Thread.sleep(3000);

            // Encrypt the file
            String inputFile = "original.txt";
            String encryptedFile = "temp/encrypted.enc";
            String password = "mypassword";
            OpenSSLWrapper.encryptAES(inputFile, encryptedFile, password);
            System.out.println("File encrypted.");

            // Try to send the file with retries
            int retries = 3;
            boolean sent = false;

            for (int i = 0; i < retries; i++) {
                try {
                    Sender.sendFile(encryptedFile, "127.0.0.1", 5000);
                    System.out.println("File sent.");
                    sent = true;
                    break;
                } catch (Exception e) {
                    System.err.println("Send attempt " + (i + 1) + " failed: " + e.getMessage());
                    Thread.sleep(1000); // Wait before retrying
                }
            }

            if (!sent) {
                System.err.println("Failed to send file after " + retries + " attempts.");
                return;
            }

            // Wait for the receiver thread to finish
            receiverThread.join();

            // Decrypt the received file
            String receivedFile = "temp/received.enc";
            String decryptedFile = "temp/decrypted.txt";
            OpenSSLWrapper.decryptAES(receivedFile, decryptedFile, password);
            System.out.println("Decryption complete! Output: " + decryptedFile);

            // Print decrypted content
            String result = new String(Files.readAllBytes(new File(decryptedFile).toPath()));
            System.out.println("Decrypted Content:\n" + result);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
