package Prac2;

import java.net.*;
import java.io.*;

public class UdpCalculatorServer {
    public static void main(String[] args) throws IOException {
        DatagramSocket serverSocket = new DatagramSocket(9876);
        byte[] receiveData = new byte[1024];
        byte[] sendData;

        System.out.println("Server is running...");
        while (true) {
            DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
            serverSocket.receive(receivePacket);
            String request = new String(receivePacket.getData(), 0, receivePacket.getLength());
            String[] parts = request.trim().split(" ");
            String result;

            if (parts.length < 3) {
                result = "Invalid Input";
            } else {
                String op = parts[0];
                int a = Integer.parseInt(parts[1]);
                int b = Integer.parseInt(parts[2]);

                switch (op) {
                    case "add": result = "" + (a + b); break;
                    case "sub": result = "" + (a - b); break;
                    case "mul": result = "" + (a * b); break;
                    case "div": result = (b != 0) ? "" + (a / b) : "Divide by zero"; break;
                    default: result = "Unknown operation"; break;
                }
            }

            sendData = result.getBytes();
            InetAddress clientAddress = receivePacket.getAddress();
            int clientPort = receivePacket.getPort();
            DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, clientAddress, clientPort);
            serverSocket.send(sendPacket);
        }
    }
}
