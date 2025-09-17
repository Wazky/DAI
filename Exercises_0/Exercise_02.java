package Exercises_0;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Exercise_02 {

    /**
     * Using method 1 cast to char: if one char needs more than one byte,
     * it will not work properly. 
     * (It casts each byte to a char, treating a 2-byte char as two separate chars.)
     * 
     * Using method 2, it will work properly as it converts the byte array to a String,
     * which can handle multi-byte characters correctly.
     */
    public static void main (String[] args) {

        File textFile = new File("Exercises_0/TextFile.txt");

        try (FileInputStream fis1 = new FileInputStream(textFile);
            FileInputStream fis2 = new FileInputStream(textFile)) {

            char[] charBuffer = new char[1024];
            int data, i = 0;

            while ((data = fis1.read()) != -1) {

                charBuffer[i++] = (char) data;
            }

            System.out.println("USING CONVERSION 1: " + new String(charBuffer, 0, i));

            byte[] byteBuffer = new byte[4096];
            StringBuilder consversion2Data = new StringBuilder();
            int bytesRead;

            while ((bytesRead = fis2.read(byteBuffer, 0, byteBuffer.length)) != -1 ) {
                consversion2Data.append(new String(byteBuffer, 0, bytesRead));
            }
            System.out.println("USING CONVERSION 2: " +consversion2Data.toString());
        
        } catch (FileNotFoundException e) {
            
            System.err.println("ERROR: " + e.getMessage());

        } catch (IOException e) {
        
            System.err.println("ERROR: " + e.getMessage());
            e.printStackTrace();
        
        }

    }
}
