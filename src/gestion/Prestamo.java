/**
 * @author Yerko Osorio
 * @version 1.5
 */
package gestion;

import java.time.LocalDate;

/**
 * La clase Prestamo representa un registro de un libro prestado a un usuario
 * por un período de tiempo definido. Esta clase rastrea la relación entre un libro,
 * un usuario, la sucursal de origen y las fechas clave del ciclo de préstamo.
 *
 */
public class Prestamo {

	/**
	 * Número de días por defecto que dura el préstamo de un libro.
	 * El valor actual es {@value #DIAS_PRESTAMO} días.
	 */
	public static final int DIAS_PRESTAMO = 14;

	/**
	 * El objeto {@code Libro} que fue prestado.
	 */
	private Libro libroPrestado;

	/**
	 * El objeto {@code Usuario} que recibió el préstamo.
	 */
	private Usuario usuario;

	/**
	 * La {@code Sucursal} asociada al préstamo. Se infiere del libro en el momento de la creación.
	 */
	private Sucursal sucursal;

	/**
	 * La fecha exacta en que se realizó el préstamo.
	 */
	private LocalDate fechaPrestamo;

	/**
	 * La fecha límite en la que el libro debe ser devuelto.
	 */
	private LocalDate fechaVencimiento;

	/**
	 * La fecha real en que el libro fue devuelto. Es {@code null} si el préstamo está activo.
	 */
	private LocalDate fechaDevolucion;
	
	/**
	 * Constructor principal para la clase Prestamo.
	 * Inicializa un nuevo préstamo con el libro, el usuario, la fecha de préstamo y la fecha de vencimiento.
	 * La sucursal se infiere automáticamente del libro mediante {@code libroPrestado.getSucursal()}.
	 *
	 * @param libroPrestado El libro que se presta.
	 * @param usuario El usuario que recibe el préstamo.
	 * @param fechaPrestamo La fecha en que se realiza el préstamo.
	 * @param fechaVencimiento La fecha en que el préstamo vence.
	 * @throws IllegalArgumentException Si {@code libroPrestado} o {@code usuario} son nulos.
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
	 * (utilizando {@code LocalDate.now()}) y calcula la fecha de vencimiento
	 * añadiendo {@code DIAS_PRESTAMO} ({@value #DIAS_PRESTAMO} días) a la fecha actual.
	 *
     * @param libroPrestado El libro que se presta.
     * @param usuario El usuario que recibe el préstamo.
	 * @throws IllegalArgumentException Si {@code libroPrestado} o {@code usuario} son nulos (propagado desde el constructor principal).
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
	 * @return La fecha de devolución, o {@code null} si el libro aún no se ha devuelto (préstamo activo).
	 */
	public LocalDate getFechaDevolucion() {
		return fechaDevolucion;
	}

	/**
	 * Establece la fecha en que se devolvió el libro.
	 * Asignar una fecha aquí marca el préstamo como finalizado.
	 * @param fechaDevolucion La fecha de devolución.
	 */
	public void setFechaDevolucion(LocalDate fechaDevolucion) {
		this.fechaDevolucion = fechaDevolucion;
	}
	
	/**
     * Retorna una representación en formato de cadena de texto (String) del objeto Prestamo.
     * Incluye información clave como el libro, el usuario, la sucursal y el estado de las fechas.
     *
     * @return Una cadena que contiene los detalles del préstamo.
     */
    @Override
    public String toString() {
        return String.format("Préstamo: Libro='%s' a Usuario='%s' (%s). Inicio: %s, Vence: %s, Devuelto: %s",
                libroPrestado.getTitulo(),
                usuario.getNombre(),
                sucursal != null ? sucursal.getNombre() : "Sucursal Desconocida",
                fechaPrestamo,
                fechaVencimiento,
                fechaDevolucion == null ? "Pendiente" : fechaDevolucion);
    }

}