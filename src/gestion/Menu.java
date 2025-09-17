package gestion;

import java.util.Scanner;

public class Menu {
	
	private Scanner sc;
	
	public Menu(Scanner sc) {
		this.sc = sc;
	}
	
	public int opcion() {
		
		System.out.println("\nIngrese el número de la opción seleccionada");
	    int opcionSeleccionada;
	    while (!sc.hasNextInt()) { // Verifica si la próxima entrada NO es un entero
	        System.out.println("Entrada inválida. Por favor, ingrese un número.");
	        sc.next(); // Consume la entrada inválida
	    }
	    opcionSeleccionada = sc.nextInt();
	    sc.nextLine(); // Consume el resto de la línea
	    return opcionSeleccionada;
	}
	
	public int mostrarMenu() {
		int numeroOpcion = 1;
		System.out.println("\n"+"*".repeat(17)+" Menú Principal "+"*".repeat(17));
		System.out.printf("(%d) Sucursales.\n",numeroOpcion++);
		System.out.printf("(%d) Libros.\n",numeroOpcion++);
		System.out.printf("(%d) Préstamos.\n",numeroOpcion++);
		System.out.printf("(%d) Usuarios.\n",numeroOpcion++);
		System.out.printf("(%d) Reportes.\n",numeroOpcion++);
		System.out.printf("(%d) Salir.\n",numeroOpcion++);
		
		return opcion();
	}
	
	public int mostrarSubmenuSucursales() {
		int numeroOpcion = 0;
		
		System.out.println("\n"+"-".repeat(20)+" Sucursales "+"-".repeat(20));
		System.out.printf("(%d) <-- Volver al menú principal.\n",numeroOpcion++);
		System.out.printf("(%d) Mostrar todas las sucursales.\n",numeroOpcion++);
		System.out.printf("(%d) Mostrar todos los libros de la sucursal.\n",numeroOpcion++);
		System.out.printf("(%d) Tranferir libro de sucursal.\n",numeroOpcion++);
		System.out.println(" Buscar sucursales por: "+"-".repeat(34));
		System.out.printf("(%d) Nombre.\n",numeroOpcion++);
		System.out.printf("(%d) Dirección.\n",numeroOpcion++);
		System.out.printf("(%d) Código.\n",numeroOpcion++);
		return opcion();
	}
	
	public int mostrarSubmenuLibros() {
		int numeroOpcion = 0;
		
		System.out.println("\n"+"-".repeat(22)+" Libros "+"-".repeat(22));
		System.out.printf("(%d) <-- Volver al menú principal.\n",numeroOpcion++);
		System.out.printf("(%d) Mostrar todos los libros.\n",numeroOpcion++);
		System.out.printf("(%d) Mostrar sólo los disponibles.\n",numeroOpcion++);
		System.out.printf("(%d) Tranferir libro de sucursal.\n",numeroOpcion++);
		System.out.println("Buscar libros por: "+"-".repeat(22));
		System.out.printf("(%d) Título.\n",numeroOpcion++);
		System.out.printf("(%d) Autor.\n",numeroOpcion++);
		System.out.printf("(%d) Año.\n",numeroOpcion++);
		System.out.printf("(%d) ISBN.\n",numeroOpcion++);
		System.out.printf("(%d) Género.\n",numeroOpcion++);
		System.out.printf("(%d) Sucursal.\n",numeroOpcion++);
		
		return opcion();
	}
	
	public int mostrarSubmenuPrestamos() {
		int numeroOpcion = 0;
		
		System.out.println("\n"+"-".repeat(22)+" Préstamos "+"-".repeat(22));
		System.out.printf("(%d) <-- Volver al menú principal.\n",numeroOpcion++);
		System.out.printf("(%d) Prestar libro.\n",numeroOpcion++);
		System.out.printf("(%d) Devolver libro.\n",numeroOpcion++);
		System.out.printf("(%d) Extender fecha de devolución.\n",numeroOpcion++);
		System.out.printf("(%d) Mostrar préstamos activos del usuario.\n",numeroOpcion++);
		System.out.printf("(%d) Mostrar historial de préstamos del usuario.\n",numeroOpcion++);

		return opcion();
	}
	
	public int mostrarSubmenuUsuarios() {
		int numeroOpcion = 0;
		System.out.println("\n"+"-".repeat(22)+" Usuarios "+"-".repeat(22));
		System.out.printf("(%d) <-- Volver al menú principal.\n",numeroOpcion++);
		System.out.printf("(%d) Registrar Usuario.\n",numeroOpcion++);
		System.out.printf("(%d) Editar Usuario.\n",numeroOpcion++);
		System.out.printf("(%d) Cambiar Sucursal de Usuario.\n",numeroOpcion++);
		System.out.printf("(%d) Eliminar Usuario.\n",numeroOpcion++);

		return opcion();
	}
	
	public int mostrarEditarUsuario() {
		int numeroOpcion = 0;
		System.out.println("\n"+"-".repeat(22)+" Editar Usuario "+"-".repeat(22));
		System.out.printf("(%d) <-- Salir.\n",numeroOpcion++);
		System.out.printf("(%d) Editar nombre Usuario.\n",numeroOpcion++);
		System.out.printf("(%d) Editar RUT.\n",numeroOpcion++);
		System.out.printf("(%d) Editar correo.\n",numeroOpcion++);
		return opcion();
	}
	
	public int mostrarSubmenuReportes() {
	    int numeroOpcion = 0;
	    System.out.println("\n"+"-".repeat(22)+" Reportes "+"-".repeat(22));
	    System.out.printf("(%d) <-- Volver al menú principal.\n",numeroOpcion++);
	    System.out.printf("(%d) Libros más prestados por sucursal.\n",numeroOpcion++);
	    System.out.printf("(%d) Usuarios con más préstamos activos.\n",numeroOpcion++);
	    System.out.printf("(%d) Préstamos vencidos.\n",numeroOpcion++);
	    return opcion();
	}

}
