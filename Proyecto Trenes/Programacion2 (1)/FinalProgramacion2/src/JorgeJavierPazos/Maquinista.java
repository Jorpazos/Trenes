package JorgeJavierPazos;

public class Maquinista extends Empleado {
	//Al ser un identificador es un String
	private String nroLicencia ;
	private int nroViajesRealizados;
	private int categoria ; 
	
	
	public Maquinista(String nombre, String apellido, String dni, String nroLicencia, int nroViajesRealizados,
			int categoria) {
		super(nombre, apellido, dni);
		this.nroLicencia = nroLicencia;
		this.nroViajesRealizados = nroViajesRealizados;
		this.categoria = categoria;
	}





	public String getNroLicencia() {
		return nroLicencia;
	}

	public void setNroLicencia(String nroLicencia) {
		this.nroLicencia = nroLicencia;
	}

	public int getNroViajesRealizados() {
		return nroViajesRealizados;
	}

	public void setNroViajesRealizados(int nroViajesRealizados) {
		this.nroViajesRealizados = nroViajesRealizados;
	}

	public int getCategoria() {
		return categoria;
	}

	public void setCategoria(int categoria) {
		this.categoria = categoria;
	}





	public void mostrarDetalle() {
		System.out.println("Maquinista: " + nombre + " " + apellido + " - DNI: " + dni);
        System.out.println("Licencia: " + nroLicencia + " - Viajes: " + nroViajesRealizados + " - Categoría: " + categoria);
	};
	
}
