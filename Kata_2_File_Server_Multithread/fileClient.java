package Kata_2_File_Server_Multithread;

import java.io.File;
import java.net.InetAddress;
import java.net.Socket;
import java.io.InputStream;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.OutputStream;
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.net.UnknownHostException;
import java.io.IOException;


public class fileClient {
    
    public static void main(String[] args) {
        // Create a client socket to connect to the server (localhost on port 60000)
        try (Socket socket = new Socket(InetAddress.getLocalHost(), 60000)) {
            // Get input and output streams from the socket
            InputStream in = socket.getInputStream();
            OutputStream out = socket.getOutputStream();
            // Wrap the streams in buffered streams for efficiency
            BufferedInputStream bufferIn = new BufferedInputStream(in);
            BufferedOutputStream bufferOut = new BufferedOutputStream(out);
            // Wrap the buffered streams in data streams for easier data handling
            DataInputStream reader = new DataInputStream(bufferIn);
            DataOutputStream writer = new DataOutputStream(bufferOut);

            String fileName = "TextFile.txt";   // File to request from the server
            String saveAs = "copied_" + fileName; // Name to save the received file as
            
            // Send the file name to the server
            writer.writeUTF(fileName);
            writer.flush();
            // Read the server response
            String serverMessage = reader.readUTF();
            // If the server indicates the file does not exist, close the socket and exit
            if (serverMessage.contains("ERROR")) {
                System.out.println("Server response: " + serverMessage);
                socket.close();
                return;
            }

            if (serverMessage.contains("OK_FILE_EXISTS")) {
                // Read the file size from the server
                serverMessage = reader.readUTF();
                if (serverMessage.contains("FILE_SIZE")) {
                    long fileSize = Long.parseLong(serverMessage.split(": ")[1]);
                    System.out.println("File size: " + fileSize + " bytes.");
                    
                    // Prepare to receive the file data
                    File saveFile = new File("outputs/", saveAs);
                    try (java.io.FileOutputStream fileOut = new java.io.FileOutputStream(saveFile)) {
                        byte[] buffer = new byte[4096];
                        int bytesRead;
                        long totalBytesRead = 0;

                        // Read the file data from the server and write it to the local file
                        while (totalBytesRead < fileSize && (bytesRead = reader.read(buffer, 0, 
                            (int)Math.min(buffer.length, fileSize - totalBytesRead))) != -1) {
                            fileOut.write(buffer, 0, bytesRead);
                            totalBytesRead += bytesRead;
                            System.out.println("Received " + totalBytesRead + " of " + fileSize + " bytes.");
                        }
                        fileOut.flush();
                        System.out.println("File received successfully and saved as " + saveFile.getAbsolutePath());
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }

        } catch (UnknownHostException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
