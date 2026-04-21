package src;

import java.io.File;
import java.nio.file.Files;
import javax.swing.*;

public class GUI {
    JFrame frame = new JFrame("Pratyush File Transfer System");
    JTextField ipField = new JTextField("ENTER IP");
    JTextField portField = new JTextField("ENTER PORT");
    JComboBox<String> methodCombo = new JComboBox<>(new String[]{"AES", "RSA"});
    JButton chooseFileBtn = new JButton("Choose File");
    JButton sendBtn = new JButton("Encrypt & Send");
    JButton receiveBtn = new JButton("Listen");
    JTextArea statusArea = new JTextArea();
    File selectedFile;

    // File paths for temp data
    final String tempSendPath = "temp/encrypted.enc";
    final String tempReceivePath = "temp/received.enc";
    final String tempDecryptedPath = "temp/decrypted.txt";

    // Key paths
    final String publicKeyPath = "keys/public.pem";
    final String privateKeyPath = "keys/private.pem";
    final String aesPassword = "mypassword"; // NOTE: Ideally ask user

    public GUI() {
        // Frame setup
        frame.setSize(400, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        ipField.setBounds(20, 20, 150, 25);
        portField.setBounds(200, 20, 150, 25);
        methodCombo.setBounds(20, 60, 330, 25);
        chooseFileBtn.setBounds(20, 100, 330, 25);
        sendBtn.setBounds(20, 140, 330, 25);
        receiveBtn.setBounds(20, 180, 330, 25);
        statusArea.setBounds(20, 220, 330, 70);
        statusArea.setEditable(false);

        frame.add(ipField);
        frame.add(portField);
        frame.add(methodCombo);
        frame.add(chooseFileBtn);
        frame.add(sendBtn);
        frame.add(receiveBtn);
        frame.add(statusArea);

        // Choose File
        chooseFileBtn.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            int result = chooser.showOpenDialog(frame);
            if (result == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
                statusArea.setText("Selected file: " + selectedFile.getName());
            }
        });

        // Encrypt and Send
        sendBtn.addActionListener(e -> {
            try {
                if (selectedFile == null) {
                    statusArea.setText("No file selected!");
                    return;
                }

                String method = (String) methodCombo.getSelectedItem();
                String ip = ipField.getText();
                int port = Integer.parseInt(portField.getText());

                byte[] fileData = Files.readAllBytes(selectedFile.toPath());
                byte[] encryptedData;

                if (method.equals("AES")) {
                    encryptedData = OpenSSLWrapper.encryptAES(fileData, aesPassword);
                } else {
                    encryptedData = OpenSSLWrapper.encryptRSA(fileData, publicKeyPath);
                }

                // Save and send
                Files.write(new File(tempSendPath).toPath(), encryptedData);
                Sender.sendFile(tempSendPath, ip, port);

                statusArea.setText("File encrypted and sent successfully!");

            } catch (Exception ex) {
                ex.printStackTrace();
                statusArea.setText("Error sending file: " + ex.getMessage());
            }
        });

        // Receive and Decrypt
       

        receiveBtn.addActionListener(e -> {
            try {
                String method = (String) methodCombo.getSelectedItem();
                int port = Integer.parseInt(portField.getText());
        
                // Step 1: Receive the encrypted file
                Receiver.receiveFile(port, tempReceivePath);
                byte[] encryptedData = Files.readAllBytes(new File(tempReceivePath).toPath());
                byte[] decryptedData;
        
                // Step 2: Decrypt the file based on selected method (AES or RSA)
                if (method.equals("AES")) {
                    decryptedData = OpenSSLWrapper.decryptAES(encryptedData, aesPassword);
                } else {
                    decryptedData = OpenSSLWrapper.decryptRSA(encryptedData, privateKeyPath);
                }
        
                // Step 3: Write decrypted data to a file
                Files.write(new File(tempDecryptedPath).toPath(), decryptedData);
        
                // Step 4: Read the decrypted content
                String decryptedContent = new String(decryptedData);
        
                // Step 5: Update the status area with the decrypted content (or a preview)
                String previewContent = decryptedContent.length() > 100 ? decryptedContent.substring(0, 100) + "..." : decryptedContent;
                statusArea.setText("File received and decrypted:\n" + previewContent);
        
            } catch (Exception ex) {
                ex.printStackTrace();
                statusArea.setText("Error receiving file: " + ex.getMessage());
            }
        });


        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new GUI();
    }
}
