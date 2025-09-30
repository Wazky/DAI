package io.github.Wazky.utils;


import java.net.Socket;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.OutputStream;
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;

import java.io.IOException;

public class SocketDataIOManager extends SocketIOManager {

    private final DataInputStream dataReader;
    private final DataOutputStream dataWriter;

    public SocketDataIOManager(Socket socket) throws IOException {
        super(socket);

        this.dataReader = new DataInputStream(new BufferedInputStream(socket.getInputStream()));
        this.dataWriter = new DataOutputStream(new BufferedOutputStream(socket.getOutputStream()));
    }

    @Override
    public void println(String message) throws IOException {
        dataWriter.writeUTF(message);
        dataWriter.flush();
    }

    @Override
    public String readLine() throws IOException {
        return dataReader.readUTF();
    }

    public void transferTo(OutputStream out, long size) throws IOException {
        byte[] buffer = new byte[4096];
        long totalBytesRead = 0;
        int bytesRead;

        // Calculate the number of bytes to read 
        int bytesToRead = (int)Math.min(buffer.length, size - totalBytesRead);

        while (totalBytesRead < size && (bytesRead = dataReader.read(buffer, 0, bytesToRead)) != -1) {
            out.write(buffer, 0, bytesRead);
            totalBytesRead += bytesRead;

            // Recalculate the number of bytes to read in the next iteration
            bytesToRead = (int)Math.min(buffer.length, size - totalBytesRead);
        }
        out.flush();
    }

}
