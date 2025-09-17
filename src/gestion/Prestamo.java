/**
 * La clase Prestamo representa un registro de un libro prestado a un usuario
 * por un período de tiempo definido.
 */
package gestion;

import java.time.LocalDate;

public class Prestamo {

	public static final int DIAS_PRESTAMO = 14;
	private Libro libroPrestado;
	private Usuario usuario;
	private Sucursal sucursal;
	private LocalDate fechaPrestamo;
	private LocalDate fechaVencimiento;
	private LocalDate fechaDevolucion;
	
	/**
	 * Constructor principal para la clase Prestamo.
	 * Inicializa un nuevo préstamo con el libro, el usuario, la fecha de préstamo y la fecha de vencimiento.
	 * La sucursal se infiere automáticamente del libro.
	 *
	 * @param libroPrestado El libro que se presta.
	 * @param usuario El usuario que recibe el préstamo.
	 * @param fechaPrestamo La fecha en que se realiza el préstamo.
	 * @param fechaVencimiento La fecha en que el préstamo vence.
	 */
    public Prestamo(Libro libroPrestado, Usuario usuario, LocalDate fechaPrestamo, LocalDate fechaVencimiento) {
        if (libroPrestado == null || usuario == null) {
            throw new IllegalArgumentException("El libro y el usuario no pueden ser nulos.");
        }
        this.libroPrestado = libroPrestado;
        this.usuario = usuario;
        this.sucursal = libroPrestado.getSucursal();
        this.fechaPrestamo = fechaPrestamo;
        this.fechaVencimiento = fechaVencimiento;
        this.fechaDevolucion = null;
    }
    
    /**
     * Constructor que crea un nuevo préstamo con la fecha de préstamo actual
     * y la fecha de vencimiento por defecto.
     *
     * @param libroPrestado El libro que se presta.
     * @param usuario El usuario que recibe el préstamo.
     */
    public Prestamo(Libro libroPrestado, Usuario usuario) {
        this(libroPrestado, usuario, LocalDate.now(), LocalDate.now().plusDays(DIAS_PRESTAMO));
    }
	
	// --- Métodos de acceso (Getters y Setters) con Javadoc ---

	/**
	 * Obtiene el libro prestado.
	 * @return El libro prestado.
	 */
	public Libro getLibroPrestado() {
		return libroPrestado;
	}

	/**
	 * Establece el libro prestado.
	 * @param libroPrestado El nuevo libro prestado.
	 */
	public void setLibroPrestado(Libro libroPrestado) {
		this.libroPrestado = libroPrestado;
	}

	/**
	 * Obtiene el usuario que hizo el préstamo.
	 * @return El usuario del préstamo.
	 */
	public Usuario getUsuario() {
		return usuario;
	}

	/**
	 * Establece el usuario del préstamo.
	 * @param usuario El nuevo usuario del préstamo.
	 */
	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	/**
	 * Obtiene la sucursal asociada al préstamo.
	 * @return La sucursal del préstamo.
	 */
	public Sucursal getSucursal() {
		return sucursal;
	}

	/**
	 * Establece la sucursal asociada al préstamo.
	 * @param sucursal La nueva sucursal del préstamo.
	 */
	public void setSucursal(Sucursal sucursal) {
		this.sucursal = sucursal;
	}

	/**
	 * Obtiene la fecha en que se realizó el préstamo.
	 * @return La fecha del préstamo.
	 */
	public LocalDate getFechaPrestamo() {
		return fechaPrestamo;
	}

	/**
	 * Establece la fecha del préstamo.
	 * @param fechaPrestamo La nueva fecha de préstamo.
	 */
	public void setFechaPrestamo(LocalDate fechaPrestamo) {
		this.fechaPrestamo = fechaPrestamo;
	}

	/**
	 * Obtiene la fecha de vencimiento del préstamo.
	 * @return La fecha de vencimiento.
	 */
	public LocalDate getFechaVencimiento() {
		return fechaVencimiento;
	}

	/**
	 * Establece la fecha de vencimiento del préstamo.
	 * @param fechaVencimiento La nueva fecha de vencimiento.
	 */
	public void setFechaVencimiento(LocalDate fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}

	/**
	 * Obtiene la fecha en que se devolvió el libro.
	 * @return La fecha de devolución, o null si no se ha devuelto.
	 */
	public LocalDate getFechaDevolucion() {
		return fechaDevolucion;
	}

	/**
	 * Establece la fecha en que se devolvió el libro.
	 * @param fechaDevolucion La fecha de devolución.
	 */
	public void setFechaDevolucion(LocalDate fechaDevolucion) {
		this.fechaDevolucion = fechaDevolucion;
	}
	
	// Método de compatibilidad para gestores y reportes
    public Libro getLibro() {
        return libroPrestado;
    }

}