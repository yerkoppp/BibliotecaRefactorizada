/**
 * @author Yerko Osorio
 * @version 1.5
 */
package gestion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * La clase GestorPrestamo administra la lógica de negocio central para la
 * gestión de préstamos de libros en el sistema de la biblioteca. Se encarga
 * de registrar nuevos préstamos, procesar devoluciones, manejar extensiones
 * de fechas y proporcionar reportes sobre préstamos activos e historial
 * de préstamos de usuarios.
 *
 */
public class GestorPrestamo {
    
	 /**
     * Lista central que almacena todos los registros de préstamos (activos e históricos).
     */
    private ArrayList<Prestamo> prestamos;
    
    /**
     * Mapa de todos los usuarios del sistema, indexados por su RUT, utilizado
     * para verificar la existencia del usuario al momento de realizar un préstamo.
     */
    private HashMap<String, Usuario> usuariosPorRUT;
    
    /**
     * Mapa de todos los libros del sistema, indexados por su ISBN, utilizado
     * para obtener detalles de los libros y su disponibilidad.
     */
    private HashMap<String, Libro> librosPorISBN;
    
    /**
     * Constante que define el número de días que se añade a la fecha de vencimiento
     * cuando un préstamo es extendido.
     */
    private static final int DIAS_EXTENSION_PRESTAMO = 7;

    /**
     * Constructor del GestorPrestamo.
     * Inicializa el gestor con las colecciones centrales de datos del sistema.
     *
     * @param prestamos La lista mutable de todos los préstamos.
     * @param usuariosPorRUT El mapa de usuarios indexado por su RUT.
     * @param librosPorISBN El mapa de libros indexado por su ISBN.
     */
    public GestorPrestamo(ArrayList<Prestamo> prestamos, HashMap<String, Usuario> usuariosPorRUT, HashMap<String, Libro> librosPorISBN) {
        this.prestamos = prestamos;
        this.usuariosPorRUT = usuariosPorRUT;
        this.librosPorISBN = librosPorISBN;
    }
    
    /**
     * Ejecuta una opción de gestión de préstamo basada en un número y parámetros.
     * Actúa como el despachador central de todas las operaciones de préstamo.
     *
     * @param opcion El número entero que indica la operación a realizar (1: Prestar, 2: Devolver, etc.).
     * @param parametros Argumentos adicionales necesarios para la operación (ej. RUT de usuario, título de libro).
     * @return Una cadena de texto con el resultado de la operación (mensaje de éxito, error, o listado).
     */
    public String ejecutarOpcion(int opcion, String... parametros) {
        try {
            switch (opcion) {
                case 1: // Prestar libro
                    if (parametros.length >= 2) {
                        String rut = parametros[0];
                        String titulo = parametros[1];
                        Libro libro = buscarLibroPorTitulo(titulo);
                        if (libro == null) {
                            return "Error: No se encontró ningún libro disponible con el título: " + titulo;
                        }
                        return "Préstamo creado: " + prestarLibro(rut, libro);
                    } else {
                        return "Faltan parámetros para prestar libro.";
                    }
                case 2: // Devolver libro
                    if (parametros.length >= 2) {
                        String rut = parametros[0];
                        String titulo = parametros[1];
                        Libro libro = buscarLibroEnPrestamosUsuario(rut, titulo);
                        if (libro == null) {
                            return "Error: No se encontró un préstamo activo del libro '" + titulo + "' para el usuario con RUT: " + rut;
                        }
                        devolverLibro(rut, libro);
                        return "Devolución registrada exitosamente.";
                    } else {
                        return "Faltan parámetros para devolver libro.";
                    }
                case 3: // Extender fecha
                    if (parametros.length >= 2) {
                        String rut = parametros[0];
                        String titulo = parametros[1];
                        Libro libro = buscarLibroEnPrestamosUsuario(rut, titulo);
                        if (libro == null) {
                            return "Error: No se encontró un préstamo activo del libro '" + titulo + "' para el usuario con RUT: " + rut;
                        }
                        extenderFechaPrestamo(rut, libro);
                        return "Fecha de vencimiento extendida exitosamente.";
                    } else {
                        return "Faltan parámetros para extender la fecha de préstamo.";
                    }
                case 4: // Mostrar préstamos activos
                    if (parametros.length >= 1) {
                        return mostrarPrestamosActivosUsuario(parametros[0]);
                    } else {
                        return "Falta el RUT para mostrar préstamos.";
                    }
                case 5: // Mostrar historial (NUEVA FUNCIONALIDAD)
                    if (parametros.length >= 1) {
                        return mostrarHistorialPrestamosUsuario(parametros[0]);
                    } else {
                        return "Falta el RUT para mostrar historial.";
                    }
                case 6: // Buscar libros disponibles
                    if (parametros.length >= 1) {
                        return mostrarLibrosDisponiblesPorTitulo(parametros[0]);
                    } else {
                        return "Falta el título para buscar libros disponibles.";
                    }
                case 0:
                    return "";
                default:
                    return "Opción no válida. Por favor, intente de nuevo.";
            }
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }
    
    /**
     * Busca un ejemplar de libro que esté disponible para préstamo basándose en su título.
     * La búsqueda es parcial (contiene el texto) e ignora mayúsculas/minúsculas.
     *
     * @param titulo El título o parte del título del libro a buscar.
     * @return El primer objeto {@code Libro} disponible que coincida, o {@code null} si no se encuentra.
     */
    private Libro buscarLibroPorTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            return null;
        }
        
