# Llanquihue Tour App - Evaluación Final Transversal (Semana 9)

**Descripción general:**  
Prototipo modular desarrollado en Java bajo el paradigma de Programación Orientada a Objetos para la agencia de turismo Llanquihue Tour. Carga registros desde un archivo externo `.txt`, gestiona distintas entidades mediante colecciones dinámicas, valida el RUT con excepciones personalizadas y aplica encapsulamiento, composición, herencia, polimorfismo, sobrecarga e interfaces.

**Resumen de paquetes y clases principales:**
- `model`:
  - `Registrable`: Interfaz común con los métodos `registrar()` y `mostrarDatos()`.
  - `Rut` y `Direccion`: Clases integradas mediante composición dentro de `Persona`.
  - `Persona`: Superclase abstracta que implementa `Registrable`, aplica encapsulamiento y sobrecarga en `mostrarDatos(boolean)`.
  - `Cliente`, `GuiaTuristico` y `Proveedor`: Subclases que heredan de `Persona` y sobrescriben `mostrarDatos()` y `toString()`.
- `utils`:
  - `RutInvalidoException`: Excepción personalizada para validar el formato del RUT.
  - `LectorArchivo`: Lee `personas.txt` e instancia los objetos correspondientes.
- `data`:
  - `GestorLlanquihue`: Administra un `List<Registrable>` y un `Map<String, Persona>` para agregar, recorrer, buscar por RUT, filtrar por tipo y generar estadísticas con `instanceof`.
- `app`:
  - `Main`: Menú interactivo por consola para ejecutar todas las operaciones del sistema.

**Instrucciones para clonar y ejecutar:**
1. Clonar el repositorio:
   ```bash
   git clone [https://github.com/FranciscoDurand/llanquihue-tour-eft.git](https://github.com/FranciscoDurand/llanquihue-tour-eft.git)
