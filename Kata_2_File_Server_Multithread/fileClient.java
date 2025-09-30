package Kata_2_File_Server_Multithread;

import java.io.File;
import java.net.InetAddress;
import java.net.Socket;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.net.UnknownHostException;

import io.github.Wazky.utils.SocketDataIOManager;

import java.io.IOException;


public class fileClient {
    
    public static void main(String[] args) {
        // Reader for console input
        final BufferedReader console = new BufferedReader(new InputStreamReader(System.in));

        // Create a client socket to connect to the server (localhost on port 60000)
        try (SocketDataIOManager dataIOManager = new SocketDataIOManager(new Socket(InetAddress.getLocalHost(), 60000))) {

            System.out.println("Connected to server at " + dataIOManager.getSocket().getInetAddress());
            String request, saveAs;

            System.out.println("Type the name of the file to request from the server or 'quit' to exit:");
            while ((request = console.readLine()) != null) {
                System.out.println("Console input: " + request);

                // Send the console input to the server (requested file name or "quit" command)
                dataIOManager.println(request);

                // Exit if the user types "quit"
                if (request.equalsIgnoreCase("quit")) {
                    break;
                }

                // Read the server response
                String serverResponse = dataIOManager.readLine();
                System.out.println("Server response: " + serverResponse);

                // If the server indicates the file does not exist, continue to next input
                if (serverResponse.contains("ERROR")) {
                    System.out.println("Type the name of the file to request from the server or 'quit' to exit:");
                    continue;
                }

                // If the server indicates the file exists, prepare to receive it
                if (serverResponse.contains("OK_FILE_EXISTS")) {
                    saveAs = "copied_" + request; // Name to save the received file as
                    System.out.println("File exists on server. Will save as: " + saveAs);

                    // Read the file size from the server
                    serverResponse = dataIOManager.readLine();
                    if (serverResponse.contains("FILE_SIZE")) {

                        long fileSize = Long.parseLong(serverResponse.split(": ")[1]);
                        System.out.println("File size: " + fileSize + " bytes.");
                        
                        // Prepare to receive the file data
                        File saveFile = new File("outputs/", saveAs);
                        try (FileOutputStream fileOut = new FileOutputStream(saveFile)) {
                            
                            // Write the file data from the server into the file
                            dataIOManager.transferTo(fileOut, fileSize);
                            System.out.println("File received successfully and saved on " + saveFile.getAbsolutePath());
                        
                        } catch (IOException e) {
                            System.err.println("Error receiving file: " + e.getMessage());
                            e.printStackTrace();
                        }

                    // Client did not receive expected file size message
                    } else {
                        System.out.println("Unexpected server response when expecting file size: " + serverResponse);
                    }

                // Client did not receive expected file exists message or error message
                } else {
                    System.out.println("Unexpected server response: " + serverResponse);
                }

            System.out.println("Type the name of the file to request from the server or 'quit' to exit:");
            }
        } catch (UnknownHostException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