        titulo = titulo.trim().toLowerCase();
        
        for (Libro libro : librosPorISBN.values()) {
            if (libro.getTitulo().toLowerCase().contains(titulo)) {
                return libro;
            }
        }
        return null;
    }
    
    /**
     * Busca el objeto {@code Libro} asociado a un préstamo activo de un usuario
     * específico, utilizando el título del libro como criterio de coincidencia parcial.
     *
     * @param rutUsuario El RUT del usuario con el préstamo activo.
     * @param titulo El título del libro prestado.
     * @return El objeto {@code Libro} si está en préstamo activo por el usuario, o {@code null}.
     * @throws IllegalArgumentException Si el RUT es inválido o el usuario no existe.
     */
    private Libro buscarLibroEnPrestamosUsuario(String rutUsuario, String titulo) {
        if (rutUsuario == null || titulo == null) {
            return null;
        }
        
        Usuario usuario = validarYObtenerUsuario(rutUsuario);
    	rutUsuario = usuario.getRut();
        
        titulo = titulo.trim().toLowerCase();
        
        for (Prestamo prestamo : prestamos) {
            if (prestamo.getUsuario().getRut().equalsIgnoreCase(rutUsuario) && 
                prestamo.getFechaDevolucion() == null &&
                prestamo.getLibroPrestado().getTitulo().toLowerCase().contains(titulo)) {
                return prestamo.getLibroPrestado();
            }
        }
        return null;
    }
    
    /**
     * Muestra una lista de todos los libros disponibles en el sistema que
     * contengan el fragmento de título proporcionado, incluyendo la sucursal donde se encuentran.
     *
     * @param titulo El fragmento de título a buscar.
     * @return Una cadena formateada con los libros disponibles y su sucursal, o un mensaje de no encontrado.
     */
    public String mostrarLibrosDisponiblesPorTitulo(String titulo) {
        StringBuilder sb = new StringBuilder();
        if (titulo == null || titulo.trim().isEmpty()) {
            return "Error: Debe proporcionar un título para buscar.";
        }
        
        titulo = titulo.trim().toLowerCase();
        sb.append("=== LIBROS DISPONIBLES QUE CONTIENEN '").append(titulo).append("' ===\n");
        
        boolean encontrados = false;
        for (Libro libro : librosPorISBN.values()) {
            if (libro.getTitulo().toLowerCase().contains(titulo) && libro.isDisponible()) {
                sb.append("• ").append(libro.getTitulo()).append(" - ").append(libro.getAutor())
                  .append(" (").append(libro.getSucursal().getNombre()).append(")\n");
                encontrados = true;
            }
        }
        
        if (!encontrados) {
            sb.append("No se encontraron libros disponibles con ese título.");
        }
        
        return sb.toString();
    }
    
    /**
     * Registra un nuevo préstamo para un usuario y un libro específicos.
     * Valida si el usuario existe, si el libro está disponible, si están
     * afiliados a la misma sucursal y si el usuario no ha excedido su límite de préstamos.
     *
     * @param rutUsuario El RUT del usuario que recibirá el préstamo.
     * @param libro El objeto {@code Libro} que se va a prestar.
     * @return El objeto {@code Prestamo} recién creado.
     * @throws IllegalArgumentException Si la validación (RUT, disponibilidad, límite, sucursal) falla.
     */
    public Prestamo prestarLibro(String rutUsuario, Libro libro) {
        if (rutUsuario == null || rutUsuario.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT del usuario no puede ser nulo o vacío.");
        }
        if (libro == null) {
            throw new IllegalArgumentException("El libro a prestar no puede ser nulo.");
        }

        Usuario usuario = validarYObtenerUsuario(rutUsuario);
    	rutUsuario = usuario.getRut();
        
        if(usuario.getSucursalAfiliada() == null || !usuario.getSucursalAfiliada().equals(libro.getSucursal())) {
			throw new IllegalArgumentException(
					"El usuario no está afiliado a la sucursal donde se encuentra el libro.");
		}
        
        if (usuario.getPrestamosActivos() >= Usuario.PRESTAMOS_MAXIMO) {
            throw new IllegalArgumentException("El usuario ya ha alcanzado el límite de " + Usuario.PRESTAMOS_MAXIMO + " préstamos.");
        }

        if (!libro.isDisponible()) {
            throw new IllegalArgumentException("El libro no está disponible para préstamo.");
        }
        
        Prestamo nuevoPrestamo = new Prestamo(libro, usuario);
        prestamos.add(nuevoPrestamo);
        libro.setDisponible(false);
        usuario.setPrestamosActivos(usuario.getPrestamosActivos() + 1);
        
        return nuevoPrestamo;
    }
    
    /**
     * Procesa la devolución de un libro, marcando el préstamo como inactivo (estableciendo
     * la fecha de devolución), actualizando la disponibilidad del libro y reduciendo
     * el contador de préstamos activos del usuario.
     *
     * @param rutUsuario El RUT del usuario que devuelve el libro.
     * @param libro El objeto {@code Libro} que se está devolviendo.
     * @throws IllegalArgumentException Si la validación falla (RUT, libro nulo, no hay préstamo activo).
     */
    public void devolverLibro(String rutUsuario, Libro libro) {
        if (rutUsuario == null || rutUsuario.trim().isEmpty() || libro == null) {
            throw new IllegalArgumentException("Los datos de usuario y libro no pueden ser nulos o vacíos.");
        }
        
        Usuario usuario = validarYObtenerUsuario(rutUsuario);
    	rutUsuario = usuario.getRut();
        
        Prestamo prestamoEncontrado = buscarPrestamoActivo(rutUsuario, libro);
        if (prestamoEncontrado == null) {
            throw new IllegalArgumentException("No se encontró un préstamo activo para ese usuario y libro.");
        }
        
        prestamoEncontrado.setFechaDevolucion(LocalDate.now());
        libro.setDisponible(true);
        prestamoEncontrado.getUsuario().setPrestamosActivos(prestamoEncontrado.getUsuario().getPrestamosActivos() - 1);
    }
    
    /**
     * Extiende la fecha de vencimiento de un préstamo activo en la cantidad de días definida
     * por la constante {@code DIAS_EXTENSION_PRESTAMO}.
     *
     * @param rutUsuario El RUT del usuario con el préstamo.
     * @param libro El objeto {@code Libro} cuyo préstamo se desea extender.
     * @throws IllegalArgumentException Si la validación falla (RUT inválido, usuario no encontrado, no hay préstamo activo).
     */
    public void extenderFechaPrestamo(String rutUsuario, Libro libro) {
        if (rutUsuario == null || rutUsuario.trim().isEmpty() || libro == null) {
            throw new IllegalArgumentException("Los datos de usuario y libro no pueden ser nulos o vacíos.");
        }
        
        Usuario usuario = validarYObtenerUsuario(rutUsuario);
    	rutUsuario = usuario.getRut();

        Prestamo prestamoEncontrado = buscarPrestamoActivo(rutUsuario, libro);
        if (prestamoEncontrado == null) {
            throw new IllegalArgumentException("No se encontró un préstamo activo para ese usuario y libro.");
        }
        
        prestamoEncontrado.setFechaVencimiento(prestamoEncontrado.getFechaVencimiento().plusDays(DIAS_EXTENSION_PRESTAMO));
    }

    /**
     * Genera un listado de todos los préstamos que un usuario tiene activos actualmente.
     * El listado incluye información de vencimiento, marcando si están VENCIDOS.
     *
     * @param rutUsuario El RUT del usuario cuyos préstamos activos se desean mostrar.
     * @return Una cadena formateada con la lista de préstamos activos o un mensaje de no hay préstamos.
     * @throws IllegalArgumentException Si el RUT es inválido o el usuario no existe.
     */
    public String mostrarPrestamosActivosUsuario(String rutUsuario) {
        if (rutUsuario == null || rutUsuario.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT del usuario no puede ser nulo o vacío.");
        }

        Usuario usuario = validarYObtenerUsuario(rutUsuario);
    	rutUsuario = usuario.getRut();
        
        StringBuilder sb = new StringBuilder();
        sb.append("=== PRÉSTAMOS ACTIVOS: ").append(usuario.getNombre()).append(" ===\n");
        boolean prestamosEncontrados = false;
        
        for (Prestamo prestamo : prestamos) {
            if (prestamo.getUsuario().equals(usuario) && prestamo.getFechaDevolucion() == null) {
                sb.append(formatearPrestamo(prestamo, false)).append("\n");
                prestamosEncontrados = true;
            }
        }
        
        if (!prestamosEncontrados) {
            sb.append("No se encontraron préstamos activos para este usuario.");
        }
        
        return sb.toString();
    }
    
    /**
     * Muestra el historial completo de préstamos de un usuario, incluyendo
     * una sección para préstamos activos, una para devueltos y un resumen de las estadísticas.
     *
     * @param rutUsuario El RUT del usuario cuyo historial se desea mostrar.
     * @return Una cadena formateada con el historial de préstamos y un resumen estadístico.
     * @throws IllegalArgumentException Si el RUT es inválido o el usuario no existe.
     */
    public String mostrarHistorialPrestamosUsuario(String rutUsuario) {
        if (rutUsuario == null || rutUsuario.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT del usuario no puede ser nulo o vacío.");
        }

        Usuario usuario = validarYObtenerUsuario(rutUsuario);
    	rutUsuario = usuario.getRut();
        
        StringBuilder sb = new StringBuilder();
        sb.append("=== HISTORIAL COMPLETO DE PRÉSTAMOS: ").append(usuario.getNombre()).append(" ===\n");
        
        int prestamosActivos = 0;
        int prestamosDevueltos = 0;
        int prestamosVencidos = 0;
        boolean hayPrestamos = false;
        
        sb.append("\n--- PRÉSTAMOS ACTIVOS ---\n");
        for (Prestamo prestamo : prestamos) {
            if (prestamo.getUsuario().equals(usuario) && prestamo.getFechaDevolucion() == null) {
                sb.append(formatearPrestamo(prestamo, false)).append("\n");
                prestamosActivos++;
                hayPrestamos = true;
                if (LocalDate.now().isAfter(prestamo.getFechaVencimiento())) {
                    prestamosVencidos++;
                }
            }
        }
        if (prestamosActivos == 0) {
            sb.append("Sin préstamos activos.\n");
        }
        
        sb.append("\n--- PRÉSTAMOS DEVUELTOS ---\n");
        for (Prestamo prestamo : prestamos) {
            if (prestamo.getUsuario().equals(usuario) && prestamo.getFechaDevolucion() != null) {
                sb.append(formatearPrestamo(prestamo, true)).append("\n");
                prestamosDevueltos++;
                hayPrestamos = true;
            }
        }
        if (prestamosDevueltos == 0) {
            sb.append("Sin préstamos devueltos.\n");
        }
        
        if (hayPrestamos) {
            sb.append("\n=== RESUMEN ===\n");
            sb.append("Total de préstamos: ").append(prestamosActivos + prestamosDevueltos).append("\n");
            sb.append("Préstamos activos: ").append(prestamosActivos).append("\n");
            sb.append("Préstamos devueltos: ").append(prestamosDevueltos).append("\n");
            sb.append("Préstamos vencidos: ").append(prestamosVencidos).append("\n");
        } else {
            sb.append("Este usuario no tiene historial de préstamos.");
        }
        
        return sb.toString();
    }
    
    /**
     * Formatea los datos de un préstamo para su visualización en un listado.
     * Incluye el título, autor, fechas y el estado (VENCIDO/CON RETRASO).
     *
     * @param prestamo El objeto {@code Prestamo} a formatear.
     * @param esHistorico Indica si el formato es para un listado histórico (incluye fecha de devolución) o activo.
     * @return Una cadena formateada con los detalles del préstamo.
     */
    private String formatearPrestamo(Prestamo prestamo, boolean esHistorico) {
        StringBuilder sb = new StringBuilder();
        sb.append("  • ").append(prestamo.getLibroPrestado().getTitulo()).append(" - ").append(prestamo.getLibroPrestado().getAutor());
        sb.append("\n    Fecha préstamo: ").append(prestamo.getFechaPrestamo());
        sb.append(" | Vencimiento: ").append(prestamo.getFechaVencimiento());
        
        if (esHistorico && prestamo.getFechaDevolucion() != null) {
            sb.append(" | Devuelto: ").append(prestamo.getFechaDevolucion());
            if (prestamo.getFechaDevolucion().isAfter(prestamo.getFechaVencimiento())) {
                sb.append(" (CON RETRASO)");
            }
        } else if (!esHistorico) {
            if (LocalDate.now().isAfter(prestamo.getFechaVencimiento())) {
                sb.append(" (VENCIDO)");
            }
        }
        
        return sb.toString();
    }
    
    /**
     * Busca un préstamo activo específico en la lista de préstamos.
     * Es crucial para las operaciones de devolución y extensión.
     *
     * @param rutUsuario El RUT del usuario asociado al préstamo.
     * @param libro El objeto {@code Libro} asociado al préstamo.
     * @return El objeto {@code Prestamo} activo que coincide, o {@code null}.
     * @throws IllegalArgumentException Si el RUT es inválido o el usuario no existe.
     */
    private Prestamo buscarPrestamoActivo(String rutUsuario, Libro libro) {
    	if (rutUsuario == null || rutUsuario.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT del usuario no puede ser nulo o vacío.");
        }
    	Usuario usuario = validarYObtenerUsuario(rutUsuario);
    	rutUsuario = usuario.getRut();
		
		if (libro == null) {
			throw new IllegalArgumentException("El libro no puede ser nulo.");
		}
        
    	for (Prestamo prestamo : prestamos) {
            if (prestamo.getUsuario().getRut().equalsIgnoreCase(rutUsuario) && 
                prestamo.getLibroPrestado().equals(libro) && 
                prestamo.getFechaDevolucion() == null) {
                return prestamo;
            }
        }
        return null;
    }
    
    /**
     * Valida el formato y existencia de un usuario a partir de su RUT.
     * Este método centraliza la lógica de validación de RUT y la búsqueda
     * en el mapa de usuarios, lanzando excepciones claras en caso de error.
     * Es un método utilitario diseñado para ser llamado al inicio de las
     * funciones públicas de gestión de préstamos.
     * * @param rut El RUT del usuario a buscar (se normalizará y validará).
     * @return El objeto {@code Usuario} encontrado en el sistema.
     * @throws IllegalArgumentException Si el RUT es nulo/vacío, si el formato
     * del RUT es inválido según {@code ValidadorRUT},
     * o si no se encuentra ningún usuario con ese RUT.
     */
    private Usuario validarYObtenerUsuario(String rut) {
        String rutNormalizado = ValidadorRUT.normalizarRut(rut);
        if (!ValidadorRUT.esRutValido(rut)) {
            throw new IllegalArgumentException("RUT inválido.");
        }
        Usuario usuario = usuariosPorRUT.get(rutNormalizado);
        if (usuario == null) {
            throw new IllegalArgumentException("Usuario no encontrado.");
        }
        return usuario;
    }
}