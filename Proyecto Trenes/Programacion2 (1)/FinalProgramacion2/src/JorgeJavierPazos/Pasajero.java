package JorgeJavierPazos;

public class Pasajero extends Tren {
	private String tipoMotor;

	public Pasajero(String codigo, Empleado maquinista, Empleado guarda, String tren, String fecha, String horaSalida,
			String estacionSalida, String estacionDestino, int nroParadas, String id, int cantidadVagones,
			String tipoMotor) {
		super(codigo, maquinista, guarda, tren, fecha, horaSalida, estacionSalida, estacionDestino, nroParadas, id,
				cantidadVagones);
		this.tipoMotor = tipoMotor;
	}

	public String getTipoMotor() {
		return tipoMotor;
	}

	public void setTipoMotor(String tipoMotor) {
		this.tipoMotor = tipoMotor;
	}
	
	public void mostrarDetalle() {
		System.out.println("Tipo de Motor : "+tipoMotor);
	}
	
}
