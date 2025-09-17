/**
 * La clase Sucursal representa una sede de la biblioteca con su propio
 * inventario de libros y una lista de usuarios afiliados.
 *
 */
package gestion;

import java.util.ArrayList;
import java.util.Objects;

public class Sucursal {

	private String nombre;
	private String direccion;
	private String codigo;
	private ArrayList<Libro> coleccion;
	private ArrayList<Usuario> usuariosAfiliados;

	/**
	 * Constructor principal de la clase Sucursal.
	 * Inicializa una nueva sucursal con todos sus atributos, incluyendo
	 * la inicialización de las listas de libros y usuarios afiliados.
	 *
	 * @param nombre El nombre de la sucursal.
	 * @param direccion La dirección física de la sucursal.
	 * @param codigo El código único que identifica a la sucursal.
	 */
	public Sucursal(String nombre, String direccion, String codigo) {
		this.nombre = nombre;
		this.direccion = direccion;
		this.codigo = codigo;
		this.coleccion = new ArrayList<>();
		this.usuariosAfiliados = new ArrayList<>();
	}

	/**
	 * Constructor para crear una sucursal con un nombre y un código,
	 * asumiendo que la dirección será nula al inicio.
	 *
	 * @param nombre El nombre de la sucursal.
	 * @param codigo El código único de la sucursal.
	 */
	public Sucursal(String nombre, String codigo) {
		this(nombre, null, codigo); // Llama al constructor principal
	}

	/**
	 * Constructor para crear una sucursal con un nombre, dirección, código
	 * y una colección inicial de libros.
	 *
	 * @param nombre El nombre de la sucursal.
	 * @param direccion La dirección física de la sucursal.
	 * @param codigo El código único de la sucursal.
	 * @param coleccionInicial Una lista de libros para inicializar la colección.
	 */
	public Sucursal(String nombre, String direccion, String codigo, ArrayList<Libro> coleccionInicial) {
		this.nombre = nombre;
		this.direccion = direccion;
		this.codigo = codigo;
		this.coleccion = new ArrayList<>();
		if (coleccionInicial != null) {
			this.coleccion.addAll(coleccionInicial);
		}
		this.usuariosAfiliados = new ArrayList<>();
		
	}
	
	// El resto de los métodos se mantienen igual, ya que su lógica es funcional
	// para el propósito de manejar excepciones en el main.
	// Solo les he agregado la documentación Javadoc.

	/**
	 * Muestra por consola el inventario de libros de la sucursal.
	 */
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

	/**
	 * Verifica si la sucursal tiene un libro específico en su colección.
	 *
	 * @param libro El libro a buscar.
	 * @return true si el libro está en la colección, false de lo contrario.
	 */
	public boolean tieneLibroEnColeccion(Libro libro) {
		if (coleccion == null || coleccion.isEmpty()) {
			return false;
		}
		return coleccion.contains(libro);
	}

	/**
	 * Verifica si un libro específico está disponible para préstamo en esta sucursal.
	 *
	 * @param libroBuscado El libro a verificar.
	 * @return true si el libro está disponible, false de lo contrario.
	 */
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
	 * Obtiene el nombre de la sucursal.
	 *
	 * @return El nombre de la sucursal.
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Obtiene la dirección de la sucursal.
	 *
	 * @return La dirección de la sucursal.
	 */
	public String getDireccion() {
		return direccion;
	}

	/**
	 * Establece la dirección de la sucursal.
	 *
	 * @param direccion La nueva dirección.
	 */
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	/**
	 * Obtiene el código único de la sucursal.
	 *
	 * @return El código de la sucursal.
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Establece el código único de la sucursal.
	 *
	 * @param codigo El nuevo código.
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	/**
	 * Obtiene la colección de libros de la sucursal.
	 *
	 * @return La lista de libros en la colección.
	 */
	public ArrayList<Libro> getColeccion() {
		return coleccion;
	}

	/**
	 * Agrega un libro a la colección de la sucursal.
	 *
	 * @param libro El libro a agregar.
	 * @throws IllegalArgumentException si el libro es nulo o ya existe.
	 */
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

	/**
	 * Elimina un libro de la colección de la sucursal.
	 *
	 * @param libro El libro a eliminar.
	 * @throws IllegalArgumentException si el libro es nulo, no existe o está prestado.
	 */
	public void eliminarLibro(Libro libro) {
		if (libro == null) {
			throw new IllegalArgumentException("No se puede eliminar un libro nulo.");
		}
		if (!coleccion.contains(libro)) {
			throw new IllegalArgumentException("No se puede eliminar. El libro seleccionado no existe en esta sucursal.");
		}
		if (!libro.isDisponible()) {
			throw new IllegalArgumentException("No se puede eliminar. El libro seleccionado se encuentra prestado.");
		}
		this.coleccion.remove(libro);
		libro.setSucursal(null);
	}

