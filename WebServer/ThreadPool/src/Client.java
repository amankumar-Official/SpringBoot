import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;

public class Client {

    public static void main(String[] args) throws InterruptedException {
        Client client = new Client();
        for (int i = 0; i < 100; i++) {
            Thread thread = new Thread(client.getRunnable());
            thread.start();
            Thread.sleep(50);
        }
    }
    public Runnable getRunnable() {
        return new Runnable() {
            @Override
            public void run() {
                int port = 8010;

                try {
                    InetAddress address = InetAddress.getByName("localhost");
                    try (
                            Socket socket = new Socket(address, port);
                            PrintWriter toSocket =
                                    new PrintWriter(
                                            socket.getOutputStream(),
                                            true);
                            BufferedReader fromSocket =
                                    new BufferedReader(
                                            new InputStreamReader(
                                                    socket.getInputStream()));
                    ) {
                        toSocket.println(
                                "Hello from client: "
                                        + socket.getLocalSocketAddress());
                        String line;
                        while ((line = fromSocket.readLine()) != null) {
                            System.out.println(
                                    "Response from server: " + line);
                        }
                    }
                } catch (java.net.SocketException e) {
                    System.out.println("Connection closed by server");
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        };
    }
}