package model;

public class Proveedor extends Persona {
    private String empresa;
    private String rubro;

    public Proveedor(Rut rut, String nombre, Direccion direccion, String empresa, String rubro) {
        super(rut, nombre, direccion);
        this.empresa = empresa;
        this.rubro = rubro;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getRubro() {
        return rubro;
    }

    public void setRubro(String rubro) {
        this.rubro = rubro;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("[PROVEEDOR] " + toString());
    }

    @Override
    public String toString() {
        return super.toString() + " | Empresa: " + empresa + " | Rubro: " + rubro;
    }
}