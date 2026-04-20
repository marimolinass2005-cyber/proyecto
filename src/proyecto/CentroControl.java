package proyecto;
import java.util.ArrayList;

/**
 * Clase encargada de administrar y controlar la flota de vehículos
 */
public class CentroControl {
	private ArrayList<Vehiculo> vehiculos ;
	
	public CentroControl() {
		vehiculos = new ArrayList<>();
	}
	
	public void registrarUnidad(Vehiculo v) {
		vehiculos.add(v);
	}
	
	public void monitorearFlota() {
		for (int i= 0; i < vehiculos.size() ;i++) {
			 Vehiculo v = vehiculos.get(i);
			 v.patronMovimiento();	
		}
	}
	
}
