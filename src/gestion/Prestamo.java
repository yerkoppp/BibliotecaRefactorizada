/**
 * @author Yerko Osorio
 */
package gestion;

import java.time.LocalDate;

/**
 * Representa un préstamo de libro
 */
public class Prestamo {

	public static final int DIAS_PRESTAMO = 14;
	private Libro libroPrestado;
	private Usuario usuario;
	private Sucursal sucursal;
	private LocalDate fechaPrestamo;
	private LocalDate fechaVencimiento;
	private LocalDate fechaDevolucion;
	
	/**
	 * 
	 */
	public Prestamo() {
		
		this.fechaPrestamo = LocalDate.now();
		this.fechaVencimiento = fechaPrestamo.plusDays(DIAS_PRESTAMO);
	}

	/**
	 * @param libroPrestado
	 * @param usuario
	 * @param sucursal
	 * @param fechaPrestamo
	 */
	public Prestamo(Libro libroPrestado, Usuario usuario, Sucursal sucursal) {

		this.libroPrestado = libroPrestado;
		this.usuario = usuario;
		this.sucursal = sucursal;
		this.fechaPrestamo = LocalDate.now();
		this.fechaVencimiento = fechaPrestamo.plusDays(DIAS_PRESTAMO);
		this.fechaDevolucion = null;
	}

	/**
	 * @return the libroPrestado
	 */
	public Libro getLibroPrestado() {
		return libroPrestado;
	}

	/**
	 * @param libroPrestado the libroPrestado to set
	 */
	public void setLibroPrestado(Libro libroPrestado) {
		this.libroPrestado = libroPrestado;
	}

	/**
	 * @return the usuario
	 */
	public Usuario getUsuario() {
		return usuario;
	}

	/**
	 * @param usuario the usuario to set
	 */
	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	/**
	 * @return the sucursal
	 */
	public Sucursal getSucursal() {
		return sucursal;
	}

	/**
	 * @param sucursal the sucursal to set
	 */
	public void setSucursal(Sucursal sucursal) {
		this.sucursal = sucursal;
	}

	/**
	 * @return the fechaPrestamo
	 */
	public LocalDate getFechaPrestamo() {
		return fechaPrestamo;
	}

	/**
	 * @param fechaPrestamo the fechaPrestamo to set
	 */
	public void setFechaPrestamo(LocalDate fechaPrestamo) {
		this.fechaPrestamo = fechaPrestamo;
	}

	/**
	 * @return the fechaVencimiento
	 */
	public LocalDate getFechaVencimiento() {
		return fechaVencimiento;
	}

	/**
	 * @param fechaVencimiento the fechaVencimiento to set
	 */
	public void setFechaVencimiento(LocalDate fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}

	/**
	 * @return the fechaDevolucion
	 */
	public LocalDate getFechaDevolucion() {
		return fechaDevolucion;
	}

	/**
	 * @param fechaDevolucion the fechaDevolucion to set
	 */
	public void setFechaDevolucion(LocalDate fechaDevolucion) {
		this.fechaDevolucion = fechaDevolucion;
	}
	
	
	

	
	
	
	
	
	
	
	

}
