
import io.github.Wazky.utils.copy.*;
import java.io.*;
import java.util.List;

public class CopyFile {

    public static void main(String[] args) {

        File file = new File("Kata_0_Streams/Kata0_pg2000.txt");

        List<CopyStrategy> strategies = List.of(
            new FileStreamsCopyStrategy(4096),
            new BufferedStreamsCopyStrategy(),
            new FileReaderWriterCopyStrategy(1024),
            new BufferedReaderWriterCopyStrategy()
        );

        strategies.forEach(strategy -> benchmarkCopy(file, strategy) );

    }

    public static void benchmarkCopy(File file, CopyStrategy copyStrategy) {
        String copyFileName = file.getName() + copyStrategy.getName().replace("/","_") + ".copy";

        try {
            long startTime = System.currentTimeMillis();
            copyStrategy.copy(file, copyFileName);
            long endTime = System.currentTimeMillis();
            System.out.println("Copy using " + copyStrategy.getName() + " took " + (endTime - startTime) + " ms");
        } catch (IOException e) {
            System.err.println("Error during copying with " + copyStrategy.getName() + ": " + e.getMessage());
        }

        if (copyStrategy instanceof CopyStrategyWithBuffer buffered) {
            try {
                String bufferedCopyFileName = file.getName() + copyStrategy.getName().replace("/","_") + "_buffered.copy";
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