	/**
	 * Afilia un usuario a esta sucursal.
	 *
	 * @param usuario El usuario a afiliar.
	 * @throws IllegalArgumentException si el usuario es nulo, ya está afiliado a esta
	 * sucursal o a otra.
	 */
	public void afiliarUsuario(Usuario usuario) {
		if (usuario == null) {
			throw new IllegalArgumentException("No se puede afiliar un usuario que no existe. Favor crear usuario primero.");
		}
		if (usuariosAfiliados.contains(usuario)) {
			throw new IllegalArgumentException("El usuario seleccionado ya se encuentra afiliado a esta sucursal.");
		}
		if (usuario.getSucursalAfiliada() != null) {
			throw new IllegalArgumentException("Error!. El usuario seleccionado se encuentra afiliado a otra sucursal.");
		}
		if (this.usuariosAfiliados == null) {
	        this.usuariosAfiliados = new ArrayList<>();
	    }
		this.usuariosAfiliados.add(usuario);
		usuario.setSucursalAfiliada(this);
	}

	/**
	 * Busca un libro en la colección por su título (ignorando mayúsculas y minúsculas).
	 *
	 * @param tituloBuscado El título del libro a buscar.
	 * @return El libro encontrado.
	 * @throws IllegalArgumentException si la colección está vacía o el libro no se encuentra.
	 */
	public Libro buscarLibroPorTitulo(String tituloBuscado) {
		if (coleccion == null || coleccion.isEmpty()) {
			throw new IllegalArgumentException("La colección está vacía o no existe.");
		}
		for (Libro libro : coleccion) {
			if (libro.getTitulo().equalsIgnoreCase(tituloBuscado)) {
				return libro;
			}
		}
		throw new IllegalArgumentException("El libro no se encuentra en la colección.");
	}

	/**
	 * Busca un libro en la colección por su autor (ignorando mayúsculas y minúsculas).
	 *
	 * @param autorBuscado El nombre del autor a buscar.
	 * @return El libro encontrado.
	 * @throws IllegalArgumentException si la colección está vacía o el libro no se encuentra.
	 */
	public Libro buscarLibroPorAutor(String autorBuscado) {
		if (coleccion == null || coleccion.isEmpty()) {
			throw new IllegalArgumentException("La colección está vacía o no existe.");
		}
		for (Libro libro : coleccion) {
			if (libro.getAutor().equalsIgnoreCase(autorBuscado)) {
				return libro;
			}
		}
		throw new IllegalArgumentException("El libro no se encuentra en la colección.");
	}

	/**
	 * Busca un libro en la colección por su ISBN (ignorando mayúsculas y minúsculas).
	 *
	 * @param isbnBuscado El ISBN del libro a buscar.
	 * @return El libro encontrado.
	 * @throws IllegalArgumentException si la colección está vacía o el libro no se encuentra.
	 */
	public Libro buscarLibroPorIsbn(String isbnBuscado) {
		if (coleccion == null || coleccion.isEmpty()) {
			throw new IllegalArgumentException("La colección está vacía o no existe.");
		}
		for (Libro libro : coleccion) {
			if (libro.getIsbn().equalsIgnoreCase(isbnBuscado)) {
				return libro;
			}
		}
		throw new IllegalArgumentException("El libro no se encuentra en la colección.");
	}

	/**
	 * Obtiene la lista de usuarios afiliados a la sucursal.
	 *
	 * @return La lista de usuarios afiliados.
	 */
	public ArrayList<Usuario> getUsuariosAfiliados() {
		return usuariosAfiliados;
	}

	/**
	 * Establece la lista de usuarios afiliados.
	 *
	 * @param usuariosAfiliados La nueva lista de usuarios afiliados.
	 */
	public void setUsuariosAfiliados(ArrayList<Usuario> usuariosAfiliados) {
		this.usuariosAfiliados = usuariosAfiliados;
	}

	/**
	 * Establece la colección de libros de la sucursal.
	 *
	 * @param coleccion La nueva colección de libros.
	 */
	public void setColeccion(ArrayList<Libro> coleccion) {
		this.coleccion = coleccion;
	}

	/**
	 * Compara si dos objetos Sucursal son iguales basándose en su código.
	 *
	 * @param o El objeto a comparar.
	 * @return true si los códigos son iguales, false de lo contrario.
	 */
	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null || getClass() != o.getClass())
			return false;
		Sucursal sucursal = (Sucursal) o;
		return Objects.equals(codigo, sucursal.codigo);
	}

	/**
	 * Genera un valor de código hash basado en el código de la sucursal.
	 *
	 * @return El código hash.
	 */
	@Override
	public int hashCode() {
		return Objects.hash(codigo);
	}

	/**
	 * Retorna una representación en cadena de la sucursal.
	 *
	 * @return Un String que describe a la sucursal.
	 */
	@Override
	public String toString() {
		return String.format(
				"Sucursal: %s (Código: %s, Dirección: %s, Libros: %d, Usuarios Afiliados: %d)",
				nombre, codigo, direccion, coleccion.size(), usuariosAfiliados.size());
	}
}