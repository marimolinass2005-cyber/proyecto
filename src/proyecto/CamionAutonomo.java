package proyecto;

/**
 * Proyecto: Sistema de Ecosistema Logístico Inteligente
 * Estudiante: Maria Molina
 * 
 * Clase que representa un camion autonomo
 * Hereda de la clase abstracta Vehiculo y define su propio
 * patrón de movimiento.
 */
public class CamionAutonomo extends Vehiculo  {
	
	public CamionAutonomo(String id) {
		  super(id);
	}
	
    @Override
    public void patronMovimiento() {
		 System.out.println("El camión se mueve por la carretera");
    }
	    
}


	
  