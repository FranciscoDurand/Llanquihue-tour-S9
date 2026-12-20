package model;

public class Cliente extends Persona {
    private String correo;
    private String tourReservado;

    public Cliente(Rut rut, String nombre, Direccion direccion, String correo, String tourReservado) {
        super(rut, nombre, direccion);
        this.correo = correo;
        this.tourReservado = tourReservado;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTourReservado() {
        return tourReservado;
    }

    public void setTourReservado(String tourReservado) {
        this.tourReservado = tourReservado;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("[CLIENTE] " + toString());
    }

    @Override
    public String toString() {
        return super.toString() + " | Correo: " + correo + " | Tour: " + tourReservado;
    }
}