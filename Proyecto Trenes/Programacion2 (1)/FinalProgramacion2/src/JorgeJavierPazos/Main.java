package JorgeJavierPazos;
import java.util.ArrayList;
import java.util.Scanner;


public class Main {

	public static void main(String[] args) {
		ArrayList<Viaje> viajes = new ArrayList<Viaje>();
		ArrayList<Empleado> empleados = new ArrayList<Empleado>();
		
		Scanner s = new Scanner(System.in);
		
		// Cargar empleados Maquinistas
		Empleado.getE().add(new Maquinista("Carlos", "Pérez", "5678", "LIC123", 150, 3));
		Empleado.getE().add(new Maquinista("Laura", "Martínez", "7890", "LIC456", 90, 2));

		// Cargar empleados Guardas
		Empleado.getE().add(new Guarda("Ana", "Gómez", "9012", 5, "día"));
		Empleado.getE().add(new Guarda("Luis", "Fernández", "3456", 12, "noche"));
		
		// Buscar empleados ya cargados por DNI
		Empleado m1 = Empleado.buscarPorDni("5678"); // Carlos Pérez - Maquinista
		Empleado g1 = Empleado.buscarPorDni("9012"); // Ana Gómez - Guarda

		Empleado m2 = Empleado.buscarPorDni("7890"); // Laura Martínez - Maquinista
		Empleado g2 = Empleado.buscarPorDni("3456"); // Luis Fernández - Guarda

		
		
		// Crear viajes hardcodeados
		Viaje v1 = new Viaje.infoViaje(
		    "V001", m1, g1, "Toyota", "01/12/2020", "11:20", "Pilar", "Derqui", 3
		);

		Viaje v2 = new Viaje.infoViaje(
		    "V002", m2, g2, "Renfe", "15/01/2021", "14:45", "Moreno", "Once", 2
		);

		// Agregar a la lista de viajes
		Viaje.viaje.add(v1);
		Viaje.viaje.add(v2);

		
		int seleccion;
		
	       boolean salir = false;
	       do{
	    	   Pantalla.mostrarMenu();
	    	   seleccion = Pantalla.leerEntero(s);
	    	   			    	   
	    	   switch(seleccion){
            case 1:
                System.out.println("Has seleccionado la opcion 1");
                Viaje.crearViaje();
                break;
            case 2:
                System.out.println("Has seleccionado la opcion 2");
                String destino = Pantalla.leerString(s);
                Viaje.buscarViajesPorDestino( destino );
                break;
             case 3:
                System.out.println("Has seleccionado la opcion 3");
                String dni = Pantalla.leerString(s);
                Viaje.buscarViajesPorDniEmpleado(dni);
                break;
             case 4:
                 System.out.println("Has seleccionado la opcion 4");
                 String tipo = Pantalla.leerString(s);
                 Viaje.buscarViajesPorTipoTren(tipo);
                 break;
             case 5:
                 System.out.println("Has seleccionado la opcion 5");
                 String id = Pantalla.leerString(s);
                 Tren.buscarTrenId(id);
                 break;
             case 6:
                 System.out.println("Has seleccionado la opcion 6");
                 Tren.buscarTrenConMasVagones();
                 break;
             case 7:
                 System.out.println("Has seleccionado la opcion 7");
                 String EmpleadoDni = Pantalla.leerString(s);
                 Empleado.buscarPorDni(EmpleadoDni);
                 break;
             case 8:
                salir=true;
                break;
             default:
                System.out.println("Solo números entre 1 y 8");
        }

	       }
	       while(!salir);
		
	}


}
