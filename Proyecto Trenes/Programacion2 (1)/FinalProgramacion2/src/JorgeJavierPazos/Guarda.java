package JorgeJavierPazos;

public class Guarda extends Empleado {
	private int aniosExperiencia;
	 private String turno ;
	 
	public Guarda(String nombre, String apellido, String dni, int aniosExperiencia, String turno) {
		super(nombre, apellido, dni);
		this.aniosExperiencia = aniosExperiencia;
		this.turno = turno;
	}

	public int getAniosExperiencia() {
		return aniosExperiencia;
	}

	public void setAniosExperiencia(int aniosExperiencia) {
		this.aniosExperiencia = aniosExperiencia;
	}

	public String getTurno() {
		return turno;
	}

	public void setTurno(String turno) {
		this.turno = turno;
	}
	
	public void calcularTurno() {
		 if(aniosExperiencia > 10 ) {
			turno= "noche";
		}else {
			turno= "dia";
		}
	}
	
	public void mostrarDetalle() {
		calcularTurno();
		System.out.println("Guarda: " + nombre + " " + apellido + " - DNI: " + dni);
        System.out.println("Años de experiencia: " + aniosExperiencia + " - Turno: " + turno  );
	};
	 
	
	
	 
}
