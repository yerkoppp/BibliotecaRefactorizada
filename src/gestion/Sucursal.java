/**
 * 
 */
package gestion;

import java.util.ArrayList;
import java.util.Objects;

/**
 * 
 */
public class Sucursal {

	private String nombre;
	private String direccion;
	private String codigo;
	private ArrayList<Libro> coleccion;
	private ArrayList<Usuario> usuariosAfiliados;

	/**
	 * 
	 */
	public Sucursal() {
		this.coleccion = new ArrayList<>();
		this.usuariosAfiliados = new ArrayList<Usuario>();
	}
	
	public Sucursal(String nombre, String codigo) {
		this.nombre = nombre;
		this.codigo = codigo;
	    this.coleccion = new ArrayList<>();
		this.usuariosAfiliados = new ArrayList<Usuario>();
	}
	
	public Sucursal(String nombre, String direccion, String codigo) {
		this.nombre = nombre;
		this.direccion = direccion;
		this.codigo = codigo;
	    this.coleccion = new ArrayList<>();
		this.usuariosAfiliados = new ArrayList<Usuario>();
	}

	/**
	 * @param nombre
	 * @param direccion
	 * @param codigo
	 * @param coleccion
	 */
	public Sucursal(String nombre, String direccion, String codigo, ArrayList<Libro> coleccionInicial) {

		this.nombre = nombre;
		this.direccion = direccion;
		this.codigo = codigo;
		this.coleccion = new ArrayList<>(); // Inicializar la propia colección
		if (coleccionInicial != null) {
			this.coleccion.addAll(coleccionInicial); // Copiar los libros
		}
		this.usuariosAfiliados = new ArrayList<Usuario>();
		
	}

	public void mostrarInventarioLibros() {
		if (coleccion == null || coleccion.isEmpty()) {
			System.out.println("No hay libros en el inventario de esta sucursal.");
		} else {
			System.out.println("Inventario de libros en " + this.nombre + ":");
			for (Libro libro : coleccion) {
				System.out.println("- Título: " + libro.getTitulo() + ", Autor: " + libro.getAutor() + ", ISBN: "
						+ libro.getIsbn() + ", Disponible: " + libro.isDisponible());

			}
		}
	}

	public boolean tieneLibroEnColeccion(Libro libro) {
		if (coleccion == null || coleccion.isEmpty()) {
			return false;
		}
		return coleccion.contains(libro);
	}

	public boolean estaLibroDisponibleEnSucursal(Libro libroBuscado) {
		if (coleccion == null || coleccion.isEmpty()) {
			return false;
		}
		for (Libro libro : coleccion) {
			if (libro.equals(libroBuscado) && libro.isDisponible()) {
				return true;
			}
		}
		return false;
	}


	/**
	 * @return the nombre
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * @return the direccion
	 */
	public String getDireccion() {
		return direccion;
	}

	/**
	 * @param direccion the direccion to set
	 */
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	/**
	 * @return the codigo
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * @param codigo the codigo to set
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	/**
	 * @return the coleccion
	 */
	public ArrayList<Libro> getColeccion() {
		return coleccion;
	}



	public void agregarLibro(Libro libro) {

		if (libro == null) {
			throw new IllegalArgumentException("No se puede agregar un libro nulo.");
		}
		if (coleccion.contains(libro)) {
			throw new IllegalArgumentException("El libro con ISBN " + libro.getIsbn() + " ya existe en esta sucursal.");
		}

		this.coleccion.add(libro);
		libro.setSucursal(this);

	}

	public void eliminarLibro(Libro libro) {
		if (libro == null) {
			throw new IllegalArgumentException("No se puede eliminar un libro nulo.");
		}
		if (!coleccion.contains(libro)) {
			throw new IllegalArgumentException(
					"No se puede eliminar. El libro seleccionado no existe en esta sucursal.");
		}
		if (!libro.isDisponible()) {
			throw new IllegalArgumentException("No se puede eliminar. El libro seleccionado se encuentra prestado.");
		}

		this.coleccion.remove(libro);
		libro.setSucursal(null);
	}

	public void afiliarUsuario(Usuario usuario) {
		if (usuario == null) {
			throw new IllegalArgumentException(
					"No se puede afiliar un usuario que no existe. Favor crear usuario primero.");
		}
		if (usuariosAfiliados.contains(usuario)) {
			throw new IllegalArgumentException("El usuario seleccionado ya se encuentra afiliado a esta sucursal.");
		}
		if (usuario.getSucursalAfiliada() != null) {
			throw new IllegalArgumentException(
					"Error!. El usuario seleccionado se encuentra afiliado a otra sucursal.");
		}
		if (this.usuariosAfiliados == null) {
	        this.usuariosAfiliados = new ArrayList<>();
	    }

		this.usuariosAfiliados.add(usuario);
		usuario.setSucursalAfiliada(this);
	}

	public Libro buscarLibroPorTitulo(String tituloBuscado) {

		if (coleccion == null || coleccion.isEmpty()) {
			throw new IllegalArgumentException("La colección está vacía o no existe.");
		} else {
			for (Libro libro : coleccion) {
				if (libro.getTitulo().equalsIgnoreCase(tituloBuscado)) {
					return libro;
				}
			}
		}

		throw new IllegalArgumentException("El libro no se encuentra en la colección.");
	}

	public Libro buscarLibroPorAutor(String autorBuscado) {

		if (coleccion == null || coleccion.isEmpty()) {
			throw new IllegalArgumentException("La colección está vacía o no existe.");
		} else {
			for (Libro libro : coleccion) {
				if (libro.getAutor().equalsIgnoreCase(autorBuscado)) {
					return libro;
				}
			}
		}
		throw new IllegalArgumentException("El libro no se encuentra en la colección.");
	}

	public Libro buscarLibroPorIsbn(String isbnBuscado) {

		if (coleccion == null || coleccion.isEmpty()) {
			throw new IllegalArgumentException("La colección está vacía o no existe.");
		} else {
			for (Libro libro : coleccion) {
				if (libro.getIsbn().equalsIgnoreCase(isbnBuscado)) {
					return libro;
				}
			}
		}
		throw new IllegalArgumentException("El libro no se encuentra en la colección.");
	}
	

	/**
	 * @return the usuariosAfiliados
	 */
	public ArrayList<Usuario> getUsuariosAfiliados() {
		return usuariosAfiliados;
	}

	/**
	 * @param usuariosAfiliados the usuariosAfiliados to set
	 */
	public void setUsuariosAfiliados(ArrayList<Usuario> usuariosAfiliados) {
		this.usuariosAfiliados = usuariosAfiliados;
	}

	/**
	 * @param coleccion the coleccion to set
	 */
	public void setColeccion(ArrayList<Libro> coleccion) {
		this.coleccion = coleccion;
	}

	// --- Implementación de equals() y hashCode() para Sucursal ---
	// Dos sucursales son iguales si tienen el mismo código (o quizás nombre)
	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null || getClass() != o.getClass())
			return false;
		Sucursal sucursal = (Sucursal) o;
		return Objects.equals(codigo, sucursal.codigo); // Se asume que el código es único
	}

	@Override
	public int hashCode() {
		return Objects.hash(codigo);
	}

	@Override
	public String toString() {
		return String.format(
				"Sucursal: %s (Código: %s, Dirección: %s, Libros: %d, Usuarios Afiliados: %d)",
				nombre, codigo, direccion, coleccion.size(), usuariosAfiliados.size());
	}

}
