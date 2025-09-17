/**
 * 
 */
package gestion;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class SistemaBiblioteca {

	/**
	 * Bandera que controla la ejecución del bucle principal.
	 */
	static boolean continuarMain = true;

	static Scanner sc = new Scanner(System.in);
	static ArrayList<Sucursal> sucursales = new ArrayList<Sucursal>();
	static ArrayList<Prestamo> prestamos = new ArrayList<Prestamo>();
	static ArrayList<Usuario> usuarios = new ArrayList<Usuario>();
	static ArrayList<Libro> libros = new ArrayList<Libro>();
	
	static Menu menu = new Menu(sc);

	public static void main(String[] args) {
		

		mostrarBienvenida();
		System.out.println("*Presione 0 para cargar datos de prueba*");
		do {
			ejecutarOpcion(menu.mostrarMenu());
			
		} while (continuarMain);

		sc.close();
	}

	public static void mostrarBienvenida() {
		System.out.println("=".repeat(50));
		System.out.println("-".repeat(6) + " BIENVENIDO AL SISTEMA DE BIBLIOTECAS " + "-".repeat(6));
		System.out.println("=".repeat(50));
	}

	public static void ejecutarOpcion(int opcion) {
		switch (opcion) {
		case 0: // CARGAR DATOS DE PRUEBA
			llenarDatosPrueba();
			break;
		case 1: // Submenú de Sucursales.
			manejarSubmenuSucursales();
			break;
		case 2: // Submenú de Libros
			manejarSubmenuLibros();
			break;
		case 3: // Submenú de Préstamos.
			manejarSubmenuPrestamos();
			break;
		case 4: // Submenú de Usuarios.
			manejarSubmenuUsuarios();
			break;
		case 5: // Submenú de Reportes.
			manejarSubmenuReportes();
			break;
		case 6: // SALIR
			continuarMain = false;
			System.out.printf("El programa ha finalizado.\n");
			break;
		default:
			System.out.printf("Opción no válida, intente nuevamente.\n");
			break;
		}
	}

	private static void manejarSubmenuSucursales() {
		int opcionSucursales = -1;
		do {

			opcionSucursales = menu.mostrarSubmenuSucursales();
			switch (opcionSucursales) {
			case 0: // Volver al menú principal.
				System.out.printf("Salir.\n");
				// opcionSucursales = 0;
				break;
			case 1: // Muestra todas las sucursales.
				System.out.printf("Mostrar todas las sucursales.\n");
				try {
					mostrarTodasSucursales();
				} catch (IllegalArgumentException e) {
					System.out.println(e);
				}
				break;
			case 2:
				System.out.printf("Mostrar todos los libros de la sucursal.\n");
				try {
					mostrarLibrosPor(solicitarString("Ingrese el nombre de la sucursal:"), "sucursal");

				} catch (IllegalArgumentException e) {
					System.out.println(e);
				}
				break;
			case 3:
				try {
					transferirLibroSucursal(solicitarString("Ingrese el título que desea transferir: "),
							solicitarString("Ingrese el nombre de la sucursal de origen: "),
							solicitarString("Ingrese el nombre de la sucursal de destino: "));
				} catch (IllegalArgumentException e) {
					System.out.println(e);
				}
				break;
			case 4:
				System.out.printf("Buscar sucursal por Nombre.\n");
				Sucursal s1 = buscarSucursalPor(solicitarString("Ingrese el nombre de la sucursal:"), "nombre");
				if (s1 != null) {
					System.out.println(s1.toString());
				}
				break;
			case 5:
				System.out.printf("Buscar sucursal por Dirección.\n");
				Sucursal s2 = buscarSucursalPor(solicitarString("Ingrese la dirección de la sucursal:"), "dirección");
				if (s2 != null) {
					System.out.println(s2.toString());
				}
				break;
			case 6:
				System.out.printf("Buscar sucursal por Código.\n");
				Sucursal s3 = buscarSucursalPor(solicitarString("Ingrese el código de la sucursal:"), "código");
				if (s3 != null) {
					System.out.println(s3.toString());
				}
				break;
			default:
				System.out.printf("Opción no válida, intente nuevamente.\n");
				break;
			}
		} while (opcionSucursales != 0);

	}

	private static void manejarSubmenuLibros() {
		int opcionLibros = -1;
		do {
			opcionLibros = menu.mostrarSubmenuLibros();
			switch (opcionLibros) {
			case 0: // Volver al menú principal.
				break;
			case 1:
				System.out.printf("Mostrar todos los libros.\n");
				mostrarTodosLosLibros();
				break;
			case 2:
				System.out.printf("Mostrar sólo los disponibles.\n");
				try {
					mostrarLibrosPor("disponible", "disponible");
				} catch (IllegalArgumentException e) {
					System.out.println(e);
				}
				break;
			case 3: //
				System.out.printf("Tranferir libro de sucursal.\n");
				try {
					transferirLibroSucursal(solicitarString("Ingrese el título que desea transferir: "),
							solicitarString("Ingrese el nombre de la sucursal de origen: "),
							solicitarString("Ingrese el nombre de la sucursal de destino: "));
				} catch (IllegalArgumentException e) {
					System.out.println(e);
				}

				break;
			case 4: //
				System.out.printf("Buscar libros por Título.\n");
				try {
					mostrarLibrosPor(solicitarString("Ingrese el título que desea buscar: "), "título");
				} catch (IllegalArgumentException e) {
					System.out.println(e);
				}
				break;
			case 5: //
				System.out.printf("Buscar libros por Autor.\n");
				try {
					mostrarLibrosPor(solicitarString("Ingrese el autor que desea buscar: "), "autor");
				} catch (IllegalArgumentException e) {
					System.out.println(e);
				}
				break;
			case 6: //
				System.out.printf("Buscar libros por Año.\n");
				try {
					mostrarLibrosPor(solicitarString("Ingrese el año que desea buscar: "), "anio");
				} catch (IllegalArgumentException e) {
					System.out.println(e);
				}
				break;
			case 7: //
				System.out.printf("Buscar libros por ISBN.\n");
				try {
					mostrarLibrosPor(solicitarString("Ingrese el ISBN que desea buscar: "), "isbn");
				} catch (IllegalArgumentException e) {
					System.out.println(e);
				}
				break;
			case 8: //
				System.out.printf("Buscar libros por Género.\n");
				try {
					mostrarLibrosPor(solicitarString("Ingrese el género que desea buscar: "), "género");
				} catch (IllegalArgumentException e) {
					System.out.println(e);
				}
				break;
			case 9: //
				System.out.printf("Buscar libro por Sucursal.\n");
				try {
					mostrarLibrosPor(solicitarString("Ingrese la sucursal que desea buscar: "), "sucursal");
				} catch (IllegalArgumentException e) {
					System.out.println(e);
				}
				break;
			default:
				System.out.printf("Opción no válida, intente nuevamente.\n");
				break;
			}
		} while (opcionLibros != 0);
	}

	private static void manejarSubmenuPrestamos() {
		int opcionPrestamos = -1;
		do {
			opcionPrestamos = menu.mostrarSubmenuPrestamos();
			switch (opcionPrestamos) {
			case 0:
				break;
			case 1:
				System.out.printf("Prestar libro.\n");
				try {
					prestarLibro(solicitarString("Ingrese el RUT del usuario: "),
							solicitarString("Ingrese el título del libro: "),
							solicitarString("Ingrese el nombre de la sucursal: "));
				} catch (IllegalArgumentException e) {
					System.out.println(e);
				}
				break;
			case 2:
				System.out.printf("Devolver libro.\n");
				try {
					devolverLibro(solicitarString("Ingrese el RUT del usuario: "),
							solicitarString("Ingrese el título del libro: "));
				} catch (IllegalArgumentException e) {
					System.out.println(e);
				}
				break;
			case 3:
				System.out.printf("Extender fecha de devolución.\n");
				try {
					extenderFechaPrestamo(solicitarString("Ingrese el RUT del usuario: "),
							solicitarString("Ingrese el título del libro: "));
				} catch (IllegalArgumentException e) {
					System.out.println(e);
				}
				break;
			case 4:
				mostrarPrestamosActivosUsuario(solicitarString("Ingrese el RUT del usuario: "));
				break;
			case 5:
				mostrarHistorialPrestamosUsuario(solicitarString("Ingrese el RUT del usuario: "));
				break;
			default:
				System.out.printf("Opción no válida, intente nuevamente.\n");
				break;
			}
		} while (opcionPrestamos != 0);

	}

	private static void manejarSubmenuUsuarios() {
		int opcionUsuarios = -1;
		do {
			opcionUsuarios = menu.mostrarSubmenuUsuarios();
			switch (opcionUsuarios) {
			case 0: // Volver al menú principal.
				break;
			case 1:
				System.out.printf("Registrar Usuario.\n");
				try {
					Usuario nuevoUsuario = registrarUsuario();
					System.out.println("Usuario registrado exitosamente: " + nuevoUsuario.toString());
				} catch (IllegalArgumentException e) {
					System.out.println(e);
				}
				break;
			case 2:
				System.out.printf("Editar Usuario.\n");
				editarUsuario();
				break;
			case 3: //
				System.out.printf("Cambiar Sucursal de Usuario.\n");
				try {
					cambiarSucursalUsuario(solicitarString("Ingrese el RUT del usuario: "),
							solicitarString("Ingrese el nombre de la nueva sucursal: "));
				} catch (IllegalArgumentException e) {
					System.out.println(e);
				}
				break;
			case 4: //
				System.out.printf("Eliminar Usuario.\n");
				try {
					eliminarUsuario(solicitarString("Ingrese el RUT del usuario a eliminar: "));
				} catch (IllegalArgumentException e) {
					System.out.println(e);
				}
				break;
			case 5: //
				Usuario usuarioEncontrado = buscarUsuarioPorRut(solicitarString("Ingrese el RUT del usuario: "));
				if (usuarioEncontrado != null) {
					System.out.println(usuarioEncontrado.toString());
				}
				break;
			case 6: //
				mostrarTodosLosUsuarios();
				break;
			case 7: //
				break;
			default:
				System.out.printf("Opción no válida, intente nuevamente.\n");
				break;
			}
		} while (opcionUsuarios != 0);
	}

	private static void manejarSubmenuReportes() {
		int opcionReportes = -1;
		do {
			opcionReportes = menu.mostrarSubmenuReportes();
			switch (opcionReportes) {
			case 0:
				break;
			case 1:
				librosMasPrestadosPorSucursal();
				break;
			case 2:
				usuariosConMasPrestamoActivos();
				break;
			case 3:
				prestamosVencidos();
				break;
			case 4:
				estadisticasGeneralesDelSistema();
				break;
			default:
				System.out.printf("Opción no válida, intente nuevamente.\n");
				break;
			}
		} while (opcionReportes != 0);
	}

	/**
	 * Presta un libro a un usuario en una sucursal específica
	 */
	public static void prestarLibro(String rutUsuario, String tituloLibro, String nombreSucursal) {
		// Validar entradas
		if (rutUsuario == null || rutUsuario.trim().isEmpty() || tituloLibro == null || tituloLibro.trim().isEmpty()
				|| nombreSucursal == null || nombreSucursal.trim().isEmpty()) {
			System.out.println("Error: Todos los campos son obligatorios.");
			return;
		}

		// Buscar usuario
		Usuario usuario = buscarUsuarioPorRut(rutUsuario);
		if (usuario == null) {
			System.out.println("Error: Usuario no encontrado.");
			return;
		}

		// Validar máximo de préstamos (5)
		int prestamosActivos = contarPrestamosActivosUsuario(rutUsuario);
		if (prestamosActivos >= 5) {
			System.out.println("Error: El usuario ya tiene el máximo de 5 préstamos activos.");
			return;
		}

		// Buscar sucursal
		Sucursal sucursal = buscarSucursalPor(nombreSucursal, "nombre");
		if (sucursal == null) {
			System.out.println("Error: Sucursal no encontrada.");
			return;
		}

		// Validar que el usuario esté afiliado a la sucursal
		if (!usuario.getSucursalAfiliada().getNombre().equalsIgnoreCase(nombreSucursal)) {
			System.out.println("Error: El usuario no está afiliado a esta sucursal.");
			return;
		}

		// Buscar libro en la sucursal
		Libro libro = sucursal.buscarLibroPorTitulo(tituloLibro);
		if (libro == null) {
			System.out.println("Error: El libro no se encuentra en esta sucursal.");
			return;
		}

		// Validar disponibilidad
		if (!libro.isDisponible()) {
			System.out.println("Error: El libro no está disponible para préstamo.");
			return;
		}

		// Crear préstamo
		Prestamo nuevoPrestamo = new Prestamo(libro, usuario, sucursal);
		prestamos.add(nuevoPrestamo);

		// Marcar libro como no disponible
		libro.setDisponible(false);

		System.out.println("Préstamo realizado exitosamente:");
		System.out.println("- Usuario: " + usuario.getNombre());
		System.out.println("- Libro: " + libro.getTitulo());
		System.out.println("- Fecha de préstamo: " + nuevoPrestamo.getFechaPrestamo());
		System.out.println("- Fecha de vencimiento: " + nuevoPrestamo.getFechaVencimiento());
	}

	// =============== SISTEMA DE PRÉSTAMOS ===============

	/**
	 * Devuelve un libro prestado por un usuario
	 */
	public static void devolverLibro(String rutUsuario, String tituloLibro) {
		if (rutUsuario == null || rutUsuario.trim().isEmpty() || tituloLibro == null || tituloLibro.trim().isEmpty()) {
			System.out.println("Error: Todos los campos son obligatorios.");
			return;
		}

		// Buscar préstamo activo
		Prestamo prestamoActivo = null;
		for (Prestamo prestamo : prestamos) {
			if (prestamo.getUsuario().getRut().equalsIgnoreCase(rutUsuario)
					&& prestamo.getLibroPrestado().getTitulo().equalsIgnoreCase(tituloLibro)
					&& prestamo.getFechaDevolucion() == null) {
				prestamoActivo = prestamo;
				break;
			}
		}

		if (prestamoActivo == null) {
			System.out.println("Error: No se encontró un préstamo activo para este usuario y libro.");
			return;
		}

		// Procesar devolución
		prestamoActivo.setFechaDevolucion(LocalDate.now());
		prestamoActivo.getLibroPrestado().setDisponible(true);

		System.out.println("Devolución realizada exitosamente:");
		System.out.println("- Usuario: " + prestamoActivo.getUsuario().getNombre());
		System.out.println("- Libro: " + prestamoActivo.getLibroPrestado().getTitulo());
		System.out.println("- Fecha de devolución: " + prestamoActivo.getFechaDevolucion());

		// Verificar si estaba vencido
		if (LocalDate.now().isAfter(prestamoActivo.getFechaVencimiento())) {
			long diasRetraso = java.time.temporal.ChronoUnit.DAYS.between(prestamoActivo.getFechaVencimiento(),
					LocalDate.now());
			System.out.println("⚠️  AVISO: Libro devuelto con " + diasRetraso + " días de retraso.");
		}
	}

	/**
	 * Extiende la fecha de vencimiento de un préstamo por 7 días más
	 */
	public static void extenderFechaPrestamo(String rutUsuario, String tituloLibro) {
		if (rutUsuario == null || rutUsuario.trim().isEmpty() || tituloLibro == null || tituloLibro.trim().isEmpty()) {
			System.out.println("Error: Todos los campos son obligatorios.");
			return;
		}

		// Buscar préstamo activo
		Prestamo prestamoActivo = null;
		for (Prestamo prestamo : prestamos) {
			if (prestamo.getUsuario().getRut().equalsIgnoreCase(rutUsuario)
					&& prestamo.getLibroPrestado().getTitulo().equalsIgnoreCase(tituloLibro)
					&& prestamo.getFechaDevolucion() == null) {
				prestamoActivo = prestamo;
				break;
			}
		}

		if (prestamoActivo == null) {
			System.out.println("Error: No se encontró un préstamo activo para este usuario y libro.");
			return;
		}

		// Extender fecha (7 días adicionales)
		LocalDate nuevaFecha = prestamoActivo.getFechaVencimiento().plusDays(7);
		prestamoActivo.setFechaVencimiento(nuevaFecha);

		System.out.println("Fecha de vencimiento extendida exitosamente:");
		System.out.println("- Usuario: " + prestamoActivo.getUsuario().getNombre());
		System.out.println("- Libro: " + prestamoActivo.getLibroPrestado().getTitulo());
		System.out.println("- Nueva fecha de vencimiento: " + nuevaFecha);
	}

	/**
	 * Muestra los préstamos activos de un usuario
	 */
	public static void mostrarPrestamosActivosUsuario(String rutUsuario) {
		if (rutUsuario == null || rutUsuario.trim().isEmpty()) {
			System.out.println("Error: El RUT no puede ser vacío.");
			return;
		}

		System.out.println("\n=== PRÉSTAMOS ACTIVOS ===");
		boolean tienePrestamoActivos = false;

		for (Prestamo prestamo : prestamos) {
			if (prestamo.getUsuario().getRut().equalsIgnoreCase(rutUsuario) && prestamo.getFechaVencimiento() == null) {
				System.out.println("- Libro: " + prestamo.getLibroPrestado().getTitulo());
				System.out.println("  Autor: " + prestamo.getLibroPrestado().getAutor());
				System.out.println("  Fecha préstamo: " + prestamo.getFechaPrestamo());
				System.out.println("  Fecha vencimiento: " + prestamo.getFechaVencimiento());
				System.out.println("  Sucursal: " + prestamo.getSucursal().getNombre());

				if (LocalDate.now().isAfter(prestamo.getFechaVencimiento())) {
					System.out.println("  ⚠️  VENCIDO");
				}
				System.out.println();
				tienePrestamoActivos = true;
			}
		}

		if (!tienePrestamoActivos) {
			System.out.println("El usuario no tiene préstamos activos.");
		}
	}

	/**
	 * Muestra el historial completo de préstamos de un usuario
	 */
	public static void mostrarHistorialPrestamosUsuario(String rutUsuario) {
		if (rutUsuario == null || rutUsuario.trim().isEmpty()) {
			System.out.println("Error: El RUT no puede ser vacío.");
			return;
		}

		System.out.println("\n=== HISTORIAL DE PRÉSTAMOS ===");
		boolean tieneHistorial = false;

		for (Prestamo prestamo : prestamos) {
			if (prestamo.getUsuario().getRut().equalsIgnoreCase(rutUsuario)) {
				System.out.println("- Libro: " + prestamo.getLibroPrestado().getTitulo());
				System.out.println("  Fecha préstamo: " + prestamo.getFechaPrestamo());
				System.out.println("  Fecha vencimiento: " + prestamo.getFechaVencimiento());
				System.out.println("  Fecha devolución: "
						+ (prestamo.getFechaDevolucion() != null ? prestamo.getFechaDevolucion() : "ACTIVO"));
				System.out.println("  Sucursal: " + prestamo.getSucursal().getNombre());
				System.out.println();
				tieneHistorial = true;
			}
		}

		if (!tieneHistorial) {
			System.out.println("El usuario no tiene historial de préstamos.");
		}
	}

	/**
	 * Cuenta los préstamos activos de un usuario
	 */
	private static int contarPrestamosActivosUsuario(String rutUsuario) {
		int contador = 0;
		for (Prestamo prestamo : prestamos) {
			if (prestamo.getUsuario().getRut().equalsIgnoreCase(rutUsuario) && prestamo.getFechaDevolucion() == null) {
				contador++;
			}
		}
		return contador;
	}

	// =============== GESTIÓN COMPLETA DE USUARIOS ===============

	/**
	 * Solicita los datos del usuario y lo registra en una sucursal.
	 * 
	 * @return Retorna el usuario creado.
	 */
	public static Usuario registrarUsuario() {
		String nombre = solicitarString("Ingrese el nombre del usuario:");
		String rut = solicitarRUTValido("Ingrese el RUT del usuario");

		// Verificar que el RUT no esté duplicado
		if (buscarUsuarioPorRut(rut) != null) {
			throw new IllegalArgumentException("Error: Este RUT ya está registrado.");
		}

		String correo = solicitarCorreoValido("Ingrese el correo del usuario:");

		Usuario nuevoUsuario = new Usuario(nombre, rut, correo);

		String sucursal = solicitarString("¿A qué sucursal desea afiliarse? (Presione S para ver las sucursales)");
		if (sucursal.equalsIgnoreCase("S")) {
			mostrarTodasSucursales();
			sucursal = solicitarString("Ingrese el nombre de la sucursal:");
		}

		afiliarUsuarios(nuevoUsuario, sucursal);
		return nuevoUsuario;
	}

	/**
	 * Busca un usuario por su RUT
	 */
	public static Usuario buscarUsuarioPorRut(String rut) {
		if (rut == null || rut.trim().isEmpty()) {
			System.out.println("Error: El RUT no puede ser nulo o vacío.");
			return null;
		}

		for (Sucursal sucursal : sucursales) {
			if (sucursal.getUsuariosAfiliados() != null) {
				for (Usuario usuario : sucursal.getUsuariosAfiliados()) {
					if (usuario.getRut().equalsIgnoreCase(rut.trim())) {
						return usuario;
					}
				}
			}
		}
		System.out.println("Usuario con RUT '" + rut + "' no encontrado.");
		return null;
	}

	/**
	 * Cambia la sucursal de afiliación de un usuario
	 */
	public static void cambiarSucursalUsuario(String rutUsuario, String nuevaSucursal) {
		Usuario usuario = buscarUsuarioPorRut(rutUsuario);
		if (usuario == null) {
			return;
		}

		Sucursal sucursalNueva = buscarSucursalPor(nuevaSucursal, "nombre");
		if (sucursalNueva == null) {
			return;
		}

		// Verificar que no tenga préstamos activos
		int prestamosActivos = contarPrestamosActivosUsuario(rutUsuario);
		if (prestamosActivos > 0) {
			System.out.println("Error: El usuario tiene " + prestamosActivos
					+ " préstamos activos. Debe devolverlos antes de cambiar de sucursal.");
			return;
		}

		// Remover de sucursal actual
		Sucursal sucursalActual = usuario.getSucursalAfiliada();
		if (sucursalActual != null) {
			sucursalActual.getUsuariosAfiliados().remove(usuario);
		}

		// Agregar a nueva sucursal
		usuario.setSucursalAfiliada(sucursalNueva);
		sucursalNueva.afiliarUsuario(usuario);

		System.out.println(
				"Usuario " + usuario.getNombre() + " cambiado exitosamente a la sucursal " + sucursalNueva.getNombre());
	}

	/**
	 * Elimina un usuario del sistema
	 */
	public static void eliminarUsuario(String rutUsuario) {
		Usuario usuario = buscarUsuarioPorRut(rutUsuario);
		if (usuario == null) {
			return;
		}

		// Verificar que no tenga préstamos activos
		int prestamosActivos = contarPrestamosActivosUsuario(rutUsuario);
		if (prestamosActivos > 0) {
			System.out.println("Error: El usuario tiene " + prestamosActivos
					+ " préstamos activos. Debe devolverlos antes de ser eliminado.");
			return;
		}

		// Confirmar eliminación
		String confirmacion = solicitarString("¿Está seguro de eliminar al usuario " + usuario.getNombre()
				+ "? Esta acción no se puede deshacer. (S/N)");

		if (!confirmacion.equalsIgnoreCase("S")) {
			System.out.println("Eliminación cancelada.");
			return;
		}

		// Remover de la sucursal
		Sucursal sucursal = usuario.getSucursalAfiliada();
		if (sucursal != null) {
			sucursal.getUsuariosAfiliados().remove(usuario);
		}

		System.out.println("Usuario " + usuario.getNombre() + " eliminado exitosamente del sistema.");
	}

	/**
	 * Muestra todos los usuarios del sistema
	 */
	public static void mostrarTodosLosUsuarios() {
		System.out.println("\n=== TODOS LOS USUARIOS ===");
		System.out.printf("%-12s %-20s %-25s %-20s%n", "RUT", "Nombre", "Correo", "Sucursal");
		System.out.println("-".repeat(80));

		boolean hayUsuarios = false;
		for (Sucursal sucursal : sucursales) {
			if (sucursal.getUsuariosAfiliados() != null && !sucursal.getUsuariosAfiliados().isEmpty()) {
				for (Usuario usuario : sucursal.getUsuariosAfiliados()) {
					System.out.printf("%-12s %-20s %-25s %-20s%n", usuario.getRut(), usuario.getNombre(),
							usuario.getCorreo(), sucursal.getNombre());
					hayUsuarios = true;
				}
			}
		}

		if (!hayUsuarios) {
			System.out.println("No hay usuarios registrados en el sistema.");
		}
	}

	public static void editarUsuario() {
		String rutUsuarioAEditar = solicitarString("Ingrese el RUT del usuario a editar:");
		Usuario usuario = buscarUsuarioPorRut(rutUsuarioAEditar);

		if (usuario != null) {
			modificarDatosUsuario(usuario); // Usar el método corregido
		}
	}

	// =============== SISTEMA DE REPORTES ===============

	/**
	 * Genera reporte de libros más prestados por sucursal
	 */
	public static void librosMasPrestadosPorSucursal() {
		System.out.println("\n=== LIBROS MÁS PRESTADOS POR SUCURSAL ===");

		for (Sucursal sucursal : sucursales) {
			System.out.println("\n--- " + sucursal.getNombre() + " ---");

			// Contar préstamos por libro en esta sucursal
			HashMap<String, Integer> contadorLibros = new HashMap<>();

			for (Prestamo prestamo : prestamos) {
				if (prestamo.getSucursal().getCodigo().equals(sucursal.getCodigo())) {
					String tituloLibro = prestamo.getLibroPrestado().getTitulo();
					contadorLibros.put(tituloLibro, contadorLibros.getOrDefault(tituloLibro, 0) + 1);
				}
			}

			if (contadorLibros.isEmpty()) {
				System.out.println("  No hay préstamos registrados en esta sucursal.");
				continue;
			}

			// Ordenar y mostrar top 5
			contadorLibros.entrySet().stream().sorted(Map.Entry.<String, Integer>comparingByValue().reversed()).limit(5)
					.forEach(entry -> {
						System.out.println("  " + entry.getKey() + " - " + entry.getValue() + " préstamos");
					});
		}
	}

	/**
	 * Genera reporte de usuarios con más préstamos activos
	 */
	public static void usuariosConMasPrestamoActivos() {
		System.out.println("\n=== USUARIOS CON MÁS PRÉSTAMOS ACTIVOS ===");

		HashMap<String, Integer> contadorUsuarios = new HashMap<>();
		HashMap<String, String> nombresUsuarios = new HashMap<>();

		// Contar préstamos activos por usuario
		for (Prestamo prestamo : prestamos) {
			if (prestamo.getFechaDevolucion() == null) { // Solo préstamos activos
				String rutUsuario = prestamo.getUsuario().getRut();
				contadorUsuarios.put(rutUsuario, contadorUsuarios.getOrDefault(rutUsuario, 0) + 1);
				nombresUsuarios.put(rutUsuario, prestamo.getUsuario().getNombre());
			}
		}

		if (contadorUsuarios.isEmpty()) {
			System.out.println("No hay préstamos activos en el sistema.");
			return;
		}
		
		int totalPrestamosActivos = contadorUsuarios.values().stream()
		        .mapToInt(Integer::intValue).sum();
		    
		    double promedioPrestamos = (double) totalPrestamosActivos / contadorUsuarios.size();
		    int promedioRedondeado = (int) Math.round(promedioPrestamos);
		    
		    // Encontrar máximo usando Math
		    int maxPrestamos = contadorUsuarios.values().stream()
		        .mapToInt(Integer::intValue)
		        .reduce(0, Math::max);

		    System.out.println("📈 Estadísticas de Préstamos:");
		    System.out.println("  • Promedio préstamos por usuario: " + promedioRedondeado);
		    System.out.println("  • Máximo préstamos por usuario: " + maxPrestamos);

		// Mostrar usuarios ordenados por cantidad de préstamos activos
		System.out.printf("%-12s %-20s %-15s%n", "RUT", "Nombre", "Préstamos Activos");
		System.out.println("-".repeat(50));

		contadorUsuarios.entrySet().stream().sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
				.forEach(entry -> {
					System.out.printf("%-12s %-20s %-15d%n", entry.getKey(), nombresUsuarios.get(entry.getKey()),
							entry.getValue());
				});
	}

	/**
	 * Genera reporte de préstamos vencidos
	 */
	public static void prestamosVencidos() {
		System.out.println("\n=== PRÉSTAMOS VENCIDOS ===");

		LocalDate hoy = LocalDate.now();
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		System.out.printf("%-12s %-20s %-30s %-15s %-10s%n", "RUT Usuario", "Nombre", "Libro", "Vencimiento",
				"Días Atraso");
		System.out.println("-".repeat(90));

		boolean hayVencidos = false;

		for (Prestamo prestamo : prestamos) {
			if (prestamo.getFechaDevolucion() == null && // Préstamo activo
					hoy.isAfter(prestamo.getFechaVencimiento())) { // Vencido

				long diasAtraso = java.time.temporal.ChronoUnit.DAYS.between(prestamo.getFechaVencimiento(), hoy);

				System.out.printf("%-12s %-20s %-30s %-15s %-10d%n", prestamo.getUsuario().getRut(),
						prestamo.getUsuario().getNombre(), prestamo.getLibroPrestado().getTitulo(),
						prestamo.getFechaVencimiento().format(formato), diasAtraso);

				hayVencidos = true;
			}
		}

		if (!hayVencidos) {
			System.out.println("No hay préstamos vencidos actualmente.");
		}
	}

	/**
	 * Genera estadísticas generales del sistema
	 */
	public static void estadisticasGeneralesDelSistema() {
		System.out.println("\n=== ESTADÍSTICAS GENERALES DEL SISTEMA ===");

		// Contar totales
		int totalSucursales = sucursales.size();
		int totalLibros = 0;
		int librosDisponibles = 0;
		int totalUsuarios = 0;

		for (Sucursal sucursal : sucursales) {
			if (sucursal.getColeccion() != null) {
				totalLibros += sucursal.getColeccion().size();
				for (Libro libro : sucursal.getColeccion()) {
					if (libro.isDisponible()) {
						librosDisponibles++;
					}
				}
			}
			if (sucursal.getUsuariosAfiliados() != null) {
				totalUsuarios += sucursal.getUsuariosAfiliados().size();
			}
		}

		// Promedio redondeado con Math.round()
		double promedioLibrosPorSucursal = totalSucursales > 0 ? (double) totalLibros / totalSucursales : 0;
		long promedioRedondeado = Math.round(promedioLibrosPorSucursal);

		// Tasa de ocupación con Math.ceil() para redondear hacia arriba
		double tasaOcupacion = totalLibros > 0 ? ((double) (totalLibros - librosDisponibles) / totalLibros) * 100 : 0;
		int tasaRedondeada = (int) Math.ceil(tasaOcupacion);

		int totalPrestamos = prestamos.size();
		int prestamosActivos = (int) prestamos.stream().mapToLong(p -> p.getFechaDevolucion() == null ? 1 : 0).sum();

		// Mostrar estadísticas
		System.out.println("📊 Recursos del Sistema:");
		System.out.println("  • Sucursales: " + totalSucursales);
		System.out.println("  • Total de libros: " + totalLibros);
		System.out.println("  • Libros disponibles: " + librosDisponibles);
		System.out.println("  • Libros prestados: " + (totalLibros - librosDisponibles));
		System.out.println("  • Usuarios registrados: " + totalUsuarios);

		System.out.println("\n📈 Actividad de Préstamos:");
		System.out.println("  • Total préstamos históricos: " + totalPrestamos);
		System.out.println("  • Préstamos activos: " + prestamosActivos);
		System.out.println("  • Préstamos devueltos: " + (totalPrestamos - prestamosActivos));

		// Mostrar estadísticas con Math
	    System.out.println("\n📊 Estadísticas Calculadas:");
	    System.out.println("  • Promedio libros por sucursal: " + promedioRedondeado);
	    System.out.println("  • Tasa de ocupación: " + tasaRedondeada + "%");
	    
	 // Máximo y mínimo usando Math.max() y Math.min()
	    int maxLibros = 0, minLibros = Integer.MAX_VALUE;
	    for (Sucursal sucursal : sucursales) {
	        int cantidad = sucursal.getColeccion() != null ? 
	            sucursal.getColeccion().size() : 0;
	        maxLibros = Math.max(maxLibros, cantidad);
	        minLibros = Math.min(minLibros, cantidad);
	    }
	    System.out.println("  • Sucursal con más libros: " + maxLibros + " libros");
	    System.out.println("  • Sucursal con menos libros: " + minLibros + " libros");
	    
	}

	// =============== MÉTODOS AUXILIARES ACTUALIZADOS ===============

	/**
	 * Modifica los datos de un usuario de forma interactiva
	 * 
	 * @param usuario Usuario a modificar
	 */
	public static void modificarDatosUsuario(Usuario usuario) {
		boolean continuar = true;
		System.out.println("Editando usuario: " + usuario.getNombre());

		do {
			int opcion = menu.mostrarEditarUsuario();
			switch (opcion) {
			case 0: // Salir
				continuar = false;
				System.out.println("Cambios guardados exitosamente.");
				break;
			case 1: // Editar nombre
				String nuevoNombre = solicitarString("Ingrese el nuevo nombre del usuario:");
				if (!nuevoNombre.trim().isEmpty()) {
					usuario.setNombre(nuevoNombre.trim());
					System.out.println("Nombre actualizado a: " + nuevoNombre);
				} else {
					System.out.println("Error: El nombre no puede estar vacío.");
				}
				break;
			case 2: // Editar RUT
				String nuevoRut = solicitarRUTValido("Ingrese el nuevo RUT del usuario");
				// Verificar que el nuevo RUT no esté en uso
				if (buscarUsuarioPorRut(nuevoRut) != null && !usuario.getRut().equals(nuevoRut)) {
					System.out.println("Error: Este RUT ya está registrado por otro usuario.");
				} else {
					usuario.setRut(nuevoRut);
					System.out.println("RUT actualizado a: " + nuevoRut);
				}
				break;
			case 3: // Editar correo
				String nuevoCorreo = solicitarCorreoValido("Ingrese el nuevo correo del usuario:");
				usuario.setCorreo(nuevoCorreo);
				System.out.println("Correo actualizado a: " + nuevoCorreo);
				break;
			default:
				System.out.println("Opción no válida.");
				break;
			}
		} while (continuar);
	}

	/**
	 * Solicita un correo electrónico con validación básica
	 * 
	 * @param mensaje Mensaje a mostrar
	 * @return Correo válido
	 */
	public static String solicitarCorreoValido(String mensaje) {
		String correo;
		do {
			System.out.println(mensaje);
			correo = sc.nextLine().trim();
			if (!correo.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
				System.out.println("Error: Formato de correo inválido. Intente nuevamente.");
			}
		} while (!correo.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"));

		return correo;
	}

	/**
	 * Solicita un String por consola de acuerdo al mensaje ingresado.
	 * 
	 * @param solicitud
	 * @return Retorna el dato ingresado como tipo String.
	 */
	public static String solicitarString(String solicitud) {
		System.out.println(solicitud);
		String dato = sc.nextLine();
		return dato;
	}

	/**
	 * Solicita un número por consola de acuerdo al mensaje ingresado.
	 * 
	 * @param solicitud
	 * @return Retorna el dato ingresado como tipo int.
	 */
	public static int solicitarInt(String solicitud) {
		System.out.println(solicitud);
		while (!sc.hasNextInt()) {
			System.out.println("Entrada inválida. Por favor, ingrese un número.");
			sc.next(); // Consume la entrada inválida
		}
		int dato = sc.nextInt();
		sc.nextLine();
		return dato;
	}

	/**
	 * Registra un usuario en una sucursal.
	 * 
	 * @param usuario
	 * @param nombreSucursal
	 */
	public static void afiliarUsuarios(Usuario usuario, String nombreSucursal) {
		Sucursal sucursalEncontrada = buscarSucursalPor(nombreSucursal, "nombre");
		if (sucursalEncontrada != null) {
			usuario.setSucursalAfiliada(sucursalEncontrada);
			sucursalEncontrada.afiliarUsuario(usuario);
			System.out.println("El usuario '" + usuario.getNombre() + "' ha sido afiliado a la sucursal '"
					+ sucursalEncontrada.getNombre() + "'.");
		} else {
			System.out.println("La afiliación no pudo ser completada. Sucursal no encontrada.");
		}
	}

	public static Sucursal buscarSucursalPor(String atributoSucursal, String nombreAtributo) {
		if (atributoSucursal == null || atributoSucursal.trim().isEmpty()) {
			System.out.println("Error: El " + nombreAtributo + " de la sucursal no puede ser nulo o vacío.");
			return null;
		}
		for (Sucursal sucursal : sucursales) {
			switch (nombreAtributo.toLowerCase()) {
			case "nombre":
				if (sucursal.getNombre().equalsIgnoreCase(atributoSucursal)) {
					return sucursal;
				}
				break;
			case "dirección":
				if (sucursal.getDireccion().equalsIgnoreCase(atributoSucursal)) {
					return sucursal;
				}
				break;
			case "código":
				if (sucursal.getCodigo().equalsIgnoreCase(atributoSucursal)) {
					return sucursal;
				}
				break;
			default:
				System.out.println("Error: Criterio de búsqueda de sucursal no válido.");
				return null;
			}
		}
		System.out.println(
				"Error: La sucursal con el " + nombreAtributo + " '" + atributoSucursal + "' no fue encontrada.");
		return null;
	}

	/**
	 * Muestra el listado de sucursales. Si no hay, informa.
	 */
	public static void mostrarTodasSucursales() {
		if (sucursales.size() == 0 || sucursales == null) {
			System.out.println("No hay sucursales creadas.");
		} else {
			System.out.printf("%s\t| %s\t | %s%n", "Código", "Nombre sucursal", "Direccion");
			for (Sucursal sucursal : sucursales) {
				System.out.printf("%s\t| %s\t | %s%n", sucursal.getCodigo(), sucursal.getNombre(),
						sucursal.getDireccion());
			}
		}
	}

	public static void transferirLibroSucursal(String tituloLibro, String nombreSucursalOrigen,
			String nombreSucursalDestino) {
		Sucursal sucursalOrigen = buscarSucursalPor(nombreSucursalOrigen, "nombre");
		Sucursal sucursalDestino = buscarSucursalPor(nombreSucursalDestino, "nombre");

		if (sucursalOrigen != null && sucursalDestino != null) {
			// Busca el libro solo en la sucursal de origen
			Libro libroBuscado = sucursalOrigen.buscarLibroPorTitulo((tituloLibro));
			if (libroBuscado != null) {
				if (!libroBuscado.isDisponible()) {
					System.out.println("Error: El libro está prestado y no se puede transferir.");
					return;
				}
				if (sucursalOrigen.getColeccion().remove(libroBuscado)) {
					if (sucursalDestino.getColeccion().add(libroBuscado)) {
						libroBuscado.setSucursal(sucursalDestino);
						System.out.printf("Libro '%s' transferido exitosamente de sucursal '%s' a sucursal '%s'.%n",
								libroBuscado.getTitulo(), sucursalOrigen.getNombre(), sucursalDestino.getNombre());
					} else {
						// Manejar el caso en que el libro no se pudo añadir a la sucursal de destino
						System.out.println("Error: No se pudo agregar el libro a la sucursal de destino.");
						sucursalOrigen.getColeccion().add(libroBuscado); // Devuelve el libro a la sucursal de origen
					}
				} else {
					System.out.println("Error: El libro no se encuentra en la sucursal de origen.");
				}
			} else {
				System.out.println("Error: El libro no se encuentra en la sucursal de origen.");
			}
		} else {
			System.out.println("Error: Una o más sucursales no fueron encontradas.");
		}
	}

	private static Libro buscarLibroPorTitulo(String tituloLibro) {
		// Si la entrada es nula o vacía, sal de la función.
		if (tituloLibro == null || tituloLibro.trim().isEmpty()) {
			System.out.println("Error: El título del libro no puede ser nulo o vacío.");
			return null;
		}
		for (Sucursal sucursal : sucursales) {
			// Usa '&&' para verificar que la colección no es nula Y no está vacía
			if (sucursal.getColeccion() != null && !sucursal.getColeccion().isEmpty()) {
				for (Libro libro : sucursal.getColeccion()) {
					if (libro.getTitulo().equalsIgnoreCase(tituloLibro)) {
						return libro;
					}
				}
			}
		}
		System.out.println("El libro con el título '" + tituloLibro + "' no se encuentra en ninguna sucursal.");
		return null;
	}

	/**
	 * Método para mostrar todos los libros según el atributo seleccionado
	 * 
	 * @param atributoLibro
	 * @param nombreAtributo
	 */
	private static void mostrarLibrosPor(String atributoLibro, String nombreAtributo) {
		if (atributoLibro == null || atributoLibro.trim().isEmpty()) {
			System.out.println("Error: El nombre del " + nombreAtributo + " no puede ser nulo o vacío.");
			return;
		}

		boolean libroEncontrado = false; // Bandera para verificar si se encontró al menos un libro
		String atributoBuscadoNormalizado = atributoLibro.toLowerCase();
		
		for (Sucursal sucursal : sucursales) {

			if (sucursal.getColeccion() != null && !sucursal.getColeccion().isEmpty()) {
				for (Libro libro : sucursal.getColeccion()) {

					switch (nombreAtributo.toLowerCase()) {
					case "título":
						if (libro.getTitulo().toLowerCase().contains(atributoLibro)) {
							System.out.printf(libro.toString());
							libroEncontrado = true;
						}
						break;
					case "autor":
						if (libro.getAutor().toLowerCase().contains(atributoLibro)) {
							System.out.printf(libro.toString());
							libroEncontrado = true;
						}
						break;
					case "isbn":
						if (libro.getIsbn().equalsIgnoreCase(atributoLibro)) {
							System.out.printf(libro.toString());
							libroEncontrado = true;
						}
						break;
					case "anio":
						try {
							if (libro.getAnio() == Integer.parseInt(atributoLibro)) {
								System.out.printf(libro.toString());
								libroEncontrado = true;
							}
						} catch (NumberFormatException e) {
							System.out.println("Error: El año debe ser un número entero.");
							return;
						}
						break;
					case "género":
						if (libro.getGenero().toLowerCase().contains(atributoLibro)) {
							System.out.printf(libro.toString());
							libroEncontrado = true;
						}
						break;
					case "sucursal":
						if (libro.getSucursal() != null
								&& libro.getSucursal().getNombre().equalsIgnoreCase(atributoLibro)) {
							System.out.printf(libro.toString());
							libroEncontrado = true;
						}
						break;
					case "disponible":
						if (libro.isDisponible()) {
							System.out.printf(libro.toString());
							libroEncontrado = true;
						}
						break;
					default:
						System.out.println("Error: Criterio de búsqueda no válido.");
						return;
					}

				}
			}
		}
		// El mensaje de error solo se muestra si la bandera es falsa
		if (!libroEncontrado) {
			System.out.println("El " + nombreAtributo + " ingresado no se encuentra en ninguna sucursal.");
		}
	}

	public static void mostrarTodosLosLibros() {
		System.out.printf("%s\t%s\t%s%n", "Título", "Autor", "Sucursal");
		for (Sucursal sucursal : sucursales) {
			if (sucursal.getColeccion() != null && !sucursal.getColeccion().isEmpty()) {
				for (Libro libro : sucursal.getColeccion()) {

					System.out.printf("%s\t%s\t%s%n", libro.getTitulo(), libro.getAutor(), libro.getSucursal().getNombre());
				}
			}
		}
	}

	/**
	 * Valida el formato y dígito verificador de un RUT chileno
	 * 
	 * @param rut RUT en formato "12345678-9" o "12345678-k"
	 * @return true si el RUT es válido, false en caso contrario
	 */
	public static boolean validarRUT(String rut) {
		if (rut == null || rut.trim().isEmpty()) {
			return false;
		}

		// Limpiar el RUT (eliminar puntos y espacios)
		rut = rut.replaceAll("[^0-9kK-]", "").toUpperCase();

		// Verificar formato básico
		if (!rut.matches("\\d{7,8}-[0-9K]")) {
			return false;
		}

		String[] partes = rut.split("-");
		String numero = partes[0];
		String dv = partes[1];

		// Calcular dígito verificador
		int suma = 0;
		int multiplicador = 2;

		// Recorrer de derecha a izquierda
		for (int i = numero.length() - 1; i >= 0; i--) {
			suma += Character.getNumericValue(numero.charAt(i)) * multiplicador;
			multiplicador = multiplicador == 7 ? 2 : multiplicador + 1;
		}

		int resto = suma % 11;
		String dvCalculado = resto == 1 ? "K" : resto == 0 ? "0" : String.valueOf(11 - resto);

		return dv.equals(dvCalculado);
	}

	/**
	 * Solicita un RUT válido por consola
	 * 
	 * @param mensaje Mensaje a mostrar al usuario
	 * @return RUT válido ingresado por el usuario
	 */
	public static String solicitarRUTValido(String mensaje) {
		String rut;
		do {
			System.out.println(mensaje + " (formato: 12345678-9)");
			rut = sc.nextLine().trim();
			if (!validarRUT(rut)) {
				System.out.println("Error: RUT inválido. Intente nuevamente.");
			}
		} while (!validarRUT(rut));

		return rut.replaceAll("[^0-9kK-]", "").toUpperCase(); // Formato limpio
	}

	/**
	 * Carga datos de prueba.
	 */
	public static void llenarDatosPrueba() {
		// 1. Crear instancias de Sucursal
		Sucursal sucursal1 = new Sucursal("Sucursal 1", "Av. Independencia 3560", "0001", null);
		Sucursal sucursal2 = new Sucursal("Sucursal 2", "Gran Avenida 3560", "0002", null);
		Sucursal sucursal3 = new Sucursal("Sucursal 3", "Av. Santa Rosa 3560", "0003", null);
		Sucursal sucursal4 = new Sucursal("Sucursal 4", "Av. Apoquindo 3560", "0004", null);
		Sucursal sucursal5 = new Sucursal("Sucursal 5", "Av. Pajaritos 3560", "0005", null);

		// 2. Agregar libros de prueba a cada sucursal
		// Se crean nuevas instancias de Libro para cada sucursal para evitar el
		// problema de referencias compartidas.

		// Libros para Sucursal 1
		sucursal1.agregarLibro(new Libro("Crónica de una muerte anunciada", "Gabriel García Márquez", "978-0307387349",
				1981, "Realismo Mágico"));
		sucursal1.agregarLibro(
				new Libro("El psicoanalista", "John Katzenbach", "978-8401322055", 2002, "Thriller Psicológico"));
		sucursal1.agregarLibro(new Libro("Fahrenheit 451", "Ray Bradbury", "978-0345342966", 1953, "Ciencia Ficción"));
		sucursal1.agregarLibro(
				new Libro("Sapiens: De animales a dioses", "Yuval Noah Harari", "978-8499926229", 2011, "No Ficción"));
		sucursal1.agregarLibro(
				new Libro("El nombre del viento", "Patrick Rothfuss", "978-8401352345", 2007, "Fantasía"));

		// Libros para Sucursal 2
		sucursal2.agregarLibro(
				new Libro("El retrato de Dorian Gray", "Oscar Wilde", "978-0486273761", 1890, "Novela Gótica"));
		sucursal2.agregarLibro(
				new Libro("La sombra del viento", "Carlos Ruiz Zafón", "978-8408043548", 2001, "Misterio"));
		sucursal2.agregarLibro(new Libro("Harry Potter y la piedra filosofal", "J. K. Rowling", "978-8478884457", 1997,
				"Literatura Juvenil"));
		sucursal2.agregarLibro(new Libro("El poder del ahora", "Eckhart Tolle", "978-8425332766", 1997, "Autoayuda"));
		sucursal2.agregarLibro(new Libro("Mujercitas", "Louisa May Alcott", "978-0486411057", 1868, "Clásico"));

		// Libros para Sucursal 3
		sucursal3.agregarLibro(
				new Libro("Cien años de soledad", "Gabriel García Márquez", "978-0307474476", 1967, "Realismo Mágico"));
		sucursal3.agregarLibro(new Libro("1984", "George Orwell", "978-0451524935", 1949, "Distopía"));
		sucursal3.agregarLibro(
				new Libro("El señor de los anillos", "J. R. R. Tolkien", "978-0618053267", 1954, "Fantasía Épica"));
		sucursal3.agregarLibro(new Libro("Crimen y castigo", "Fiódor Dostoievski", "978-0486415871", 1866, "Clásico"));
		sucursal3.agregarLibro(new Libro("La chica del tren", "Paula Hawkins", "978-0735211425", 2015, "Thriller"));

		// Libros para Sucursal 4
		sucursal4.agregarLibro(new Libro("El aleph", "Jorge Luis Borges", "978-8420471853", 1949, "Cuento"));
		sucursal4.agregarLibro(
				new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", "978-8420406831", 1605, "Novela"));
		sucursal4.agregarLibro(new Libro("Los juegos del hambre", "Suzanne Collins", "978-8427202122", 2008,
				"Ciencia Ficción Juvenil"));
		sucursal4.agregarLibro(new Libro("Drácula", "Bram Stoker", "978-0486411057", 1897, "Novela Gótica"));
		sucursal4.agregarLibro(new Libro("El guardián entre el centeno", "J. D. Salinger", "978-0316769488", 1951,
				"Literatura Contemporánea"));

		// Libros para Sucursal 5
		sucursal5.agregarLibro(new Libro("El código Da Vinci", "Dan Brown", "978-8427200784", 2003, "Misterio"));
		sucursal5.agregarLibro(new Libro("Los ritos del agua", "Eva García Sáenz", "978-8466662704", 2019, "Thriller"));
		sucursal5.agregarLibro(new Libro("Un mundo feliz", "Aldous Huxley", "978-8499088681", 1932, "Distopía"));
		sucursal5.agregarLibro(new Libro("Rayuela", "Julio Cortázar", "978-8437604944", 1963, "Novela Experimental"));
		sucursal5.agregarLibro(new Libro("Frankenstein", "Mary Shelley", "978-8491050077", 1818, "Novela Gótica"));

		// 3. Agregar todas las sucursales a la lista principal
		sucursales.add(sucursal1);
		sucursales.add(sucursal2);
		sucursales.add(sucursal3);
		sucursales.add(sucursal4);
		sucursales.add(sucursal5);
	}
	
}
