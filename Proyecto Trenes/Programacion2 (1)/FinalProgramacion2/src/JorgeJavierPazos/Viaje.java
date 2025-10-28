package JorgeJavierPazos;
import java.util.Scanner;

import java.util.ArrayList;


public abstract class Viaje {
	
	protected String codigo;
	protected Empleado maquinista ;
	protected Empleado guarda ;
	protected String tren ; 
	protected String fecha ;
	protected String horaSalida;
	protected String estacionSalida;
	protected String estacionDestino;
	protected int  NroParadas;
	
	protected static ArrayList<Viaje> viaje = new ArrayList<>();
	
	public Viaje(String codigo, Empleado maquinista, Empleado guarda, String tren, String fecha, String horaSalida,
			String estacionSalida, String estacionDestino, int nroParadas) {
		super();
		this.codigo = codigo;
		this.maquinista = maquinista;
		this.guarda = guarda;
		this.tren = tren;
		this.fecha = fecha;
		this.horaSalida = horaSalida;
		this.estacionSalida = estacionSalida;
		this.estacionDestino = estacionDestino;
		NroParadas = nroParadas;
	}


	public String getCodigo() {
		return codigo;
	}


	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}


	public Empleado getMaquinista() {
		return maquinista;
	}


	public void setMaquinista(Empleado maquinista) {
		this.maquinista = maquinista;
	}


	public Empleado getGuarda() {
		return guarda;
	}


	public void setGuarda(Empleado guarda) {
		this.guarda = guarda;
	}


	public String getTren() {
		return tren;
	}


	public void setTren(String tren) {
		this.tren = tren;
	}


	public String getFecha() {
		return fecha;
	}


	public void setFecha(String fecha) {
		this.fecha = fecha;
	}


	public String getHoraSalida() {
		return horaSalida;
	}


	public void setHoraSalida(String horaSalida) {
		this.horaSalida = horaSalida;
	}


	public String getEstacionSalida() {
		return estacionSalida;
	}


	public void setEstacionSalida(String estacionSalida) {
		this.estacionSalida = estacionSalida;
	}


	public String getEstacionDestino() {
		return estacionDestino;
	}


	public void setEstacionDestino(String estacionDestino) {
		this.estacionDestino = estacionDestino;
	}


	public int getNroParadas() {
		return NroParadas;
	}


	public void setNroParadas(int nroParadas) {
		NroParadas = nroParadas;
	}
	
	public void mostrarDetalle() {
		System.out.println("Codigo : "+ codigo);
		System.out.println("Maquinista : "+ getMaquinista().getNombre() + " " + getMaquinista().getApellido());
		System.out.println("Guarda : "+ getGuarda().getNombre() + " " + getGuarda().getApellido());
		System.out.println("Tren : "+ tren);
		System.out.println("Fecha : "+fecha);
		System.out.println("Horario de Salida : "+ horaSalida);
		System.out.println("Estacion de Salida : "+ estacionSalida);
		System.out.println("Estacion de Destino : "+estacionDestino); 
		System.out.println("N° de Paradas : "+NroParadas);
	}
	
	public static ArrayList<Viaje> buscarViajesPorDestino(String destino) {
		ArrayList<Viaje> viajesXDestino = new ArrayList<>();
		for(int i=0 ; i < viaje.size() ; i++ ) {
			if(viaje.get(i).getEstacionDestino().equalsIgnoreCase(destino)) {
				viajesXDestino.add(viaje.get(i));
			}
		}
		
		if (viajesXDestino == null ) {
            System.out.println("No se encontraron viajes con ese destino.");
        } else {
            for (int i = 0; i < viajesXDestino.size(); i++) {
                viajesXDestino.get(i).mostrarDetalle();
                System.out.println("----------------------------");
            }
        } 
		
		return viajesXDestino ; 
	}
	
	public static  ArrayList<Viaje> buscarViajesPorDniEmpleado(String dni){
		ArrayList<Viaje> viajesXDni = new ArrayList<>();
		for(int i = 0 ; i < viaje.size() ; i++ ) {
			if(viaje.get(i).getMaquinista().getDni().equals(dni) || viaje.get(i).getGuarda().getDni().equals(dni)) {
				viajesXDni.add(viaje.get(i));
			}
		}
		
		if (viajesXDni == null ) {
            System.out.println("No se encontraron viajes con ese DNI");
        } else {
            for (int i = 0; i < viajesXDni.size(); i++) {
                viajesXDni.get(i).mostrarDetalle();
                System.out.println("----------------------------");
            }
        } 
		
		return viajesXDni ;
	}
	
	public static ArrayList<Viaje> buscarViajesPorTipoTren(String tipo){
		ArrayList<Viaje> viajeXTipoTren = new ArrayList<>();
		for(int i = 0; i < viaje.size(); i++) {
			if(viaje.get(i).getTren().equalsIgnoreCase(tipo)) {
				viajeXTipoTren.add(viaje.get(i));
			}
		}
		if (viajeXTipoTren == null ) {
            System.out.println("No se encontraron viajes con ese Tren");
        } else {
            for (int i = 0; i < viajeXTipoTren.size(); i++) {
                viajeXTipoTren.get(i).mostrarDetalle();
                System.out.println("----------------------------");
            }
        }
		
		return viajeXTipoTren ; 
	}
	
	//Tuve que generar una subclase que depende de la clase viaje, ya que para la funcion crearViaje() no puedo usar una clase abstracta como viaje, una nueva me permitiria seguir operando para cargar el viaje
	
	public static class infoViaje extends Viaje {
	    public infoViaje(String codigo, Empleado maquinista, Empleado guarda, String tren, String fecha, String horaSalida,
	                     String estacionSalida, String estacionDestino, int nroParadas) {
	        super(codigo, maquinista, guarda, tren, fecha, horaSalida, estacionSalida, estacionDestino, nroParadas);
	    }
	}
	
	public static void crearViaje() {
		Scanner scan =new Scanner(System.in);
		
		System.out.println("Insertar codigo de viaje : ");
		String codigo = scan.nextLine();
		
		System.out.print("Ingrese el DNI del maquinista: ");
	    String dniM = scan.nextLine();
	    Empleado maquinista = Empleado.buscarPorDni(dniM);
	    
		
	    System.out.print("Ingrese el DNI del guarda: ");
	    String dniG = scan.nextLine();
	    Empleado guarda = Empleado.buscarPorDni(dniG);
	    
	    
		System.out.println("Ingrese que tipo de Tren es :  ");
		String tren = scan.nextLine();
		
		
		System.out.println("Coloque la fecha del viaje : (Ej 9/12/2018) ");
		String fecha = scan.nextLine();
		
		System.out.println("Ingrese la hora de salida (Ej. 12:00 ) : ");
		String horaSalida = scan.nextLine();
		
		
		System.out.println("Ingrese la estacion de salida : ");
		String estacionSalida = scan.nextLine();
		
		
		System.out.println("Ingrese la estacion de destino : ");
		String estacionDestino = scan.nextLine();
		
		
		System.out.println("Ingrese el numero de paradas (Solo se puede hasta 5 paradas) ");
		int paradas = scan.nextInt();
		scan.nextLine(); 
		if (paradas > 5) {
			System.out.println("Máximo permitido es 5. Se asignará 5.");
			paradas = 5;
		}
		
		//Ya que no se puede instaciar una clase abstracta se genero una nueva y en este apartado la llamo, para luego agregarla a mi Array de viajes osea creando un viaje nuevo
		
		
		Viaje nuevoViaje = new infoViaje(codigo,maquinista,guarda,tren,fecha,horaSalida,estacionSalida,estacionDestino, paradas); 
		System.out.println("----------------¡Generaste un viaje exitosamente!----------------");
		viaje.add(nuevoViaje);
		
	}
}
	
