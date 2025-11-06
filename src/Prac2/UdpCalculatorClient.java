package Prac2;

import java.net.*;
import java.io.*;
import java.util.Scanner;

public class UdpCalculatorClient {
    public static void main(String[] args) throws IOException {
        DatagramSocket clientSocket = new DatagramSocket();
        InetAddress IPAddress = InetAddress.getLocalHost();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Enter operation (add/sub/mul/div) and two numbers or 'exit': ");
            String input = sc.nextLine();
            if (input.equals("exit")) break;

            byte[] sendData = input.getBytes();
            DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, IPAddress, 9876);
            clientSocket.send(sendPacket);

            byte[] receiveData = new byte[1024];
            DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
            clientSocket.receive(receivePacket);
            String result = new String(receivePacket.getData(), 0, receivePacket.getLength());
            System.out.println("Result: " + result);
        }
        clientSocket.close();
    }
}
