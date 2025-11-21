/**
 * @author Yerko Osorio
 * @version 1.5
 */
package gestion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Clase utilitaria encargada de inicializar y cargar un conjunto de datos de
 * prueba (mock data) en las colecciones principales del sistema de biblioteca.
 *
 * <p>Esto incluye la creación de sucursales, libros, usuarios y un historial
 * de préstamos (activos y devueltos) para facilitar la demostración y las pruebas.</p>
 *
 */
public class DatosDePrueba {

	/**
     * Referencia a la lista central de sucursales del sistema.
     */
	private ArrayList<Sucursal> sucursales = new ArrayList<Sucursal>();
    /**
     * Referencia a la lista central de préstamos del sistema.
     */
	private ArrayList<Prestamo> prestamos = new ArrayList<Prestamo>();
    /**
     * Referencia al mapa de usuarios del sistema, indexados por RUT.
     */
	private HashMap<String, Usuario> usuariosPorRUT = new HashMap<>();
    /**
     * Referencia al mapa de libros del sistema, indexados por ISBN.
     */
	private HashMap<String, Libro> librosPorISBN = new HashMap<>();
    /**
     * Referencia al mapa de sucursales del sistema, indexados por código.
     */
	private HashMap<String, Sucursal> sucursalesPorCodigo = new HashMap<>();
    
	/**
     * Constructor de la clase DatosDePrueba.
     * Recibe las colecciones de datos principales para poblar el sistema.
     *
     * @param sucursales La lista principal de sucursales.
     * @param prestamos La lista principal de préstamos.
     * @param usuariosPorRUT El mapa principal de usuarios.
     * @param librosPorISBN El mapa principal de libros.
     * @param sucursalesPorCodigo El mapa principal de sucursales por código.
     */
	public DatosDePrueba(
    		ArrayList<Sucursal> sucursales, 
    		ArrayList<Prestamo> prestamos, 
    		HashMap<String, Usuario> usuariosPorRUT, 
    		HashMap<String, Libro> librosPorISBN, 
    		HashMap<String, Sucursal> sucursalesPorCodigo) {
        this.sucursales = sucursales;
        this.prestamos = prestamos;
        this.usuariosPorRUT = usuariosPorRUT;
        this.librosPorISBN = librosPorISBN;
        this.sucursalesPorCodigo = sucursalesPorCodigo;
    }


