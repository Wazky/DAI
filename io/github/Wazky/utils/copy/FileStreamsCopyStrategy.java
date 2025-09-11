package io.github.Wazky.utils.copy;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * A copy strategy that uses FileInputStream and FileOutputStream to copy files.
 * It supports both unbuffered and buffered copy operations.
 */
public class FileStreamsCopyStrategy implements CopyStrategyWithBuffer {

    int bufferSize; // Buffer size in bytes

    /**
     * Default constructor with no buffer size set.
     */
    public FileStreamsCopyStrategy() {}

    /**
     * Constructor to set the buffer size for buffered copy operations.
     * @param bufferSize size of the buffer in bytes
     */
    public FileStreamsCopyStrategy(int bufferSize) {
        this.bufferSize = bufferSize;
    }

    /**
     * Copy a file using FileInputStream and FileOutputStream without buffering.
     * @param file the file to copy
     * @param copyFileName the name of the copy file
     * @throws IOException if an I/O error occurs
     */
    @Override
    public void copy(File file, String copyFileName) throws IOException {
        try (FileInputStream fis = new FileInputStream(file);
            FileOutputStream fos = new FileOutputStream(copyFileName)) {
            
            int data;
            while ((data = fis.read()) != -1) {
                fos.write(data);
            }
        }
    }

    /**
     * Get the name of the strategy.
     * @return the name of the strategy
     */
    @Override
    public String getName() { return "FileInputStream/FileOutputStream"; }

    /**
     * Copy a file using a buffer of specified size.
     * @param file the file to copy
     * @param copyFileName the name of the copy file
     * @throws IOException if an I/O error occurs
     * @throws IllegalArgumentException if the buffer size is not set or invalid
     */
    public void copyWithBuffer(File file, String copyFileName) throws IllegalArgumentException, IOException {

        if (bufferSize <= 0) {
            throw new IllegalArgumentException("Buffer size hasn't been set or is invalid.");
        }

        try (FileInputStream fis = new FileInputStream(file);
            FileOutputStream fos = new FileOutputStream(copyFileName)) {
            
            byte[] buffer = new byte[bufferSize];
            int bytesRead;
            while ( (bytesRead = fis.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
            }
        }
    }

    /**
     * Get the current buffer size.
     * @return
     */
    public int getBufferSize() {
        return bufferSize;
    }

    /**
     * Set the buffer size for buffered copy operations.
     * @param bufferSize
     */
    public void setBufferSize(int bufferSize) {
        this.bufferSize = bufferSize;
    }
}
