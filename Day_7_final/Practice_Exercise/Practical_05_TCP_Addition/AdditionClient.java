
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class AdditionClient {

    public static void main(String[] args) {

        try {
            Socket socket =
                    new Socket("localhost", 5001);

            Scanner sc = new Scanner(System.in);

            DataOutputStream output =
                    new DataOutputStream(
                        socket.getOutputStream()
                    );

            DataInputStream input =
                    new DataInputStream(
                        socket.getInputStream()
                    );

            System.out.print("Enter first number: ");
            int num1 = sc.nextInt();

            System.out.print("Enter second number: ");
            int num2 = sc.nextInt();

            output.writeInt(num1);
            output.writeInt(num2);
            output.flush();

            int sum = input.readInt();

            System.out.println("Sum from Server: " + sum);

            socket.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
