
import java.io.*;
import java.net.*;

public class TCPServer {

    public static void main(String[] args) {

        try {
            ServerSocket server =
                    new ServerSocket(5000);

            System.out.println("TCP Server Started...");
            System.out.println("Waiting for client...");

            Socket socket = server.accept();

            System.out.println("Client Connected!");

            BufferedReader input =
                    new BufferedReader(
                        new InputStreamReader(
                            socket.getInputStream()
                        )
                    );

            PrintWriter output =
                    new PrintWriter(
                        socket.getOutputStream(), true
                    );

            String message = input.readLine();

            System.out.println("Client: " + message);

            output.println("Message received successfully!");

            socket.close();
            server.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
