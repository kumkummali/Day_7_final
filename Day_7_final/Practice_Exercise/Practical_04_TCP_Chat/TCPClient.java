
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class TCPClient {

    public static void main(String[] args) {

        try {
            Socket socket =
                    new Socket("localhost", 5000);

            Scanner sc = new Scanner(System.in);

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

            System.out.print("Enter message: ");
            String message = sc.nextLine();

            output.println(message);

            String reply = input.readLine();

            System.out.println("Server: " + reply);

            socket.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
