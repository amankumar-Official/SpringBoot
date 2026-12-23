import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {

    private final ExecutorService threadPool;
    public Server(int poolSize) {
        this.threadPool = Executors.newFixedThreadPool(poolSize);
    }

    public static void main(String[] args) {
        int port = 8010;
        int poolSize = 100;
        Server server = new Server(poolSize);

        try {
            ServerSocket serverSocket = new ServerSocket(port);
            System.out.println("Server listening on port: " + port);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                server.threadPool.execute(() -> server.handleClient(clientSocket));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void handleClient(Socket clientSocket) {

        try (
                PrintWriter writer =
                        new PrintWriter(clientSocket.getOutputStream(), true);
        ) {
            String filePath = "/Users/amankumar/PROJECTS/WebServer/ThreadPool/src/data.txt";
            String content = new String(Files.readAllBytes(Paths.get(filePath)));

            writer.println(content);
            System.out.println("File sent to client");

            writer.flush();
            clientSocket.shutdownOutput();
            clientSocket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}