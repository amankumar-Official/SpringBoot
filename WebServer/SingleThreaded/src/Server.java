import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] var0) {
        Server var1 = new Server();

        try {
            var1.run();
        } catch (IOException var3) {
            var3.printStackTrace();
        }

    }

    public void run() throws IOException {
        short var1 = 8010;

        try {
            ServerSocket var2 = new ServerSocket(var1);
            var2.setSoTimeout(10000);

            while(true) {
                System.out.println("Server is listening on port: " + var1);
                Socket var3 = var2.accept();
                System.out.println("Connection accepted from client: " + String.valueOf(var3.getInetAddress()));
                PrintWriter var4 = new PrintWriter(var3.getOutputStream());
                BufferedReader var5 = new BufferedReader(new InputStreamReader(var3.getInputStream()));
                var4.println("Hello from the server");
                var4.close();
                var5.close();
                var3.close();
            }
        } catch (IOException var6) {
            var6.printStackTrace();
        }
    }
}
