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
	private ArrayList<Prestamo> prestamosActivos;

	/**
	 * 
	 */
	public Sucursal() {
		this.coleccion = new ArrayList<>();
		this.usuariosAfiliados = new ArrayList<Usuario>();
		this.prestamosActivos = new ArrayList<Prestamo>();
	}
	
	public Sucursal(String nombre, String codigo) {
		this.nombre = nombre;
		this.codigo = codigo;
	    this.coleccion = new ArrayList<>();
		this.usuariosAfiliados = new ArrayList<Usuario>();
		this.prestamosActivos = new ArrayList<Prestamo>();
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
		this.prestamosActivos = new ArrayList<Prestamo>();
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

	public boolean prestarLibro(Usuario usuario, Libro libro) {

		if (libro == null || usuario == null) {
			throw new IllegalArgumentException("EL libro o cliente no existen");
		}

		Prestamo prestamo = new Prestamo();
		prestamo.setSucursal(this);

		if (!usuariosAfiliados.contains(usuario)) {
			throw new IllegalArgumentException("El cliente no se encuentra afiliado a la sucursal.");
		}
		
		if (!coleccion.contains(libro)) { 
			throw new IllegalArgumentException("El libro no está disponible en la colección de esta sucursal.");
		}
		
		Libro libroEnColeccion = null;
		for (Libro l : coleccion) {
			if (l.equals(libro)) { // Usa el método equals para encontrar el libro por ISBN
				libroEnColeccion = l;
				break;
			}
		}
		
		if (libroEnColeccion == null) {
			throw new IllegalArgumentException("Error interno: Libro encontrado en colección pero no accesible.");
		}
		
		if (!estaLibroDisponibleEnSucursal(libro)) {
			throw new IllegalArgumentException("El libro no está en disponible en la sucursal.");
		}
		
		if (!libro.isDisponible()) {
			throw new IllegalArgumentException("El libro no se encuentra disponible.");
		}
					if (usuario.getPrestamosActivos() == Usuario.PRESTAMOS_MAXIMO) {
						throw new IllegalArgumentException("Cliente excede el máximo de libros prestados");
					} else {
						usuario.getLibrosPrestados().add(libro);
						prestamo.setLibroPrestado(libro);
						libro.setDisponible(false);
						prestamo.setUsuario(usuario);
						usuario.setPrestamosActivos(usuario.getPrestamosActivos() + 1);
						prestamosActivos.add(prestamo);
						return true;
					}

	}

	public boolean devolverLibro(Usuario usuario, Libro libro) {
		if (libro == null || usuario == null) {
			throw new IllegalArgumentException("El libro o cliente no existen.");
		}

		Prestamo prestamoEncontrado = null;
		for (Prestamo prestamo : prestamosActivos) {

			if (prestamo.getLibroPrestado().equals(libro) && prestamo.getUsuario().equals(usuario)) {
				prestamoEncontrado = prestamo;
				break;
			}
		}

		if (prestamoEncontrado == null) {
			throw new IllegalArgumentException(
					"El libro no se registra como prestado a este usuario en esta sucursal.");
		}

		// Obtener la instancia real del libro de la colección de la sucursal para
		// actualizar su estado
		Libro libroEnColeccion = null;
		for (Libro l : coleccion) {
			if (l.equals(libro)) { // Encontrar la instancia del libro por su ISBN
				libroEnColeccion = l;
				break;
			}
		}
		
		if (libroEnColeccion == null) {
			// Esto indicaría un error grave en la gestión de la colección, el libro no debería haber desaparecido
			throw new IllegalArgumentException("Error interno: El libro prestado no se encuentra en la colección de la sucursal.");
		}
		
		if (libroEnColeccion.isDisponible()) {
			throw new IllegalArgumentException("El libro ya se encuentra disponible. No se puede devolver.");
		}
		if (!usuario.getLibrosPrestados().contains(libro)) {
			throw new IllegalArgumentException("Usuario no registra este libro como prestado.");
		}

		usuario.getLibrosPrestados().remove(libro);
		usuario.setPrestamosActivos(usuario.getPrestamosActivos() - 1);
		libro.setDisponible(true);
		prestamosActivos.remove(prestamoEncontrado);
		return true;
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

	/**
	 * @return the prestamosActivos
	 */
	public ArrayList<Prestamo> getPrestamosActivos() {
		return prestamosActivos;
	}

	/**
	 * @param prestamosActivos the prestamosActivos to set
	 */
	public void setPrestamosActivos(ArrayList<Prestamo> prestamosActivos) {
		this.prestamosActivos = prestamosActivos;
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

		usuariosAfiliados.add(usuario);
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
				"Sucursal: %s (Código: %s, Dirección: %s, Libros: %d, Usuarios Afiliados: %d, Préstamos Activos: %d)",
				nombre, codigo, direccion, coleccion.size(), usuariosAfiliados.size(), prestamosActivos.size());
	}

}