	/**
     * Método principal para poblar las colecciones del sistema con datos de prueba.
     * Este método sigue una secuencia lógica:
     * <ol>
     * <li>Creación de sucursales y adición a sus colecciones.</li>
     * <li>Creación de libros y asignación a las sucursales y al mapa por ISBN.</li>
     * <li>Creación de usuarios y afiliación a sucursales.</li>
     * <li>Creación de préstamos, actualizando el estado de los libros (disponible/prestado)
     * y el contador de préstamos activos de los usuarios.</li>
     * </ol>
     */
	public void llenarDatosPrueba() {
        // 1. Crear instancias de Sucursal
        Sucursal sucursal1 = new Sucursal("Biblioteca Central", "Av. Independencia 3560", "0001", null);
        Sucursal sucursal2 = new Sucursal("Biblioteca Sur", "Gran Avenida 3560", "0002", null);
        Sucursal sucursal3 = new Sucursal("Biblioteca Norte", "Av. Santa Rosa 3560", "0003", null);
        Sucursal sucursal4 = new Sucursal("Biblioteca Oriente", "Av. Apoquindo 3560", "0004", null);
        Sucursal sucursal5 = new Sucursal("Biblioteca Poniente", "Av. Pajaritos 3560", "0005", null);

		// 2. Agregar libros de prueba a cada sucursal

		// Libros para Sucursal 1 (Biblioteca Central)
		sucursal1.agregarLibro(new Libro("Crónica de una muerte anunciada", "Gabriel García Márquez", "978-0307387349",
				1981, "Realismo Mágico"));
		sucursal1.agregarLibro(
				new Libro("El psicoanalista", "John Katzenbach", "978-8401322055", 2002, "Thriller Psicológico"));
		sucursal1.agregarLibro(new Libro("Fahrenheit 451", "Ray Bradbury", "978-0345342966", 1953, "Ciencia Ficción"));
		sucursal1.agregarLibro(
				new Libro("Sapiens: De animales a dioses", "Yuval Noah Harari", "978-8499926229", 2011, "No Ficción"));
		sucursal1.agregarLibro(
				new Libro("El nombre del viento", "Patrick Rothfuss", "978-8401352345", 2007, "Fantasía"));
		sucursal1.agregarLibro(
				new Libro("El Principito", "Antoine de Saint-Exupéry", "978-8478887890", 1943, "Infantil"));

		// Libros para Sucursal 2 (Biblioteca Sur)
		sucursal2.agregarLibro(
				new Libro("El retrato de Dorian Gray", "Oscar Wilde", "978-0486273761", 1890, "Novela Gótica"));
		sucursal2.agregarLibro(
				new Libro("La sombra del viento", "Carlos Ruiz Zafón", "978-8408043548", 2001, "Misterio"));
		sucursal2.agregarLibro(new Libro("Harry Potter y la piedra filosofal", "J. K. Rowling", "978-8478884457", 1997,
				"Literatura Juvenil"));
		sucursal2.agregarLibro(new Libro("El poder del ahora", "Eckhart Tolle", "978-8425332766", 1997, "Autoayuda"));
		sucursal2.agregarLibro(new Libro("Mujercitas", "Louisa May Alcott", "978-0486411057", 1868, "Clásico"));
		sucursal2.agregarLibro(new Libro("El Alquimista", "Paulo Coelho", "978-0061122415", 1988, "Ficción"));

		// Libros para Sucursal 3 (Biblioteca Norte)
		sucursal3.agregarLibro(
				new Libro("Cien años de soledad", "Gabriel García Márquez", "978-0307474476", 1967, "Realismo Mágico"));
		sucursal3.agregarLibro(new Libro("1984", "George Orwell", "978-0451524935", 1949, "Distopía"));
		sucursal3.agregarLibro(
				new Libro("El señor de los anillos", "J. R. R. Tolkien", "978-0618053267", 1954, "Fantasía Épica"));
		sucursal3.agregarLibro(new Libro("Crimen y castigo", "Fiódor Dostoievski", "978-0486415871", 1866, "Clásico"));
		sucursal3.agregarLibro(new Libro("La chica del tren", "Paula Hawkins", "978-0735211425", 2015, "Thriller"));
		sucursal3.agregarLibro(
				new Libro("El nombre del viento", "Patrick Rothfuss", "978-8401352346", 2007, "Fantasía")); // Mismo libro, diferente ISBN

		// Libros para Sucursal 4 (Biblioteca Oriente)
		sucursal4.agregarLibro(new Libro("El aleph", "Jorge Luis Borges", "978-8420471853", 1949, "Cuento"));
		sucursal4.agregarLibro(
				new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", "978-8420406831", 1605, "Novela"));
		sucursal4.agregarLibro(new Libro("Los juegos del hambre", "Suzanne Collins", "978-8427202122", 2008,
				"Ciencia Ficción Juvenil"));
		sucursal4.agregarLibro(new Libro("Drácula", "Bram Stoker", "978-0486411058", 1897, "Novela Gótica"));
		sucursal4.agregarLibro(new Libro("El guardián entre el centeno", "J. D. Salinger", "978-0316769488", 1951,
				"Literatura Contemporánea"));

		// Libros para Sucursal 5 (Biblioteca Poniente)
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

		// 4. Poblar los mapas de sucursales
		sucursalesPorCodigo.put(sucursal1.getCodigo(), sucursal1);
		sucursalesPorCodigo.put(sucursal2.getCodigo(), sucursal2);
		sucursalesPorCodigo.put(sucursal3.getCodigo(), sucursal3);
		sucursalesPorCodigo.put(sucursal4.getCodigo(), sucursal4);
		sucursalesPorCodigo.put(sucursal5.getCodigo(), sucursal5);

		// 5. Crear usuarios de prueba y afiliarlos a diferentes sucursales

		// Usuarios para Biblioteca Central
		Usuario usuario1 = new Usuario("María González", "12345678-5", "maria.gonzalez@email.com");
		Usuario usuario2 = new Usuario("Carlos Rodríguez", "16715932-K", "carlos.rodriguez@email.com");
		Usuario usuario3 = new Usuario("Ana Martínez", "9977983-7", "ana.martinez@email.com");

		// Usuarios para Biblioteca Sur
		Usuario usuario4 = new Usuario("Pedro López", "11111111-1", "pedro.lopez@email.com");
		Usuario usuario5 = new Usuario("Laura Sánchez", "22222222-2", "laura.sanchez@email.com");

		// Usuarios para Biblioteca Norte
		Usuario usuario6 = new Usuario("Diego Fernández", "33333333-3", "diego.fernandez@email.com");
		Usuario usuario7 = new Usuario("Carmen Torres", "19876543-0", "carmen.torres@email.com");

		// Usuarios para Biblioteca Oriente
		Usuario usuario8 = new Usuario("Roberto Silva", "44444444-4", "roberto.silva@email.com");
		Usuario usuario9 = new Usuario("Patricia Morales", "55555555-5", "patricia.morales@email.com");

		// Usuarios para Biblioteca Poniente
		Usuario usuario10 = new Usuario("Andrés Castillo", "66666666-6", "andres.castillo@email.com");
		Usuario usuario11 = new Usuario("Sofía Herrera", "77777777-7", "sofia.herrera@email.com");

		// Afiliar usuarios a sucursales
		sucursal1.afiliarUsuario(usuario1);
		usuario1.setSucursalAfiliada(sucursal1);
		sucursal1.afiliarUsuario(usuario2);
		usuario2.setSucursalAfiliada(sucursal1);
		sucursal1.afiliarUsuario(usuario3);
		usuario3.setSucursalAfiliada(sucursal1);

		sucursal2.afiliarUsuario(usuario4);
		usuario4.setSucursalAfiliada(sucursal2);
		sucursal2.afiliarUsuario(usuario5);
		usuario5.setSucursalAfiliada(sucursal2);

		sucursal3.afiliarUsuario(usuario6);
		usuario6.setSucursalAfiliada(sucursal3);
		sucursal3.afiliarUsuario(usuario7);
		usuario7.setSucursalAfiliada(sucursal3);

		sucursal4.afiliarUsuario(usuario8);
		usuario8.setSucursalAfiliada(sucursal4);
		sucursal4.afiliarUsuario(usuario9);
		usuario9.setSucursalAfiliada(sucursal4);

		sucursal5.afiliarUsuario(usuario10);
		usuario10.setSucursalAfiliada(sucursal5);
		sucursal5.afiliarUsuario(usuario11);
		usuario11.setSucursalAfiliada(sucursal5);

		// 6. Poblar el mapa de libros por ISBN
		for (Sucursal suc : sucursales) {
			for (Libro libro : suc.getColeccion()) {
				librosPorISBN.put(libro.getIsbn(), libro);
			}
		}

		// 7. Poblar el mapa de usuarios por RUT
		for (Sucursal suc : sucursales) {
			if (suc.getUsuariosAfiliados() != null) {
				for (Usuario usuario : suc.getUsuariosAfiliados()) {
					usuariosPorRUT.put(usuario.getRut(), usuario);
				}
			}
		}

		// 8. Crear préstamos de prueba (algunos activos, algunos devueltos, algunos vencidos)

		// Préstamos ACTIVOS (sin fecha de devolución)

		//Libro libroPrestado, Usuario usuario, LocalDate fechaPrestamo, LocalDate fechaVencimiento
		Prestamo prestamo1 = new Prestamo(sucursal1.buscarLibroPorTitulo("Crónica de una muerte anunciada"), usuario1, 
				LocalDate.now().minusDays(5), LocalDate.now().plusDays(9));
		sucursal1.buscarLibroPorTitulo("Crónica de una muerte anunciada").setDisponible(false);
		prestamos.add(prestamo1);
		usuario1.setPrestamosActivos(usuario1.getPrestamosActivos()+1);

		Prestamo prestamo2 = new Prestamo(sucursal1.buscarLibroPorTitulo("El psicoanalista"), usuario1,
				LocalDate.now().minusDays(10), LocalDate.now().plusDays(4));
		sucursal1.buscarLibroPorTitulo("El psicoanalista").setDisponible(false);
		prestamos.add(prestamo2);
		usuario1.setPrestamosActivos(usuario1.getPrestamosActivos()+1);

		Prestamo prestamo3 = new Prestamo(sucursal1.buscarLibroPorTitulo("Fahrenheit 451"), usuario1,  
				LocalDate.now().minusDays(3), LocalDate.now().plusDays(11));
		sucursal1.buscarLibroPorTitulo("Fahrenheit 451").setDisponible(false);
		prestamos.add(prestamo3);
		usuario1.setPrestamosActivos(usuario1.getPrestamosActivos()+1);

		// Carlos tiene 2 préstamos activos
		Prestamo prestamo4 = new Prestamo(sucursal1.buscarLibroPorTitulo("Sapiens: De animales a dioses"), usuario2, 
				LocalDate.now().minusDays(7), LocalDate.now().plusDays(7));
		sucursal1.buscarLibroPorTitulo("Sapiens: De animales a dioses").setDisponible(false);
		prestamos.add(prestamo4);
		usuario2.setPrestamosActivos(usuario2.getPrestamosActivos()+1);

		Prestamo prestamo5 = new Prestamo(sucursal1.buscarLibroPorTitulo("El nombre del viento"), usuario2,  
				LocalDate.now().minusDays(1), LocalDate.now().plusDays(13));
		sucursal1.buscarLibroPorTitulo("El nombre del viento").setDisponible(false);
		prestamos.add(prestamo5);
		usuario2.setPrestamosActivos(usuario2.getPrestamosActivos()+1);
		
		// Pedro tiene 1 préstamo activo
		Prestamo prestamo6 = new Prestamo(sucursal2.buscarLibroPorTitulo("Harry Potter y la piedra filosofal"), usuario4, 
				LocalDate.now().minusDays(8), LocalDate.now().plusDays(6));
		sucursal2.buscarLibroPorTitulo("Harry Potter y la piedra filosofal").setDisponible(false);
		prestamos.add(prestamo6);
		usuario4.setPrestamosActivos(usuario4.getPrestamosActivos()+1);

		// PRÉSTAMOS VENCIDOS (activos pero con fecha de vencimiento pasada)

		// Laura tiene 1 préstamo VENCIDO
		Prestamo prestamoVencido1 = new Prestamo(sucursal2.buscarLibroPorTitulo("La sombra del viento"), usuario5,  
				LocalDate.now().minusDays(20), LocalDate.now().minusDays(6));
		sucursal2.buscarLibroPorTitulo("La sombra del viento").setDisponible(false);
		prestamos.add(prestamoVencido1);
		usuario5.setPrestamosActivos(usuario5.getPrestamosActivos()+1);

		// Diego tiene 1 préstamo VENCIDO
		Prestamo prestamoVencido2 = new Prestamo(sucursal3.buscarLibroPorTitulo("1984"), usuario6, 
				LocalDate.now().minusDays(18), LocalDate.now().minusDays(4));
		sucursal3.buscarLibroPorTitulo("1984").setDisponible(false);
		prestamos.add(prestamoVencido2);
		usuario6.setPrestamosActivos(usuario6.getPrestamosActivos()+1);

		// Roberto tiene 1 préstamo VENCIDO
		Prestamo prestamoVencido3 = new Prestamo(sucursal4.buscarLibroPorTitulo("Drácula"), usuario8, 
				LocalDate.now().minusDays(25), LocalDate.now().minusDays(11));
		sucursal4.buscarLibroPorTitulo("Drácula").setDisponible(false);
		prestamos.add(prestamoVencido3);
		usuario8.setPrestamosActivos(usuario8.getPrestamosActivos()+1);

		// PRÉSTAMOS DEVUELTOS (con fecha de devolución)

		// Ana devolvió libros (historial de préstamos)
		Prestamo prestamoDevuelto1 = new Prestamo(sucursal1.buscarLibroPorTitulo("El Principito"), usuario3, 
				LocalDate.now().minusDays(30), LocalDate.now().minusDays(16));
		prestamoDevuelto1.setFechaDevolucion(LocalDate.now().minusDays(18)); // Devolvió a tiempo
		prestamos.add(prestamoDevuelto1);

		Prestamo prestamoDevuelto2 = new Prestamo(sucursal2.buscarLibroPorTitulo("El Alquimista"), usuario3, 
				LocalDate.now().minusDays(45), LocalDate.now().minusDays(31));
		prestamoDevuelto2.setFechaDevolucion(LocalDate.now().minusDays(28)); // Devolvió con retraso
		prestamos.add(prestamoDevuelto2);

		// Carmen devolvió libros
		Prestamo prestamoDevuelto3 = new Prestamo(sucursal3.buscarLibroPorTitulo("Cien años de soledad"), usuario7, 
				LocalDate.now().minusDays(60), LocalDate.now().minusDays(46));
		prestamoDevuelto3.setFechaDevolucion(LocalDate.now().minusDays(50)); // Devolvió a tiempo
		prestamos.add(prestamoDevuelto3);

		// Patricia devolvió libros
		Prestamo prestamoDevuelto4 = new Prestamo(sucursal4.buscarLibroPorTitulo("El aleph"), usuario9, 
				LocalDate.now().minusDays(35), LocalDate.now().minusDays(21));
		prestamoDevuelto4.setFechaDevolucion(LocalDate.now().minusDays(23)); // Devolvió a tiempo
		prestamos.add(prestamoDevuelto4);

		// Andrés devolvió libros
		Prestamo prestamoDevuelto5 = new Prestamo(sucursal5.buscarLibroPorTitulo("El código Da Vinci"), usuario10,  
				LocalDate.now().minusDays(50), LocalDate.now().minusDays(36));
		prestamoDevuelto5.setFechaDevolucion(LocalDate.now().minusDays(40)); // Devolvió a tiempo
		prestamos.add(prestamoDevuelto5);

		Prestamo prestamoDevuelto6 = new Prestamo(sucursal5.buscarLibroPorTitulo("Un mundo feliz"), usuario10, 
				LocalDate.now().minusDays(25), LocalDate.now().minusDays(11));
		prestamoDevuelto6.setFechaDevolucion(LocalDate.now().minusDays(15)); // Devolvió a tiempo
		prestamos.add(prestamoDevuelto6);

		// Sofía devolvió libros
		Prestamo prestamoDevuelto7 = new Prestamo(sucursal5.buscarLibroPorTitulo("Rayuela"), usuario11, 
				LocalDate.now().minusDays(40), LocalDate.now().minusDays(26));
		prestamoDevuelto7.setFechaDevolucion(LocalDate.now().minusDays(30)); // Devolvió a tiempo
		prestamos.add(prestamoDevuelto7);

		System.out.println("=".repeat(60));
		System.out.println("✅ DATOS DE PRUEBA CARGADOS EXITOSAMENTE");
		System.out.println("=".repeat(60));
		System.out.println("📚 Sucursales creadas: " + sucursales.size());
		System.out.println("📖 Total de libros: "
				+ sucursales.stream().mapToInt(s -> s.getColeccion() != null ? s.getColeccion().size() : 0).sum());
		System.out.println("👥 Total de usuarios: " + sucursales.stream()
				.mapToInt(s -> s.getUsuariosAfiliados() != null ? s.getUsuariosAfiliados().size() : 0).sum());
		System.out.println("📝 Total de préstamos: " + prestamos.size());

		long prestamosActivos = prestamos.stream().filter(p -> p.getFechaDevolucion() == null).count();
		long prestamosVencidos = prestamos.stream()
				.filter(p -> p.getFechaDevolucion() == null && LocalDate.now().isAfter(p.getFechaVencimiento()))
				.count();
		long prestamosDevueltos = prestamos.stream().filter(p -> p.getFechaDevolucion() != null).count();

		System.out.println("   • Préstamos activos: " + prestamosActivos);
		System.out.println("   • Préstamos vencidos: " + prestamosVencidos);
		System.out.println("   • Préstamos devueltos: " + prestamosDevueltos);
		System.out.println("=".repeat(60));

		System.out.println("\n🧪 CASOS DE PRUEBA DISPONIBLES:");
		System.out.println("• Usuario con máximo préstamos (María: 3/5)");
		System.out.println("• Préstamos vencidos (Laura, Diego, Roberto)");
		System.out.println("• Libros duplicados en diferentes sucursales");
		System.out.println("• Historial de préstamos devueltos");
		System.out.println("• Usuarios en diferentes sucursales");
		System.out.println("• Variedad de géneros y autores para búsquedas");
		System.out.println("=".repeat(60));
	}

	 /**
     * Muestra un resumen del estado de las colecciones después de cargar los datos de prueba.
     * Esta función es útil para verificar que la carga se realizó correctamente.
     */
	public void verificarDatosPrueba() {
		System.out.println("=== VERIFICACIÓN DE DATOS ===");
		for (Prestamo p : prestamos) {
			System.out.println("Usuario: " + p.getUsuario().getRut() + " - " + p.getUsuario().getNombre());
			System.out.println("Libro: " + p.getLibroPrestado().getTitulo());
			System.out.println("Fecha devolución: " + p.getFechaDevolucion());
			System.out.println("---");
		}
	}
}