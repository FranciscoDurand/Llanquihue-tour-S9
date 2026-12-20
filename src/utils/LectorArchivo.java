package utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import model.Cliente;
import model.Direccion;
import model.GuiaTuristico;
import model.Proveedor;
import model.Registrable;
import model.Rut;

/**
 * Lee registros desde un archivo .txt y los convierte en objetos Registrable.
 */
public class LectorArchivo {

    public static List<Registrable> cargarDesdeTxt(String rutaArchivo) {
        List<Registrable> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }
                String[] partes = linea.split(";");
                String tipo = partes[0].trim().toUpperCase();

                try {
                    Rut rut = new Rut(partes[1].trim());
                    String nombre = partes[2].trim();
                    Direccion direccion = new Direccion(partes[3].trim(), partes[4].trim());

                    switch (tipo) {
                        case "CLIENTE":
                            lista.add(new Cliente(rut, nombre, direccion, partes[5].trim(), partes[6].trim()));
                            break;
                        case "GUIA":
                            int exp = Integer.parseInt(partes[6].trim());
                            lista.add(new GuiaTuristico(rut, nombre, direccion, partes[5].trim(), exp));
                            break;
                        case "PROVEEDOR":
                            lista.add(new Proveedor(rut, nombre, direccion, partes[5].trim(), partes[6].trim()));
                            break;
                        default:
                            System.out.println("Tipo desconocido en archivo: " + tipo);
                    }
                } catch (RutInvalidoException | NumberFormatException e) {
                    System.out.println("Error al procesar línea [" + linea + "]: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("No se pudo leer el archivo " + rutaArchivo + ": " + e.getMessage());
        }

        return lista;
    }
}