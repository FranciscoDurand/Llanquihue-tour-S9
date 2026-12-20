package data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import model.Cliente;
import model.GuiaTuristico;
import model.Persona;
import model.Proveedor;
import model.Registrable;
import utils.LectorArchivo;

/**
 * Administra las colecciones polimórficas de Llanquihue Tour.
 */
public class GestorLlanquihue {
    private List<Registrable> registros;
    private Map<String, Persona> indicePorRut;

    public GestorLlanquihue() {
        this.registros = new ArrayList<>();
        this.indicePorRut = new HashMap<>();
    }

    public void cargarArchivo(String ruta) {
        List<Registrable> cargados = LectorArchivo.cargarDesdeTxt(ruta);
        for (Registrable r : cargados) {
            agregarRegistro(r);
        }
    }

    public void agregarRegistro(Registrable entidad) {
        if (entidad != null) {
            registros.add(entidad);
            if (entidad instanceof Persona) {
                Persona p = (Persona) entidad;
                indicePorRut.put(p.getRut().getNumero(), p);
            }
        }
    }

    public void mostrarTodos() {
        System.out.println("\n=== LISTADO GENERAL DE REGISTROS ===");
        for (Registrable r : registros) {
            r.mostrarDatos();
        }
    }

    public Persona buscarPorRut(String rut) {
        return indicePorRut.get(rut.trim().toUpperCase());
    }

    public void filtrarPorTipo(String tipo) {
        System.out.println("\n=== FILTRO POR TIPO: " + tipo.toUpperCase() + " ===");
        boolean encontrado = false;

        for (Registrable r : registros) {
            if (tipo.equalsIgnoreCase("CLIENTE") && r instanceof Cliente) {
                r.mostrarDatos();
                encontrado = true;
            } else if (tipo.equalsIgnoreCase("GUIA") && r instanceof GuiaTuristico) {
                r.mostrarDatos();
                encontrado = true;
            } else if (tipo.equalsIgnoreCase("PROVEEDOR") && r instanceof Proveedor) {
                r.mostrarDatos();
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontraron registros para el tipo indicado.");
        }
    }

    public void mostrarResumenEstadistico() {
        int clientes = 0, guias = 0, proveedores = 0;

        for (Registrable r : registros) {
            if (r instanceof Cliente) {
                clientes++;
            } else if (r instanceof GuiaTuristico) {
                guias++;
            } else if (r instanceof Proveedor) {
                proveedores++;
            }
        }

        System.out.println("\n=== RESUMEN OPERATIVO (instanceof) ===");
        System.out.println("Clientes: " + clientes + " | Guías: " + guias + " | Proveedores: " + proveedores);
    }
}