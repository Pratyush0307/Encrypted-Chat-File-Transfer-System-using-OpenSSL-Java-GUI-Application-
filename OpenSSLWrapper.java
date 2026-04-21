package src;

import java.io.*;

public class OpenSSLWrapper {
    public static void encryptAES(String input, String output, String password) throws Exception {
        ProcessBuilder pb = new ProcessBuilder("openssl", "enc", "-aes-256-cbc", "-salt",
                "-in", input, "-out", output, "-pass", "pass:" + password);
        Process p = pb.start();
        p.waitFor();    
    }

    public static void decryptAES(String input, String output, String password) throws Exception {
        ProcessBuilder pb = new ProcessBuilder("openssl", "enc", "-d", "-aes-256-cbc", "-in",
                input, "-out", output, "-pass", "pass:" + password);
        Process p = pb.start();
        p.waitFor();
    }

   public static void encryptRSA(String inputFile, String outputFile, String publicKey) throws Exception {
    ProcessBuilder pb = new ProcessBuilder("openssl", "pkeyutl", "-encrypt",
        "-pubin", "-inkey", publicKey, "-in", inputFile, "-out", outputFile);
    pb.inheritIO();
    Process p = pb.start();
    p.waitFor();
}

public static void decryptRSA(String inputFile, String outputFile, String privateKey) throws Exception {
    ProcessBuilder pb = new ProcessBuilder("openssl", "pkeyutl", "-decrypt",
        "-inkey", privateKey, "-in", inputFile, "-out", outputFile);
    pb.inheritIO();
    Process p = pb.start();
    p.waitFor();
}

    public static byte[] encryptAES(byte[] data, String password) throws Exception {
        File inputFile = File.createTempFile("aes_input", ".tmp");
        File outputFile = File.createTempFile("aes_encrypted", ".enc");
        try (FileOutputStream fos = new FileOutputStream(inputFile)) {
            fos.write(data);
        }
        encryptAES(inputFile.getAbsolutePath(), outputFile.getAbsolutePath(), password);
        return java.nio.file.Files.readAllBytes(outputFile.toPath());
    }

    public static byte[] decryptAES(byte[] encrypted, String password) throws Exception {
        File inputFile = File.createTempFile("aes_encrypted", ".enc");
        File outputFile = File.createTempFile("aes_decrypted", ".txt");
        try (FileOutputStream fos = new FileOutputStream(inputFile)) {
            fos.write(encrypted);
        }
        decryptAES(inputFile.getAbsolutePath(), outputFile.getAbsolutePath(), password);
        return java.nio.file.Files.readAllBytes(outputFile.toPath());
    }

    public static byte[] encryptRSA(byte[] data, String publicKeyPath) throws Exception {
        File inputFile = File.createTempFile("rsa_input", ".tmp");
        File outputFile = File.createTempFile("rsa_encrypted", ".enc");
        try (FileOutputStream fos = new FileOutputStream(inputFile)) {
            fos.write(data);
        }
        encryptRSA(inputFile.getAbsolutePath(), outputFile.getAbsolutePath(), publicKeyPath);
        return java.nio.file.Files.readAllBytes(outputFile.toPath());
    }

    public static byte[] decryptRSA(byte[] encrypted, String privateKeyPath) throws Exception {
        File inputFile = File.createTempFile("rsa_encrypted", ".enc");
        File outputFile = File.createTempFile("rsa_decrypted", ".txt");
        try (FileOutputStream fos = new FileOutputStream(inputFile)) {
            fos.write(encrypted);
        }
        decryptRSA(inputFile.getAbsolutePath(), outputFile.getAbsolutePath(), privateKeyPath);
        return java.nio.file.Files.readAllBytes(outputFile.toPath());
    }
}
