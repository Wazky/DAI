package io.github.Wazky.utils.copy;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;

/**
 * A strategy for copying files using BufferedReader and BufferedWriter.
 */
public class BufferedReaderWriterCopyStrategy implements CopyStrategy {

    /**
     * Copy a file using BufferedReader and BufferedWriter.
     * @param file the file to copy
     * @param copyFileName the name of the copy file
     * @throws IOException if an I/O error occurs
     */
    @Override
    public void copy(File file, String copyFileName) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(file));
            BufferedWriter bw = new BufferedWriter(new FileWriter(copyFileName))) {
            
            String line;
            while ((line = br.readLine()) != null) {
                bw.write(line);
                bw.newLine();
            }
        }
    }

    /**
     * Get the name of the strategy.
     * @return the name of the strategy
     */
    @Override
    public String getName() { return "BufferedReader/BufferedWriter"; }
}