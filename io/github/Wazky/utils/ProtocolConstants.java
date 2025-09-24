package io.github.Wazky.utils;

public class ProtocolConstants {

    // HEADERS PREFIXES

    public static final String CLIENT_NAME_PREFIX = "CLIENT_NAME: ";
    public static final String FILE_NAME_PREFIX = "FILE_NAME: ";
    public static final String FILE_SIZE_PREFIX = "FILE_SIZE: ";

    // SUCCESS CODES

    public static final String OK_PREFIX = "OK: ";
    public static final String OK_CLIENT_NAME = OK_PREFIX + "Client name received";
    public static final String OK_FILE_NAME = OK_PREFIX + "File name received";
    public static final String OK_FILE_EXISTS = OK_PREFIX + "File exists";

    // ERROR CODES

    public static final String ERROR_PREFIX = "ERROR: ";
    public static final String ERROR_MISSING_FILE_NAME = ERROR_PREFIX + "Invalid or missing file name";
    public static final String ERROR_NOT_FOUND_FILE = ERROR_PREFIX + "File not found";
    public static final String ERROR_SENDING_FILE = ERROR_PREFIX + "Could not send the file";

}
