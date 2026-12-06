package javaIO;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class NetworkIO {

    public static void main(String[] args) throws IOException {

        // Server — listens on port 8080
        ServerSocket serverSocket = new ServerSocket(8080);
        System.out.println("Server waiting for connection...");

        Socket clientSocket = serverSocket.accept(); // blocks until a client connects
        System.out.println("Client connected!");

        // Reading from network — same as reading from console/file
        BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

        // Writing to network — same as writing to console/file
        PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

        String message;
        while ((message = in.readLine()) != null) {
            System.out.println("Received: " + message);
            out.println("Echo: " + message); // send response back to client
        }

        in.close();
        out.close();
        clientSocket.close();
        serverSocket.close();
    }
}
