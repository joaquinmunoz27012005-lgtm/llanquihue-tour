package ui;

import data.GestorDatos;
import data.GestorServicios;
import model.Tour;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        GestorDatos gestor = new GestorDatos();
        String rutaArchivo = "resources/tours.txt";

        ArrayList<Tour> listaTours = gestor.cargarTours(rutaArchivo);

        System.out.println("       LISTADO COMPLETO DE TOURS       ");
        for (Tour t : listaTours) {
            System.out.println(t);
        }

        System.out.println("       TOURS FILTRADOS (Tipo: Gastronómico)       ");
        boolean encontrado = false;
        for (Tour t : listaTours) {
            if (t.getTipo().equalsIgnoreCase("Gastronómico")) {
                System.out.println(t);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontraron tours con ese criterio.");
        }

        System.out.println("\n");
        GestorServicios gestorServicios = new GestorServicios();
        gestorServicios.crearYMostrarServicios();
    }
}