package Prac1;

import  java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
	public static void main(String args[]) {
		try(ServerSocket serverSocket = new ServerSocket(5000)){
			System.out.println("Server Started Waiting for Connection ......");
			Socket clientSocket = serverSocket.accept();
			System.out.println("Client Connected !");
			
			BufferedReader input =  new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
			PrintWriter output = new PrintWriter(clientSocket.getOutputStream(),true);
			
			String message = input.readLine();
			System.out.println("Received : "+ message);
			output.println("Hello from Server !!");
			
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
}
