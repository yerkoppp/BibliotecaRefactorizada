/**
 * La clase GestorPrestamo se encarga de las operaciones de negocio
 * relacionadas con la gestión de préstamos, devoluciones y extensiones de libros.
 * Modificada para usar búsqueda por título en lugar de ISBN.
 * Lanza IllegalArgumentException en caso de errores de negocio.
 */
package gestion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

public class GestorPrestamo {
    
    private ArrayList<Prestamo> prestamos;
    private HashMap<String, Usuario> usuariosPorRUT;
    private HashMap<String, Libro> librosPorISBN;
    
    private static final int DIAS_EXTENSION_PRESTAMO = 7;

    public GestorPrestamo(ArrayList<Prestamo> prestamos, HashMap<String, Usuario> usuariosPorRUT, HashMap<String, Libro> librosPorISBN) {
        this.prestamos = prestamos;
        this.usuariosPorRUT = usuariosPorRUT;
        this.librosPorISBN = librosPorISBN;
    }
    
    /**
     * Ejecuta una opción de gestión de préstamo basada en un número y parámetros.
     *
     * @param opcion El número de la opción a ejecutar.
     * @param parametros Los datos necesarios para la operación.
     * @return Un mensaje que indica el resultado de la operación.
     */
    public String ejecutarOpcion(int opcion, String... parametros) {
        try {
            switch (opcion) {
                case 1:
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
                case 2:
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
                case 3:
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
                case 4:
                    if (parametros.length >= 1) {
                        return mostrarPrestamosActivosUsuario(parametros[0]);
                    } else {
                        return "Falta el RUT para mostrar préstamos.";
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
     * Busca un libro disponible por título en todas las sucursales.
     * Prioriza libros de la sucursal del usuario si está disponible.
     *
     * @param titulo El título del libro a buscar.
     * @return El libro encontrado y disponible, o null si no se encuentra.
     */
    private Libro buscarLibroPorTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            return null;
        }
        
        titulo = titulo.trim().toLowerCase();
        
        for (Libro libro : librosPorISBN.values()) {
            if (libro.getTitulo().toLowerCase().contains(titulo) && libro.isDisponible()) {
                return libro;
            }
        }
        return null;
    }
    
    /**
     * Busca un libro específico en los préstamos activos de un usuario.
     *
     * @param rutUsuario El RUT del usuario.
     * @param titulo El título del libro a buscar.
     * @return El libro encontrado en préstamos del usuario, o null si no se encuentra.
     */
    private Libro buscarLibroEnPrestamosUsuario(String rutUsuario, String titulo) {
        if (rutUsuario == null || titulo == null) {
            return null;
        }
        
        titulo = titulo.trim().toLowerCase();
        
        for (Prestamo prestamo : prestamos) {
            if (prestamo.getUsuario().getRut().equalsIgnoreCase(rutUsuario) && 
                prestamo.getFechaDevolucion() == null &&
                prestamo.getLibro().getTitulo().toLowerCase().contains(titulo)) {
                return prestamo.getLibro();
            }
        }
        return null;
    }
    
    /**
     * Muestra los libros disponibles que coinciden con el título proporcionado.
     * Útil para que el usuario vea opciones antes de hacer un préstamo.
     *
     * @param titulo El título a buscar.
     * @return Una cadena con los libros encontrados.
     */
    public String mostrarLibrosDisponiblesPorTitulo(String titulo) {
        StringBuilder sb = new StringBuilder();
        if (titulo == null || titulo.trim().isEmpty()) {
            return "Error: Debe proporcionar un título para buscar.";
        }
        
        titulo = titulo.trim().toLowerCase();
        sb.append("Libros disponibles que contienen '").append(titulo).append("':\n");
        
        boolean encontrados = false;
        for (Libro libro : librosPorISBN.values()) {
            if (libro.getTitulo().toLowerCase().contains(titulo) && libro.isDisponible()) {
                sb.append("- ").append(libro.getTitulo()).append(" por ").append(libro.getAutor())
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
     * Presta un libro a un usuario.
     *
     * @param rutUsuario El RUT del usuario que solicita el préstamo.
     * @param libro El libro a prestar.
     * @return El objeto Prestamo creado.
     * @throws IllegalArgumentException si el usuario o libro no son válidos,
     * el usuario tiene préstamos pendientes, el libro no está disponible o la sucursal es incorrecta.
     */
    public Prestamo prestarLibro(String rutUsuario, Libro libro) {
        if (rutUsuario == null || rutUsuario.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT del usuario no puede ser nulo o vacío.");
        }
        if (libro == null) {
            throw new IllegalArgumentException("El libro a prestar no puede ser nulo.");
        }

        Usuario usuario = usuariosPorRUT.get(rutUsuario);
        if (usuario == null) {
            throw new IllegalArgumentException("Usuario no encontrado.");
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
     * Devuelve un libro prestado por un usuario.
     *
     * @param rutUsuario El RUT del usuario.
     * @param libro El libro a devolver.
     * @throws IllegalArgumentException si el préstamo no es válido.
     */
    public void devolverLibro(String rutUsuario, Libro libro) {
        if (rutUsuario == null || rutUsuario.trim().isEmpty() || libro == null) {
            throw new IllegalArgumentException("Los datos de usuario y libro no pueden ser nulos o vacíos.");
        }
        
        Prestamo prestamoEncontrado = buscarPrestamoActivo(rutUsuario, libro);
        if (prestamoEncontrado == null) {
            throw new IllegalArgumentException("No se encontró un préstamo activo para ese usuario y libro.");
        }
        
        prestamoEncontrado.setFechaDevolucion(LocalDate.now());
        libro.setDisponible(true);
        prestamoEncontrado.getUsuario().setPrestamosActivos(prestamoEncontrado.getUsuario().getPrestamosActivos() - 1);
    }
    
    /**
     * Extiende la fecha de vencimiento de un préstamo.
     *
     * @param rutUsuario El RUT del usuario.
     * @param libro El libro del préstamo.
     * @throws IllegalArgumentException si no se encuentra el préstamo activo.
     */
    public void extenderFechaPrestamo(String rutUsuario, Libro libro) {
        if (rutUsuario == null || rutUsuario.trim().isEmpty() || libro == null) {
            throw new IllegalArgumentException("Los datos de usuario y libro no pueden ser nulos o vacíos.");
        }

        Prestamo prestamoEncontrado = buscarPrestamoActivo(rutUsuario, libro);
        if (prestamoEncontrado == null) {
            throw new IllegalArgumentException("No se encontró un préstamo activo para ese usuario y libro.");
        }
        
        prestamoEncontrado.setFechaVencimiento(prestamoEncontrado.getFechaVencimiento().plusDays(DIAS_EXTENSION_PRESTAMO));
    }

    /**
     * Muestra los préstamos activos de un usuario.
     *
     * @param rutUsuario El RUT del usuario.
     * @return Una cadena con los préstamos activos.
     * @throws IllegalArgumentException si el usuario no es encontrado.
     */
    public String mostrarPrestamosActivosUsuario(String rutUsuario) {
        if (rutUsuario == null || rutUsuario.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT del usuario no puede ser nulo o vacío.");
        }

        Usuario usuario = usuariosPorRUT.get(rutUsuario);
        if (usuario == null) {
            throw new IllegalArgumentException("Usuario no encontrado.");
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("Préstamos activos para el usuario ").append(usuario.getNombre()).append(":\n");
        boolean prestamosEncontrados = false;
        
        for (Prestamo prestamo : prestamos) {
            if (prestamo.getUsuario().equals(usuario) && prestamo.getFechaDevolucion() == null) {
                sb.append("  - Libro: ").append(prestamo.getLibro().getTitulo()).append(", Vence: ").append(prestamo.getFechaVencimiento()).append("\n");
                prestamosEncontrados = true;
            }
        }
        
        if (!prestamosEncontrados) {
            sb.append("No se encontraron préstamos activos para este usuario.");
        }
        
        return sb.toString();
    }
    
    /**
     * Busca un préstamo activo para un usuario y un libro.
     *
     * @param rutUsuario El RUT del usuario.
     * @param libro El libro a buscar.
     * @return El préstamo si es encontrado, o null en caso contrario.
     */
    private Prestamo buscarPrestamoActivo(String rutUsuario, Libro libro) {
        for (Prestamo prestamo : prestamos) {
            if (prestamo.getUsuario().getRut().equalsIgnoreCase(rutUsuario) && 
                prestamo.getLibro().equals(libro) && 
                prestamo.getFechaDevolucion() == null) {
                return prestamo;
            }
        }
        return null;
    }
}