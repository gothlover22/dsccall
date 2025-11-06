package prac3;

import java.net.*;
import java.util.Scanner;

public class DateTimeClient {
    public static void main(String[] args) throws Exception {
        DatagramSocket clientSocket = new DatagramSocket();
        InetAddress IPAddress = InetAddress.getLocalHost();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Enter (date/time/q): ");
            String input = scanner.nextLine();	
            byte[] sendData = input.getBytes();
            DatagramPacket sendPacket = new DatagramPacket(
                    sendData, sendData.length, IPAddress, 5000);
            clientSocket.send(sendPacket);

            byte[] receiveData = new byte[1024];
            DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
            clientSocket.receive(receivePacket);
            String response = new String(receivePacket.getData(), 0, receivePacket.getLength());
            System.out.println("Server: " + response);

            if (input.equalsIgnoreCase("q")) {
                break;
            }
        }
        clientSocket.close();
    }
}
