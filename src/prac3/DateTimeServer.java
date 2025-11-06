package prac3;

import java.net.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateTimeServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket serverSocket = new DatagramSocket(5000);
        byte[] receiveData = new byte[1024];
        byte[] sendData;

        System.out.println("Server started...");
        while (true) {
            DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
            serverSocket.receive(receivePacket);
            String command = new String(receivePacket.getData(), 0, receivePacket.getLength()).trim();
            String response;

            if (command.equalsIgnoreCase("date")) {
                response = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
            } else if (command.equalsIgnoreCase("time")) {
                response = new SimpleDateFormat("HH:mm:ss").format(new Date());
            } else if (command.equalsIgnoreCase("q")) {
                response = "Closing programme. Goodbye!";
                // Send closing message before stopping
                sendData = response.getBytes();
                DatagramPacket sendPacket = new DatagramPacket(
                        sendData, sendData.length,
                        receivePacket.getAddress(), receivePacket.getPort());
                serverSocket.send(sendPacket);
                break;
            } else {
                response = "Invalid request";
            }

            sendData = response.getBytes();
            DatagramPacket sendPacket = new DatagramPacket(
                    sendData, sendData.length,
                    receivePacket.getAddress(), receivePacket.getPort());
            serverSocket.send(sendPacket);
        }
        serverSocket.close();
    }
}
