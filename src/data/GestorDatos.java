package data;

import model.Tour;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class GestorDatos {
    public ArrayList<Tour> cargarTours(String rutaArchivo) {
        ArrayList<Tour> listaTours = new ArrayList<>();
        File archivo = new File(rutaArchivo);

        try (Scanner scanner = new Scanner(archivo)) {
            while (scanner.hasNextLine()) {
                String linea = scanner.nextLine();
                if (linea.trim().isEmpty()) continue;

                String[] partes = linea.split(";");
                if (partes.length == 3) {
                    String nombre = partes[0].trim();
                    String tipo = partes[1].trim();
                    int precio = Integer.parseInt(partes[2].trim());

                    Tour tour = new Tour(nombre, tipo, precio);
                    listaTours.add(tour);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: No se encontró el archivo. " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error numérico: " + e.getMessage());
        }

        return listaTours;
    }
}