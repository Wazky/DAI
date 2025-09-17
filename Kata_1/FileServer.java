package Kata_1;

import java.net.ServerSocket;
import java.net.Socket;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.io.IOException;

public class FileServer {
    
    public static void main(String[] args) {
    
        try (ServerSocket serverSocket = new ServerSocket(54321)) {
            
            while (true) {
                try (Socket clientSocket = serverSocket.accept()) {


                    String fileName = "aux.txt";

                    // Return the file requested by the client
                    File requestedFile = new File(fileName);
                    
                    // Check if the file exists and is not a directory
                    if (requestedFile.exists() && !requestedFile.isDirectory()) {
                        OutputStream os = clientSocket.getOutputStream();
                        // Open the file thats going to be sent
                        try (FileInputStream fis = new FileInputStream(requestedFile)) {
                            
                            requestedFile.length();

                            final byte[] buffer = new byte[4096];
                            int bytesRead;
                            // Read from the file and send to the client
                            while ((bytesRead = fis.read(buffer, 0, buffer.length)) != -1) {
                                os.write(buffer, 0, bytesRead);
                                os.flush();

                            }
                        }
                    }

                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
