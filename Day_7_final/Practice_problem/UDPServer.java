package Practice_problem;

import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class UDPServer {

    public static void main(String[] args) {

        try {
            DatagramSocket socket = new DatagramSocket(5000);

            System.out.println("UDP Server Started...");
            System.out.println("Waiting for client message...");

            byte[] receiveData = new byte[1024];

            DatagramPacket receivePacket =
                    new DatagramPacket(
                            receiveData,
                            receiveData.length
                    );

            socket.receive(receivePacket);

            String message = new String(
                    receivePacket.getData(),
                    0,
                    receivePacket.getLength()
            );

            System.out.println("Client: " + message);

            String reply = "Message received: " + message;

            byte[] sendData = reply.getBytes();

            DatagramPacket sendPacket =
                    new DatagramPacket(
                            sendData,
                            sendData.length,
                            receivePacket.getAddress(),
                            receivePacket.getPort()
                    );

            socket.send(sendPacket);

            System.out.println("Reply sent to client.");

            socket.close();

        } catch (Exception e) {
            System.out.println("Server Error: " + e.getMessage());
        }
    }
}
