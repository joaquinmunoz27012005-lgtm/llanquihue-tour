# Llanquihue Tour App

## Descripción del Sistema
Aplicación desarrollada en Java para la agencia **Llanquihue Tour**, orientada a optimizar la gestión administrativa mediante la lectura de datos desde un archivo plano (`tours.txt`), almacenamiento en colecciones (`ArrayList`), filtrado de información y aplicando el principio de **composición de clases**.

## Estructura de Paquetes y Clases
- **`model`**:
  - `Tour.java`: Clase que representa los datos principales del tour (nombre, tipo, precio) y contiene un objeto de tipo `Guia` (aplicando **composición**).
  - `Guia.java`: Clase que representa al guía asignado, con atributos de nombre y teléfono.
- **`data`**:
  - `GestorDatos.java`: Clase encargada de leer el archivo externo, procesar los datos separados por punto y coma (`;`) y cargarlos en la colección.
- **`ui`**:
  - `Main.java`: Clase principal con el método `exec/main` que ejecuta la consola, muestra el listado completo y aplica el filtro por tipo de tour.

## Instrucciones para Ejecutar
1. Abre el proyecto en **IntelliJ IDEA**.
2. Asegúrate de que el archivo `tours.txt` se encuentre dentro de la carpeta `resources`.
3. Ejecuta la clase `Main.java` ubicada en el paquete `ui`.
