package Kata_2_File_Server_Multithread;

import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.io.IOException;


public class fileserver {
    public static void main(String[] args) {

        final int maxClients = 50;  // Maximum number of concurrent clients

        try (ServerSocket serverSocket = new ServerSocket(60000)) {
            System.out.println("Server socket listening on port 60000...");

            // Create a thread pool for handling client connections
            ExecutorService threadPool = Executors.newFixedThreadPool(maxClients);

            while (true) {
                System.out.println("Waiting for a client to connect...");

                // Accept a client connection
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected from " + clientSocket.getInetAddress());
                

                threadPool.execute(new clientThread(clientSocket));
                
            } 

        } catch (IOException e) {
                System.err.println("I/O error with client connection: " + e.getMessage());
                e.printStackTrace();
        }

    }
}
