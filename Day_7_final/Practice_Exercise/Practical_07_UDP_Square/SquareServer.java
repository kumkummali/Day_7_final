
import java.net.*;

public class SquareServer {

    public static void main(String[] args) {

        try {
            DatagramSocket socket =
                    new DatagramSocket(5003);

            System.out.println("Square Server Started...");
            System.out.println("Waiting for number...");

            byte[] receiveData = new byte[1024];

            DatagramPacket receivePacket =
                    new DatagramPacket(
                        receiveData,
                        receiveData.length
                    );

            socket.receive(receivePacket);

            String data = new String(
                    receivePacket.getData(),
                    0,
                    receivePacket.getLength()
            );

            int number = Integer.parseInt(data.trim());

            int square = number * number;

            System.out.println("Received Number: " + number);
            System.out.println("Square: " + square);

            String result = String.valueOf(square);

            byte[] sendData = result.getBytes();

            DatagramPacket sendPacket =
                    new DatagramPacket(
                        sendData,
                        sendData.length,
                        receivePacket.getAddress(),
                        receivePacket.getPort()
                    );

            socket.send(sendPacket);

            System.out.println("Result sent to client.");

            socket.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

