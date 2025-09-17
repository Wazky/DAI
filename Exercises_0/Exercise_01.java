package Exercises_0;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Exercise_01 {
    
    public static void main(String[] args) {

        File binaryFile = new File("Exercises_0/BinaryFile.bin");

        try (FileReader fr = new FileReader(binaryFile)) {
            
            String fileContent = "";
            int read;

            while ( (read = fr.read()) != - 1) {
                fileContent += (char) read;
            }   

            System.out.println("FILE CONTENT: " + fileContent);

        } catch (IOException e) {
            System.err.println("ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
