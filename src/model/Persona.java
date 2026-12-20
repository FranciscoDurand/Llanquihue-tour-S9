package model;

/**
 * Superclase base para personas vinculadas a la agencia.
 */
public abstract class Persona implements Registrable {
    private Rut rut;
    private String nombre;
    private Direccion direccion;

    public Persona(Rut rut, String nombre, Direccion direccion) {
        this.rut = rut;
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public Rut getRut() {
        return rut;
    }

    public void setRut(Rut rut) {
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    @Override
    public void registrar() {
        System.out.println("Registro confirmado en sistema para: " + nombre + " (" + rut + ")");
    }

    // Sobrecarga de método: permite mostrar datos con o sin encabezado detallado
    public void mostrarDatos(boolean conEncabezado) {
        if (conEncabezado) {
            System.out.println("--- FICHA DE REGISTRO ---");
        }
        mostrarDatos();
    }

    @Override
    public String toString() {
        return "RUT: " + rut + " | Nombre: " + nombre + " | Dirección: " + direccion;
    }
}