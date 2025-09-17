package Exercises_0;

import java.io.FileOutputStream;
import java.io.IOException;

public class BinaryWriter {

    /**
     * Write a binary file with some content
     */
    public static void main (String[] args) {

        String fileName = "Exercises_0/BinaryFile.bin";

        try (FileOutputStream os = new FileOutputStream(fileName)) {
            
            // Transform String to bytes
            String content = "Hello world 234567 ?)?·$%&/ ñÑ@€"; 
            byte[] data =  content.getBytes("UTF-16"); 

            os.write(data);

            System.out.println("FILE WRITING COMPLETED");
        } catch (IOException e) {
            System.err.println("ERROR: " + e.getMessage());
            e.printStackTrace();
        }

    }
}
