# Llanquihue Tour App

## Descripción del Sistema
Aplicación desarrollada en Java para la agencia **Llanquihue Tour**, orientada a optimizar la gestión administrativa mediante la lectura de datos desde un archivo plano (`tours.txt`), almacenamiento en colecciones (`ArrayList`), filtrado de información, aplicando composición y estructurando una jerarquía de clases mediante **herencia simple**.

## Estructura de Paquetes y Clases
- **`model`**:
  - `Tour.java`: Clase que representa los datos principales del tour.
  - `Guia.java`: Clase que representa al guía asignado.
  - `ServicioTuristico.java`: Superclase base para los servicios turísticos (nombre y duración en horas).
  - `RutaGastronomica.java`: Subclase que hereda de `ServicioTuristico` e incorpora el número de paradas.
  - `PaseoLacustre.java`: Subclase que hereda de `ServicioTuristico` e incorpora el tipo de embarcación.
  - `ExcursionCultural.java`: Subclase que hereda de `ServicioTuristico` e incorpora el lugar histórico.
- **`data`**:
  - `GestorDatos.java`: Clase encargada de leer el archivo externo de tours.
  - `GestorServicios.java`: Clase encargada de instanciar objetos de prueba de las subclases y mostrar sus resultados por consola usando `toString()`.
- **`ui`**:
  - `Main.java`: Clase principal con el método `main` que ejecuta la consola y muestra tanto el listado de tours como la jerarquía de servicios turísticos de la semana 6.

## Instrucciones para Ejecutar
1. Abre el proyecto en **IntelliJ IDEA**.
2. Asegúrate de que el archivo `tours.txt` se encuentre dentro de la carpeta `resources`.
3. Haz clic derecho sobre la clase `Main.java` ubicada en el paquete `ui` y selecciona **Run 'Main.main()'**.
