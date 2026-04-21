package src;

import java.io.IOException;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class Receiver {
    public static void receiveFile(int port, String savePath) throws IOException {
        try (ServerSocket server = new ServerSocket(port);
             Socket client = server.accept();
             InputStream in = client.getInputStream()) {
            Files.copy(in, Paths.get(savePath), StandardCopyOption.REPLACE_EXISTING);
        }
    }
}
