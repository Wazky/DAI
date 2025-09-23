package Kata_1_File_Server;

import java.net.ServerSocket;
import java.net.Socket;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.FileInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.OutputStream;
import java.io.File;
import java.io.IOException;

import io.github.Wazky.utils.ProtocolUtils;
import io.github.Wazky.utils.ProtocolConstants;

public class fileServer {
    
    public static void main(String[] args) {

        String folderPath = "inputs"; // Folder where files are stored

        System.out.println("Creating a server socket on port 60000...");
        // Open a server socket on port 60000
        try (ServerSocket serverSocket = new ServerSocket(60000)) {

            System.out.println("Server socket created successfully!");
            
            while (true) {
                System.out.println("Waiting for a client to connect...");

                try (Socket clientSocket = serverSocket.accept()) {
                    InputStream in = clientSocket.getInputStream();
                    OutputStream out = clientSocket.getOutputStream();

                    BufferedReader reader = new BufferedReader(new InputStreamReader(in));
                    BufferedOutputStream writer = new BufferedOutputStream(out);

                    String clientMessage = reader.readLine(); 
                    String clientName;
                    String fileName;
                    File requestedFile;

                    // Get client name if provided
                    if ((clientName = ProtocolUtils.getClientName(clientMessage)) != null) {
                        
                        System.out.println("Client connected: " + clientName + 
                            " from " + clientSocket.getInetAddress().getHostAddress());

                        writer.write(("Welcome " + clientName + "!\n").getBytes());
                        writer.flush();
                        
                        clientMessage = reader.readLine();

                    } else {
                        
                        System.out.println("Client connected from " + clientSocket.getInetAddress());
                        // If no client name was sent, first message should be file name
                    }
                    

                    // Get requested file name
                    if ((fileName = ProtocolUtils.getFileName(clientMessage)) == null) {
                        
                        System.out.println("ERROR: No valid file name received from client.");

                        writer.write((ProtocolConstants.ERROR_MISSING_FILE_NAME + "\n").getBytes());
                        writer.flush();
                        continue; // Wait for the next client
                    } 

                    requestedFile = new File(folderPath + File.separator + fileName);

                    if (!fileExists(requestedFile)) {

                        System.out.println("ERROR: File not found - " + fileName);

                        writer.write((ProtocolConstants.ERROR_NOT_FOUND_FILE + '\n').getBytes());
                        writer.flush();
                        continue; // Wait for the next client
                    }
                    System.out.println("Client requested file: " + fileName);

                    // Notify client that file exists
                    writer.write((ProtocolConstants.OK_FILE_EXISTS + '\n').getBytes());
                    writer.flush();

                    // Send file size to client
                    writer.write((ProtocolConstants.FILE_SIZE_PREFIX + requestedFile.length() + '\n').getBytes());
                    
                    // Send file content to client
                    try (FileInputStream fileIn = new FileInputStream(requestedFile)) {
                        byte[] buffer = new byte[4096];
                        int bytesRead;

                        while ((bytesRead = fileIn.read(buffer)) != -1) {
                            writer.write(buffer, 0, bytesRead);
                        }
                        writer.flush();
                    } catch (IOException e) {
                        System.err.println("ERROR: Could not send the file - " + fileName);
                        // Send an error message to the client
                        writer.write((ProtocolConstants.ERROR_SENDING_FILE + "\n").getBytes());
                    }

                }

                System.out.println("Client disconnected.");
            }

        } catch (IOException e) {
            System.err.println("ERROR: Could not open a server socket on port 60000");
            e.printStackTrace();
        }
    }

    /**
     * Check if a file exists in a given folder
     * @param folderPath the folder path
     * @param fileName the file name
     * @return true if the file exists, false otherwise
     */
    private static boolean fileExists(File file) {
        return file.exists() && file.isFile();
    }
}
