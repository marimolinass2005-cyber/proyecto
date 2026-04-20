package proyecto;

/**
 * Proyecto: Sistema de Ecosistema Logístico Inteligente
 * Estudiante: Maria Molina
 * 
 * Clase principal que permite 
 * probar el funcionamiento de la gestión de vehículos.
 */
public class Main {

    public static void main(String[] args) {

        CentroControl gestor = new CentroControl();

        Vehiculo dron = new DronTransporte("Dron-001");
        Vehiculo camion = new CamionAutonomo("Camion-002");

        gestor.registrarUnidad(dron);
        gestor.registrarUnidad(camion);

        gestor.monitorearFlota();
    }
}
