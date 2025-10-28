package JorgeJavierPazos;
import java.util.ArrayList;


public abstract class Empleado {
	

	protected String  nombre ; 
	protected String  apellido ;
	//El DNI al ser un numero identificatorio debe ser un string mas que un int
	protected  String  dni ;
	
	protected static ArrayList<Empleado> e = new ArrayList<>();
	
	
	
	public Empleado(String nombre, String apellido, String dni) {
		super();
		this.nombre = nombre;
		this.apellido = apellido;
		this.dni = dni;
	}
	
	

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public static ArrayList<Empleado> getE() {
		return e;
	}

	public static void setE(ArrayList<Empleado> e) {
		Empleado.e = e;
	}



	public abstract void mostrarDetalle();
	
	public static Empleado buscarPorDni(String dni) {
		for(int i = 0 ; i < Empleado.e.size(); i++) {
			if(e.get(i).dni.equals(dni)) {
				return e.get(i) ;
			}
		}
		
		//se agrega un return null ya que si no existe el dni no tendria retorno
		
		return null;
	};
	
}
