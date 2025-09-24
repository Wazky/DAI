package Kata_2_File_Server_Multithread;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class clientThread implements Runnable {
    
    private Socket clientSocket;
    private String folderPath = "inputs"; // Folder where files are stored

    public clientThread(Socket socket) {
        this.clientSocket = socket;
    }

    @Override
    public void run() {
        try (InputStream in = clientSocket.getInputStream();
            OutputStream out =clientSocket.getOutputStream();) {
            // Input Output streams from the client socket

            // Apply wrappers to the streams for easier handling
            DataInputStream reader = new DataInputStream(in);
            DataOutputStream writer = new DataOutputStream(out);

            // Recieve file name requested from the client
            String fileName = reader.readUTF();
            File requestedFile = new File(folderPath, fileName);
            // Send file not found message if the file does not exist or is a directory
            if (!requestedFile.exists() || requestedFile.isDirectory()) {
                writer.writeUTF("ERROR: " + fileName + " not found on server. Connection closing.");
                writer.flush();
                clientSocket.close(); // Close the client socket
            }

            // If the file exists, send an OK message
            System.out.println("File " + fileName + " requested by client and exists on server.");
            writer.writeUTF("OK_FILE_EXISTS: " + fileName + " found on server.");
            writer.flush();
            // Send the file size
            System.out.println("Sending file size to client...");
            long fileSize = requestedFile.length();
            writer.writeUTF("FILE_SIZE: " + fileSize);
            writer.flush();

            System.out.println("Sending file data to client...");
            // Send the file data
                // Create a FileInputStream to read the file
            try (FileInputStream fileIn = new FileInputStream(requestedFile)) {
                byte[] buffer = new byte[4096];
                int bytesRead;

                // Read the file and send its data to the client
                while ((bytesRead = fileIn.read(buffer)) != -1) {
                    System.out.println("Sending data...");
                    writer.write(buffer, 0, bytesRead);
                }
                writer.flush();
            } catch (IOException e) {
                System.err.println("I/O error when sending file: " + e.getMessage());
                e.printStackTrace();
            }
            System.out.println("File transfer complete. Closing connection with client.");
        } catch (IOException e) {

        }
    }

    public Socket getClientSocket() {
        return clientSocket;
    }

    public void setClientSocket(Socket clientSocket) {
        this.clientSocket = clientSocket;
    }

}
