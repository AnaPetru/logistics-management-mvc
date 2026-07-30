package edu.usal.util;

import edu.usal.excepciones.ConfigException;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Singleton --> para leer las configuraciones desde config.properties
 */
public class PropertiesUtil {

    private static PropertiesUtil instancia;
    private Properties properties;

    // SINGLETON --> Constructor privado, no se pueda instanciar desde fuera
    private PropertiesUtil() {
        properties = new Properties();

        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream("config.properties")) {
            properties.load(inputStream);
        } catch (IOException e) {
            throw new ConfigException("Error al leer el archivo config.properties", e);
        }

    }

    // metodo que devuelve siempre la misma instancia
    public static PropertiesUtil getInstancia() {
        if (instancia == null) {
            instancia = new PropertiesUtil();
        }
        return instancia;
    }

    public String getProperty(String clave) {
        return properties.getProperty(clave);
    }
}
