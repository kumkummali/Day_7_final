
import java.net.*;
import java.util.Scanner;

public class SquareClient {

    public static void main(String[] args) {

        try {
            DatagramSocket socket =
                    new DatagramSocket();

            InetAddress address =
                    InetAddress.getByName("localhost");

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter a number: ");
            int number = sc.nextInt();

            byte[] sendData =
                    String.valueOf(number).getBytes();

            DatagramPacket sendPacket =
                    new DatagramPacket(
                        sendData,
                        sendData.length,
                        address,
                        5003
                    );

            socket.send(sendPacket);

            byte[] receiveData = new byte[1024];

            DatagramPacket receivePacket =
                    new DatagramPacket(
                        receiveData,
                        receiveData.length
                    );

            socket.receive(receivePacket);

            String result = new String(
                    receivePacket.getData(),
                    0,
                    receivePacket.getLength()
            );

            System.out.println(
                    "Square received from server: " + result
            );

            socket.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
