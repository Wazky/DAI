package io.github.Wazky.utils.copy;

import java.io.File;
import java.io.IOException;

public interface CopyStrategyWithBuffer extends CopyStrategy {
    void copyWithBuffer(File file, String copyFileName) throws IOException;
    
}
