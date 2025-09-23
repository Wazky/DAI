package io.github.Wazky.utils;

import static io.github.Wazky.utils.ProtocolConstants.CLIENT_NAME_PREFIX;
import static io.github.Wazky.utils.ProtocolConstants.FILE_NAME_PREFIX;

import java.io.BufferedInputStream;
import java.io.IOException;


public class ProtocolUtils {

    /**
     * Extract client name from a protocol message
     * @param clientMessage the message received from the client
     * @return the extracted client name, 
     * "Unknown" if the client set the header but did not provide a name,
     * or null if no valid header was found
     */
    public static String getClientName (String clientMessage) {

        if (clientMessage != null && clientMessage.startsWith(CLIENT_NAME_PREFIX)) {
            
            String clientName = clientMessage.substring(CLIENT_NAME_PREFIX.length()).trim();
            return clientName.isEmpty() ? "Unknown" : clientName;
        }
        
        return null;
    }

    /**
     * Extract file name from a protocol message
     * @param fileMessage the message received from the client
     * @return the extracted file name or null if no valid header was found
     */
    public static String getFileName (String fileMessage) {

        if (fileMessage != null && fileMessage.startsWith(FILE_NAME_PREFIX)) {
            
            String fileName = fileMessage.substring(FILE_NAME_PREFIX.length()).trim();
            return fileName.isEmpty() ? null : fileName;
        }

        return null;
    }

    /**
     * Read a line from a BufferedInputStream
     * @param reader the BufferedInputStream to read from
     * @return the line read as a String
     * @throws IOException if an I/O error occurs
     */
    public static String bufferedInputStreamReadLine(BufferedInputStream reader) throws IOException{

        StringBuilder sb = new StringBuilder();
        int byteRead;

        while ((byteRead = reader.read()) != -1) {
            if (byteRead == '\n') break;

            sb.append((char) byteRead);
        }
        return sb.toString();
    }

    /**
     * Check if a message is an OK message
     * @param message the message to check
     * @return true if the message is an OK message, false otherwise
     */
    public static boolean isOkMessage(String message) {
        if (message != null && message.startsWith(ProtocolConstants.OK_PREFIX)) {
            return true;
        }
        return false;
    }

    /**
     * Check if a message is an ERROR message
     * @param message the message to check
     * @return true if the message is an ERROR message, false otherwise
     */
    public static boolean isErrorMessage(String message) {
        if (message != null && message.startsWith(ProtocolConstants.ERROR_PREFIX)) {
            return true;
        }
        return false;
    }
}
