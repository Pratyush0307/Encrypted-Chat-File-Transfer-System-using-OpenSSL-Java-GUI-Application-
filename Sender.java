package src;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Sender {
    public static void sendFile(String encryptedFilePath, String ip, int port) throws IOException {
        try (Socket socket = new Socket(ip, port);
             OutputStream out = socket.getOutputStream()) {
            Files.copy(Paths.get(encryptedFilePath), out);
        }
    }
}
