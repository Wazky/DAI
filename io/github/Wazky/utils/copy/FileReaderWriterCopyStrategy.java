package io.github.Wazky.utils.copy;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 * A strategy for copying files using FileReader and FileWriter.
 * This class implements the CopyStrategy interface and provides methods
 * for copying files with and without buffering.
 */
public class FileReaderWriterCopyStrategy implements CopyStrategyWithBuffer {

    int bufferSize; // Buffer size in chars

    /**
     * Default constructor with no buffer size set.
     */
    public FileReaderWriterCopyStrategy() {}

    /**
     * Constructor to set the buffer size for buffered copy operations.
     * @param bufferSize
     */
    public FileReaderWriterCopyStrategy(int bufferSize) {
        this.bufferSize = bufferSize;
    }

    /**
     * Copy a file using FileReader and FileWriter without buffering.
     * @param file the file to copy
     * @param copyFileName the name of the copy file
     * @throws IOException if an I/O error occurs
     */
    @Override
    public void copy(File file, String copyFileName) throws IOException {
        try (FileReader fr = new FileReader(file);
            FileWriter fw = new FileWriter(copyFileName)) {
            
            int data;
            while ((data = fr.read()) != -1) {
                fw.write(data);
            }
        }
    }

    /**
     * Get the name of the strategy.
     * @return the name of the strategy
     */
    @Override
    public String getName() { return "FileReader/FileWriter"; }

    /**
     * Copy a file using a buffer of specified size.
     * @param file the file to copy
     * @param copyFileName the name of the copy file
     * @throws IOException if an I/O error occurs
     * @throws IllegalArgumentException if the buffer size is not set or invalid
     */
    public void copyWithBuffer(File file, String copyFileName) throws IllegalArgumentException, IOException {
        if (bufferSize <= 0) {
            throw new IllegalArgumentException("Buffer size has not been set or is invalid.");
        }

        try (FileReader fr = new FileReader(file);
            FileWriter fw = new FileWriter(copyFileName)){
                char [] buffer = new char[bufferSize];
                int charsRead;
                while ((charsRead = fr.read(buffer)) != -1) {
                    fw.write(buffer, 0, charsRead); 
                }
            }
    }

    /**
     * Get the buffer size.
     * @return the buffer size in characters
     */
    public int getBufferSize() { 
        return bufferSize; 
    }

    /**
     * Set the buffer size for buffered copy operations.
     * @param bufferSize the buffer size in characters
     */
    public void setBufferSize(int bufferSize) { 
        this.bufferSize = bufferSize; 
    }

}