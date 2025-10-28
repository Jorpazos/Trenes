package JorgeJavierPazos;

public class Carga extends Tren {
	private String tipoCarga;

	public Carga(String codigo, Empleado maquinista, Empleado guarda, String tren, String fecha, String horaSalida,
			String estacionSalida, String estacionDestino, int nroParadas, String id, int cantidadVagones,
			String tipoCarga) {
		super(codigo, maquinista, guarda, tren, fecha, horaSalida, estacionSalida, estacionDestino, nroParadas, id,
				cantidadVagones);
		this.tipoCarga = tipoCarga;
	}

	public String getTipoCarga() {
		return tipoCarga;
	}

	public void setTipoCarga(String tipoCarga) {
		this.tipoCarga = tipoCarga;
	}
	
	public void mostrarDetalle() {
		System.out.println("Tipo de carga : "+tipoCarga);
	}
	
}
