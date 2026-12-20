package model;

import utils.RutInvalidoException;

public class Rut {
    private String numero;

    public Rut(String numero) throws RutInvalidoException {
        if (numero == null || !numero.matches("\\d{7,8}-[\\dkK]")) {
            throw new RutInvalidoException("RUT inválido (" + numero + "). Use formato 12345678-9.");
        }
        this.numero = numero.toUpperCase();
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) throws RutInvalidoException {
        if (numero == null || !numero.matches("\\d{7,8}-[\\dkK]")) {
            throw new RutInvalidoException("RUT inválido.");
        }
        this.numero = numero.toUpperCase();
    }

    @Override
    public String toString() {
        return numero;
    }
}