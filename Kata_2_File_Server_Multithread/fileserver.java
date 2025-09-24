package Kata_2_File_Server_Multithread;

import java.io.File;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.net.ServerSocket;
import java.io.InputStream;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.util.concurrent.Executors;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.IOException;


public class fileserver {
    public static void main(String[] args) {

        int clients = 0; // To finish

        try (ServerSocket serverSocket = new ServerSocket(60000)) {
            System.out.println("Server socket listening on port 60000...");

            while (true) {
                System.out.println("Waiting for a client to connect...");

                // Accept a client connection
                Socket clientSocket = serverSocket.accept();

                ExecutorService executor = Executors.newFixedThreadPool(10);

                executor.execute(new clientThread(clientSocket));
                //new Thread(new clientThread(clientSocket)).start();
                
                System.out.println("Client connected from " + clientSocket.getInetAddress());


            } 

        } catch (IOException e) {
                System.err.println("I/O error with client connection: " + e.getMessage());
                e.printStackTrace();
        }

    }
}
