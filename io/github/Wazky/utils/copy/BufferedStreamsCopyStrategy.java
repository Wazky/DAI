package io.github.Wazky.utils.copy;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;

/**
 * A strategy for copying files using BufferedInputStream and BufferedOutputStream.
 */
public class BufferedStreamsCopyStrategy implements CopyStrategy {

    /**
     * Copy a file using BufferedInputStream and BufferedOutputStream.
     * @param file the file to copy
     * @param copyFileName the name of the copy file
     * @throws IOException if an I/O error occurs
     */
    @Override
    public void copy(File file, String copyFileName) throws IOException {
        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(file));
            BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(copyFileName))) {
            
            int data;
            while ((data = bis.read()) != -1) {
                bos.write(data);
            }
        }
    }

    /**
     * Get the name of the strategy.
     * @return the name of the strategy
     */
    @Override
    public String getName() { return "BufferedInputStream/BufferedOutputStream"; }
}
