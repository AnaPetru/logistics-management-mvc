package edu.usal.excepciones;

import java.io.IOException;

public class ConfigException extends RuntimeException {
    public ConfigException(String message, IOException e) {
        super(message);
    }
    public ConfigException(String message) {
        super(message);
    }
}
