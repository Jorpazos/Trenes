package JorgeJavierPazos;
import java.util.Scanner;

public class Pantalla {
	
	public static void imprimirMensaje(String mensaje) {
		System.out.println(mensaje);
	}
	
	public static void imprimirError(String mensaje) {
		System.out.println("* Atención: "+mensaje);
	}
	
	public static int leerEntero(Scanner s) {
		int temp = 0;
		
		while(!s.hasNextInt()) {
			s.nextLine();
				imprimirMensaje("Debe ingrear un número");
			}
		
		temp = s.nextInt();
		return temp;
	}
	
	public static String leerString(Scanner s) {
		
		String linea = null;
		boolean stringOk = false;
		
		while(stringOk != true) {
			linea = s.nextLine();
			if(linea != "" && linea != null){
				stringOk = true;
			}else {
				imprimirError("Debe ingrear un valor");
			
			}
		}
		return linea;
	}
	
	public static void mostrarMenu() {
		
		imprimirMensaje("*** Seleccione una opción ***");
		imprimirMensaje("1- Cargar un viaje");
		imprimirMensaje("2- Buscar viajes por Destino");
		imprimirMensaje("3- Buscar viajes por DNI de Empleado");
		imprimirMensaje("4- Buscar viajes por Tipo de Tren ");
		imprimirMensaje("5- Buscar Tren por ID");
		imprimirMensaje("6- Buscar Tren con mas vagones");
		imprimirMensaje("7- Buscar Empleado ");
		imprimirMensaje("8- Salir ");
	}
}
