package app;

import data.GestorLlanquihue;
import java.util.Scanner;
import model.Cliente;
import model.Direccion;
import model.Persona;
import model.Rut;
import utils.RutInvalidoException;

public class Main {
    public static void main(String[] args) {
        GestorLlanquihue gestor = new GestorLlanquihue();
        gestor.cargarArchivo("personas.txt");

        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n==========================================");
            System.out.println("  LLANQUIHUE TOUR - SISTEMA EFT SEMANA 9");
            System.out.println("==========================================");
            System.out.println("1. Mostrar todos los registros");
            System.out.println("2. Buscar persona por RUT");
            System.out.println("3. Filtrar por tipo (CLIENTE / GUIA / PROVEEDOR)");
            System.out.println("4. Agregar nuevo cliente");
            System.out.println("5. Ver resumen estadístico (instanceof)");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido.");
                continue;
            }

            switch (opcion) {
                case 1:
                    gestor.mostrarTodos();
                    break;
                case 2:
                    System.out.print("Ingrese RUT a buscar (ej. 12345678-9): ");
                    String rutBuscado = sc.nextLine();
                    Persona encontrada = gestor.buscarPorRut(rutBuscado);
                    if (encontrada != null) {
                        encontrada.mostrarDatos(true); // Uso de sobrecarga
                    } else {
                        System.out.println("No existe un registro con ese RUT.");
                    }
                    break;
                case 3:
                    System.out.print("Ingrese tipo (CLIENTE, GUIA o PROVEEDOR): ");
                    String tipo = sc.nextLine();
                    gestor.filtrarPorTipo(tipo);
                    break;
                case 4:
                    registrarNuevoCliente(sc, gestor);
                    break;
                case 5:
                    gestor.mostrarResumenEstadistico();
                    break;
                case 0:
                    System.out.println("Cerrando sistema Llanquihue Tour...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
        sc.close();
    }

    private static void registrarNuevoCliente(Scanner sc, GestorLlanquihue gestor) {
        try {
            System.out.print("RUT (ej. 19123456-7): ");
            Rut rut = new Rut(sc.nextLine().trim());
            System.out.print("Nombre: ");
            String nombre = sc.nextLine().trim();
            System.out.print("Calle y número: ");
            String calle = sc.nextLine().trim();
            System.out.print("Comuna: ");
            String comuna = sc.nextLine().trim();
            System.out.print("Correo: ");
            String correo = sc.nextLine().trim();
            System.out.print("Tour reservado: ");
            String tour = sc.nextLine().trim();

            Cliente nuevo = new Cliente(rut, nombre, new Direccion(calle, comuna), correo, tour);
            gestor.agregarRegistro(nuevo);
            nuevo.registrar();
        } catch (RutInvalidoException e) {
            System.out.println("Error de validación: " + e.getMessage());
        }
    }
}