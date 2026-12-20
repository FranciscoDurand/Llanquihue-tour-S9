package utils;

/**
 * Excepción personalizada para validar el formato del RUT.
 */
public class RutInvalidoException extends Exception {
    public RutInvalidoException(String mensaje) {
        super(mensaje);
    }
}