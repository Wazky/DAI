package Kata_1_File_Server;

import java.io.File;
import java.net.InetAddress;
import java.net.Socket;
import java.io.InputStream;
import java.io.BufferedInputStream;
import java.io.OutputStream;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.net.UnknownHostException;
import java.io.IOException;

import io.github.Wazky.utils.ProtocolUtils;
import io.github.Wazky.utils.ProtocolConstants;

public class fileClient {
    
    public static void main(String[] args) {

        String clientName = "wazkyPC";  // Name to identify the client 
        String fileName = "TextFile.txt";   // File to request from the server
        String saveAs = "copied_" + fileName; // Name to save the received file as
        String savesPath = "outputs/"; // Folder to save the received file
        final File saveFile = new File(savesPath, saveAs);

        System.out.println("Creating a client socket to connect to localhost on port 60000...");

        try (Socket socket = new Socket(InetAddress.getLocalHost(), 60000)) {
            System.out.println("Client socket created successfully!");
            
            InputStream in = socket.getInputStream();
            OutputStream out = socket.getOutputStream();            
            // (Use BufferedWriter for efficiency when sending multiple lines or large data)
            PrintWriter writer = new PrintWriter(out, true); // true for auto-flush            
            BufferedInputStream reader = new BufferedInputStream(in);

            // Send client name to the server
            writer.println(ProtocolConstants.CLIENT_NAME_PREFIX + clientName);

            String serverMessage;
            // Read server response
            serverMessage = ProtocolUtils.bufferedInputStreamReadLine(reader);
            checkMessage(serverMessage, socket); 

            // Request a file from the server
            writer.println(ProtocolConstants.FILE_NAME_PREFIX + fileName);

            // Read server response
            serverMessage = ProtocolUtils.bufferedInputStreamReadLine(reader);
            checkMessage(serverMessage, socket);
            // If the message is not an OK_FILE_EXISTS message, close the socket and exit
            if (!serverMessage.equals(ProtocolConstants.OK_FILE_EXISTS)) {
                socket.close();
                return;
            } 

            // Read the file size
            serverMessage = ProtocolUtils.bufferedInputStreamReadLine(reader);
            // If the message is not a file size message, close the socket and exit
            if (!serverMessage.startsWith(ProtocolConstants.FILE_SIZE_PREFIX)) {
                socket.close();
                return;
            }
            Long fileSize = Long.parseLong(serverMessage.substring(ProtocolConstants.FILE_SIZE_PREFIX.length()));
            System.out.println("File size: " + fileSize + " bytes");

            // Read the file from the server and save it locally
            try (FileOutputStream fileOut = new FileOutputStream(saveFile)) {
                byte[] buffer = new byte[4096];
                long remaining = fileSize;
                int bytesRead;

                while (remaining > 0) {
                    bytesRead =reader.read(buffer);
                    fileOut.write(buffer, 0, bytesRead);
                    remaining -= bytesRead;
                }
                fileOut.flush();
            }
            System.out.println("File received and saved as " + saveAs);



        } catch (UnknownHostException e) {
            System.err.println("ERROR: Could not resolve localhost");
            e.printStackTrace();
        } catch (IOException e) {
            System.err.println("ERROR: Could not open a client socket to localhost on port 60000");
            e.printStackTrace();
        }

        System.out.println("Client socket closed.");
    }

    private static void checkMessage(String message, Socket socket) throws IOException {
        if (message.contains("Welcome")) {
            System.out.println("Server: "  + message);
        } else if (ProtocolUtils.isErrorMessage(message)) {
            System.err.println("Server error: " +message);
            socket.close();
        } else if (ProtocolUtils.isOkMessage(message)) {
            System.out.println(message);
        } else {
            System.out.println("Received message: " + message);
        }
    }
}
