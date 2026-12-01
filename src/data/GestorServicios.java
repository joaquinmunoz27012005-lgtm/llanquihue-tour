package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;

public class GestorServicios {

    public void crearYMostrarServicios() {
        RutaGastronomica ruta1 = new RutaGastronomica("Sabores del Lago Llanquihue", 4, 5);
        RutaGastronomica ruta2 = new RutaGastronomica("Ruta del Kuchen y Café en Frutillar", 3, 4);

        PaseoLacustre paseo1 = new PaseoLacustre("Navegación Bahía de Puerto Varas", 2, "Catamarán");
        PaseoLacustre paseo2 = new PaseoLacustre("Travesía hacia Ensenada", 5, "Lancha a motor");

        ExcursionCultural excursion1 = new ExcursionCultural("Historia de la Colonización Alemana", 3, "Museo Colonial Alemán de Frutillar");
        ExcursionCultural excursion2 = new ExcursionCultural("Patrimonio Arquitectónico del Sur", 4, "Iglesia del Sagrado Corazón de Jesús");

        System.out.println("=== CATÁLOGO DE SERVICIOS - LLANQUIHUE TOUR ===\n");
        System.out.println(ruta1.toString());
        System.out.println(ruta2.toString());
        System.out.println(paseo1.toString());
        System.out.println(paseo2.toString());
        System.out.println(excursion1.toString());
        System.out.println(excursion2.toString());
    }
}