package model;

public class GuiaTuristico extends Persona {
    private String idiomas;
    private int aniosExperiencia;

    public GuiaTuristico(Rut rut, String nombre, Direccion direccion, String idiomas, int aniosExperiencia) {
        super(rut, nombre, direccion);
        this.idiomas = idiomas;
        this.aniosExperiencia = aniosExperiencia;
    }

    public String getIdiomas() {
        return idiomas;
    }

    public void setIdiomas(String idiomas) {
        this.idiomas = idiomas;
    }

    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    public void setAniosExperiencia(int aniosExperiencia) {
        this.aniosExperiencia = aniosExperiencia;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("[GUÍA TURÍSTICO] " + toString());
    }

    @Override
    public String toString() {
        return super.toString() + " | Idiomas: " + idiomas + " | Experiencia: " + aniosExperiencia + " años";
    }
}