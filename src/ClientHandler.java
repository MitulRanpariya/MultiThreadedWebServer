package src;

import java.io.*;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ClientHandler implements Runnable {
    private final Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             OutputStream out = socket.getOutputStream()) {

            String line = in.readLine();
            if (line == null || !line.startsWith("GET")) return;

            String[] tokens = line.split(" ");
            String path = tokens[1].equals("/") ? "/index.html" : tokens[1];
            File file = new File("static" + path);

            if (!file.exists()) {
                out.write(("HTTP/1.1 404 Not Found\r\n\r\n404 File Not Found").getBytes());
                Logger.log("404 Not Found: " + path);
            } else {
                String mime = MimeTypes.getMime(path);
                byte[] content = Files.readAllBytes(Paths.get(file.getPath()));
                out.write(("HTTP/1.1 200 OK\r\nContent-Type: " + mime + "\r\n\r\n").getBytes());
                out.write(content);
                Logger.log("200 OK: " + path);
                Logger.log("Thread: " + Thread.currentThread().getName() + " handling " + socket.getInetAddress());
            }
        } catch (IOException e) {
            Logger.log("Error handling client: " + e.getMessage());
        }
    }
}
