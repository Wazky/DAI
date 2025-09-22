package io.github.Wazky.utils.copy;

import java.io.File;

public class FileUtils {
    
    /**
     * Get the extension of a file
     * @param file the file to get the extension
     * @return the file extension or an empty string if not found
     */
    public static String getExtension(File file) {
        String name = file.getName();
        int dotIndex = name.lastIndexOf('.');
        
        if (dotIndex > 0 && dotIndex < name.length() - 1) {
            return name.substring(dotIndex + 1);
        }    

        return "";
    }

    /**
     * Get the base name of a file (name without extension)
     * @param file the file to get the base name
     * @return the base name of the file
     */
    public static String getBaseName(File file) {
        String name = file.getName();
        int dotIndex = name.lastIndexOf('.');

        if (dotIndex > 0) {
            return name.substring(0, dotIndex);
        }

        return name; // No extension found, return the whole name
    }
}
