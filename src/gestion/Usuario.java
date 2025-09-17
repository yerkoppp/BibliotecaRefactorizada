/**
 * 
 */
package gestion;

import java.util.ArrayList;
import java.util.Objects;

/**
 * 
 */
public class Usuario {
	
	public static final int PRESTAMOS_MAXIMO = 5;
	private String nombre;
	private String rut;
	private String correo;
	private int prestamosActivos;
	private Sucursal sucursalAfiliada;
	private ArrayList<Libro> librosPrestados;
	
	/**
	 * 
	 */
	public Usuario() {
		// TODO Auto-generated constructor stub
	}
	
	public Usuario(String nombre, String rut) {
		if (!SistemaBiblioteca.validarRUT(rut)) {
	        throw new IllegalArgumentException("RUT inválido");
	    }
		this.nombre = nombre;
		this.rut = rut;
	}

	/**
	 * @param nombre
	 * @param rut
	 * @param correo
	 * @param prestamosActivos
	 * @param sucursalAfiliada
	 */
	public Usuario(String nombre, String rut, String correo) {
		if (!SistemaBiblioteca.validarRUT(rut)) {
	        throw new IllegalArgumentException("RUT inválido");
	    }
		
		this.nombre = nombre;
		this.rut = rut;
		this.correo = correo;
		this.prestamosActivos = 0;
		this.sucursalAfiliada = null;
		this.librosPrestados = new ArrayList<>(); // Inicializar la propia colección
	    
	}
	
	

	/**
	 * @return the correo
	 */
	public String getCorreo() {
		return correo;
	}

	/**
	 * @param correo the correo to set
	 */
	public void setCorreo(String correo) {
		this.correo = correo;
	}

	/**
	 * @return the prestamosActivos
	 */
	public int getPrestamosActivos() {
		return prestamosActivos;
	}

	/**
	 * @param prestamosActivos the prestamosActivos to set
	 */
	public void setPrestamosActivos(int prestamosActivos) {
		this.prestamosActivos = prestamosActivos;
	}

	/**
	 * @return the sucursalAfiliada
	 */
	public Sucursal getSucursalAfiliada() {
		return sucursalAfiliada;
	}

	/**
	 * @param sucursalAfiliada the sucursalAfiliada to set
	 */
	public void setSucursalAfiliada(Sucursal sucursalAfiliada) {
		this.sucursalAfiliada = sucursalAfiliada;
	}

	/**
	 * @return the nombre
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * @param nombre the nombre to set
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	/**
	 * @param rut the rut to set
	 */
	public void setRut(String rut) {
		this.rut = rut;
	}

	/**
	 * @return the rut
	 */
	public String getRut() {
		return rut;
	}
	
	/**
	 * @return the librosPrestados
	 */
	public ArrayList<Libro> getLibrosPrestados() {
		return librosPrestados;
	}

	/**
	 * @param librosPrestados the librosPrestados to set
	 */
	public void setLibrosPrestados(ArrayList<Libro> librosPrestados) {
		this.librosPrestados = librosPrestados;
	}
	
	@Override
	public boolean equals(Object obj) {
	    if (this == obj) {
	        return true;
	    }
	    if (obj == null || getClass() != obj.getClass()) {
	        return false;
	    }
	    Usuario otroUSuario = (Usuario) obj;
	    return Objects.equals(this.rut, otroUSuario.rut); // Comparar por RUT
	}

	@Override
	public int hashCode() {
	    return Objects.hash(rut); // Generar hash basado en RUT
	}

	@Override
	public String toString() {
		return String.format("Nombre: %s; RUT: %s; Email: %s; Préstamos Activos: %d; Sucursal: %s", 
				nombre, rut, correo, prestamosActivos, 
				sucursalAfiliada == null ? "No afiliado" : sucursalAfiliada.getNombre());
	}

	
	
	
	

}
