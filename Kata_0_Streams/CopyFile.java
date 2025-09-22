
import java.io.*;
import java.util.List;

import io.github.Wazky.utils.copy.CopyStrategy;
import io.github.Wazky.utils.copy.FileReaderWriterCopyStrategy;
import io.github.Wazky.utils.copy.FileStreamsCopyStrategy;

import io.github.Wazky.utils.copy.CopyStrategyWithBuffer;
import io.github.Wazky.utils.copy.BufferedReaderWriterCopyStrategy;
import io.github.Wazky.utils.copy.BufferedStreamsCopyStrategy;  

import io.github.Wazky.utils.copy.FileUtils;

public class CopyFile {

    public static void main(String[] args) {

        File file = new File("inputs/Kata0_pg2000.txt");

        String baseName = FileUtils.getBaseName(file);
        String extension = FileUtils.getExtension(file);


        String outputDirName = "outputs";
        File outputDir = new File(outputDirName); 
        // Create the output directory if it doesn't exist
        if (!outputDir.exists()) {
            outputDir.mkdirs();
        }

        List<CopyStrategy> strategies = List.of(
            new FileStreamsCopyStrategy(4096),
            new BufferedStreamsCopyStrategy(),
            new FileReaderWriterCopyStrategy(1024),
            new BufferedReaderWriterCopyStrategy()
        );

        strategies.forEach(strategy -> benchmarkCopy(outputDirName, file, baseName, extension, strategy) );

    }

    public static void benchmarkCopy(String outputDirName, File file, String name, String extension, CopyStrategy copyStrategy) {
        // Create the output file name in the format: originalName_copyStrategy_copy.extension
        String copyFileName = outputDirName + File.separator + name + "_" + copyStrategy.getName().replace("/","_") + "_copy." + extension;

        try {
            long startTime = System.currentTimeMillis();
            copyStrategy.copy(file,  copyFileName);
            long endTime = System.currentTimeMillis();

            System.out.println("Copy using " + copyStrategy.getName() + " took " + (endTime - startTime) + " ms");
        } catch (IOException e) {
            System.err.println("Error during copying with " + copyStrategy.getName() + ": " + e.getMessage());
        }

        if (copyStrategy instanceof CopyStrategyWithBuffer buffered) {
            // Create the buffered copy file name in the format: originalName_copyStrategy_buffered.extension
            String bufferedCopyFileName = copyFileName.substring(0, copyFileName.lastIndexOf('.')) + "_buffered." + extension;

            try {
                long startTime = System.currentTimeMillis();
                buffered.copyWithBuffer(file, bufferedCopyFileName);
                long endTime = System.currentTimeMillis();

                System.out.println("Buffered copy using " + copyStrategy.getName() + " took " + (endTime - startTime) + " ms");
            } catch (IOException e) {
                System.err.println("Error during buffered copying with " + copyStrategy.getName() + ": " + e.getMessage());
            }
        }

    }

}




