package Kata_1;

import java.io.File;
import java.io.FileOutputStream;
import java.net.Socket;
import java.net.InetAddress;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;

public class FileClient {
    public static void main(String[] args) {
        
        String serverFileName = "test.txt";
        final File outFile = new File("trams " + serverFileName);

        try (Socket socket = new Socket(InetAddress.getLocalHost(), 54321)) {
    
            InputStream is = socket.getInputStream();
            OutputStream os = socket.getOutputStream();

            try (DataInputStream dis = new DataInputStream(is);
                DataOutputStream dos = new DataOutputStream(os)) {

                    // Send directly as a string
                    dos.writeUTF(serverFileName);

                    final byte[] buffer = new byte[4096];
                    int bytesRead;

                    // Read the file from the server and save it locally
                    while ((bytesRead = dis.read(buffer, 0, buffer.length)) != -1) {
                        try (FileOutputStream fos = new FileOutputStream(outFile)) {
                            fos.write(buffer, 0, bytesRead);
                            fos.flush();

                        }

                    }

            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}