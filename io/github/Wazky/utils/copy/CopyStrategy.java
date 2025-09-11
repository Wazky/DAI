package io.github.Wazky.utils.copy;

import java.io.File;
import java.io.IOException;

public interface CopyStrategy {
    void copy(File file, String copyFileName) throws IOException;
    String getName();
}