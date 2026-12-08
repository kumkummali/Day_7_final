
import java.io.*;
import java.net.*;

public class AdditionServer {

    public static void main(String[] args) {

        try {
            ServerSocket server =
                    new ServerSocket(5001);

            System.out.println("Addition Server Started...");
            System.out.println("Waiting for client...");

            Socket socket = server.accept();

            DataInputStream input =
                    new DataInputStream(
                        socket.getInputStream()
                    );

            DataOutputStream output =
                    new DataOutputStream(
                        socket.getOutputStream()
                    );

            int num1 = input.readInt();
            int num2 = input.readInt();

            int sum = num1 + num2;

            System.out.println("First Number: " + num1);
            System.out.println("Second Number: " + num2);

            System.out.println("Sum: " + sum);

            output.writeInt(sum);

            socket.close();
            server.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
