package edu.usal.excepciones;

/**
 * Exception custom para errores de conexion con la BD.
 */
public class ConexionException extends RuntimeException {
    public ConexionException(String mensaje) {
        super(mensaje);
    }

    public ConexionException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
