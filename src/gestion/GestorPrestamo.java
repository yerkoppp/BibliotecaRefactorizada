/**
 * La clase GestorPrestamo se encarga de las operaciones de negocio
 * relacionadas con la gestión de préstamos, devoluciones y extensiones de libros.
 * Lanza IllegalArgumentException en caso de errores de negocio.
 */
package gestion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

public class GestorPrestamo {
    
    private ArrayList<Prestamo> prestamos;
    private HashMap<String, Usuario> usuariosPorRUT;
    
    public GestorPrestamo(ArrayList<Prestamo> prestamos, HashMap<String, Usuario> usuariosPorRUT) {
        this.prestamos = prestamos;
        this.usuariosPorRUT = usuariosPorRUT;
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
        
        // Asumimos que la lógica del límite de préstamos está en la clase Usuario
        // y que el gestor lo comprueba
        if (usuario.getPrestamosActivos() >= Usuario.PRESTAMOS_MAXIMO) {
            throw new IllegalArgumentException("El usuario ya ha alcanzado el límite de " + Usuario.PRESTAMOS_MAXIMO + " préstamos.");
        }

        if (!libro.isDisponible()) {
            throw new IllegalArgumentException("El libro no está disponible para préstamo.");
        }
        
        // Se crea el préstamo y se le delega la lógica al usuario y libro
        Prestamo nuevoPrestamo = new Prestamo(libro, usuario);
        prestamos.add(nuevoPrestamo);
        libro.setDisponible(false); // La clase Libro se encarga de su propio estado
        usuario.setPrestamosActivos(usuario.getPrestamosActivos() + 1); // El gestor actualiza el estado del usuario
        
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
        
        prestamoEncontrado.setFechaVencimiento(prestamoEncontrado.getFechaVencimiento().plusDays(7));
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
     * Este método es privado porque es una ayuda interna del gestor.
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