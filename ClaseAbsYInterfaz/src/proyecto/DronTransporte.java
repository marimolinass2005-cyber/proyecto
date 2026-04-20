package proyecto;

/**
 * Proyecto: Sistema de Ecosistema Logístico Inteligente
 * Estudiante: Maria Molina
 * 
 * Clase que representa un dron de transporte
 * Hereda de la clase abstracta Vehiculo e implementa la interfaz IConectable
 */
public class DronTransporte extends Vehiculo implements IConectable {
	
	public DronTransporte(String id) {
	       super(id);
    }
	
	@Override
	public void sincronizarGPS() {
		System.out.println("Dron sincronizado a GPS");
	}
	
	@Override
	public void patronMovimiento() {
		System.out.println("El dron se esta elevando en el aire");
		
	}
}
