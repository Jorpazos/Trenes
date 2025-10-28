package JorgeJavierPazos;
import java.util.ArrayList;

public abstract class Tren extends Viaje {
	protected String id ; 
	protected int cantidadVagones;
	
	
	public Tren(String codigo, Empleado maquinista, Empleado guarda, String tren, String fecha, String horaSalida,
			String estacionSalida, String estacionDestino, int nroParadas, String id, int cantidadVagones) {
		super(codigo, maquinista, guarda, tren, fecha, horaSalida, estacionSalida, estacionDestino, nroParadas);
		this.id = id;
		this.cantidadVagones = cantidadVagones;
	}

	protected static ArrayList<Tren> tren =  new ArrayList<>();

	public String getId() {
		return id;
	}


	public void setId(String id) {
		this.id = id;
	}


	public int getCantidadVagones() {
		return cantidadVagones;
	}


	public void setCantidadVagones(int cantidadVagones) {
		this.cantidadVagones = cantidadVagones;
	}
	
	
	public static Tren buscarTrenConMasVagones() {
		Tren trenConMasVagones = null  ;
		
		for(int i = 0; i < tren.size() ; i++) {
			if(tren.get(i).getCantidadVagones() > trenConMasVagones.getCantidadVagones() ) {
				trenConMasVagones = tren.get(i);
			}
		}
		
		System.out.println("El Tren con mas vagones es el : "+trenConMasVagones.getCodigo());
		
		return trenConMasVagones ;
	}
	
	public void mostrarDetalle() {
		System.out.println("Identificacion del Tren : "+id);
		System.out.println("Cantidad de vagones : "+cantidadVagones);
	}
	
	public static Tren buscarTrenId(String numero) {
		for(int i = 0  ; i < tren.size() ; i++) {
			if(tren.get(i).getId().equals(numero)) {
				return tren.get(i);
			}
		}
		return null ;
	}
}
