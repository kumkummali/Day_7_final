
import java.net.*;
import java.util.Scanner;

public class UDPClient {

    public static void main(String[] args) {

        try {
            DatagramSocket socket =
                    new DatagramSocket();

            InetAddress address =
                    InetAddress.getByName("localhost");

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter message: ");
            String message = sc.nextLine();

            byte[] sendData = message.getBytes();

            DatagramPacket sendPacket =
                    new DatagramPacket(
                        sendData,
                        sendData.length,
                        address,
                        5002
                    );

            socket.send(sendPacket);

            byte[] receiveData = new byte[1024];

            DatagramPacket receivePacket =
                    new DatagramPacket(
                        receiveData,
                        receiveData.length
                    );

            socket.receive(receivePacket);

            String reply = new String(
                    receivePacket.getData(),
                    0,
                    receivePacket.getLength()
            );

            System.out.println("Server: " + reply);

            socket.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
