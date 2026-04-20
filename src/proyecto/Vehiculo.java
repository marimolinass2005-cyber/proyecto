package proyecto;

/**
 * Proyecto: Sistema de Ecosistema Logístico Inteligente
 * Estudiante: Maria Molina
 * 
 * Clase abstracta que representa la identidad base de cualquier vehículo
 */
public abstract class Vehiculo {
	
	private String id;
	
	public Vehiculo(String id) {
		this.id= id;				
	}
	
	public String getId() {
		return this.id;
	}
	
	// Método abstracto que obliga a las subclases a definir su comportamiento
	public abstract void patronMovimiento();
	
}
