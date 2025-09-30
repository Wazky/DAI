package io.github.Wazky.utils;

import java.net.Socket;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.IOException;

public class SocketIOManager implements IOManager, AutoCloseable {
    
    private final Socket socket;
    private final InputStream reader;
    private final OutputStream writer;

    public SocketIOManager(Socket socket) throws IOException {
        this.socket = socket;

        this.reader = socket.getInputStream();
        this.writer = socket.getOutputStream();
    }

    public Socket getSocket() {
        return this.socket;
    }

    protected InputStream getInputStream() {
        return this.reader;
    }

    protected OutputStream getOutputStream() {
        return this.writer;
    }

    @Override
    public void println(String message) throws IOException{
        // Add a new line character to the message and convert to bytes
        byte[] data = (message + "\n").getBytes("UTF-8");
        writer.write(data);
        writer.flush();
    }

    @Override
    public String readLine() throws IOException{
        StringBuilder sb = new StringBuilder();
        int byteRead;
        while ((byteRead = reader.read()) != -1) {
            if (byteRead == '\n') break; // End of line

            sb.append((char) byteRead);
        }
        if (byteRead == -1 && sb.length() == 0) {
            return null; // End of stream
        }
        return sb.toString();
    }

    @Override
    public boolean canRead() throws IOException {
        return (!this.socket.isClosed() && (this.socket.getInputStream().available() > 0));
    }

    public void close() throws IOException {
        this.socket.close();
    }

}
