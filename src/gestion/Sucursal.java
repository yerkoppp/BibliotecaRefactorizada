/**
 *@author Yerko Osorio
 * @version 1.5
 */
package gestion;

import java.util.ArrayList;
import java.util.Objects;
/**
 * La clase Sucursal representa una sede física de la biblioteca.
 * Cada sucursal administra su propio inventario de libros (colección)
 * y mantiene un registro de los usuarios afiliados a esa sede.
 * La identidad de la sucursal se define por su código único.
 *
 */
public class Sucursal {

	/**
	 * El nombre descriptivo y público de la sucursal (ej. "Sucursal Central").
	 */
	private String nombre;

	/**
	 * La dirección física completa de la ubicación de la sucursal.
	 */
	private String direccion;

	/**
	 * El código único alfanumérico que identifica a la sucursal.
	 * Utilizado para los métodos {@code equals} y {@code hashCode}.
	 */
	private String codigo;

	/**
	 * Una lista de objetos {@code Libro} que componen el inventario de la sucursal.
	 */
	private ArrayList<Libro> coleccion;

	/**
	 * Una lista de objetos {@code Usuario} que están registrados y afiliados a esta sucursal.
	 */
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
	 * Constructor para crear una sucursal con una colección inicial de libros.
	 * Si la {@code coleccionInicial} no es nula, sus elementos se copian a la colección
	 * interna de la sucursal.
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
	
	
	/**
	 * Muestra por consola el inventario detallado de libros de la sucursal.
	 * Si la colección está vacía o es nula, imprime un mensaje indicándolo.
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
	 * Verifica si la sucursal tiene un libro específico en su colección,
	 * utilizando el método {@code equals} de la clase {@code Libro} (basado en ISBN).
	 *
	 * @param libro El libro a buscar.
	 * @return {@code true} si el libro está en la colección, {@code false} de lo contrario.
	 */
	public boolean tieneLibroEnColeccion(Libro libro) {
		if (coleccion == null || coleccion.isEmpty()) {
			return false;
		}
		return coleccion.contains(libro);
	}

	/**
	 * Verifica si un ejemplar específico de libro (basado en ISBN) está en la colección
	 * de esta sucursal y, además, si su estado es disponible para préstamo.
	 *
	 * @param libroBuscado El libro a verificar.
	 * @return {@code true} si el libro está disponible, {@code false} de lo contrario.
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
	 * Obtiene el nombre descriptivo de la sucursal.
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
	 * **Nota**: Cambiar el código afectará la identidad de la sucursal en el método {@code equals} y colecciones basadas en {@code hashCode}.
	 *
	 * @param codigo El nuevo código.
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	/**
	 * Obtiene la colección completa de libros de la sucursal.
	 *
	 * @return La lista de libros en la colección.
	 */
	public ArrayList<Libro> getColeccion() {
		return coleccion;
	}

	/**
	 * Agrega un libro a la colección de la sucursal y lo asigna a esta sucursal.
	 *
	 * @param libro El libro a agregar.
	 * @throws IllegalArgumentException si el libro es {@code null} o si un libro con el mismo ISBN ya existe en la colección.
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
	 * Elimina un libro de la colección de la sucursal y desasigna la sucursal del libro.
	 *
	 * @param libro El libro a eliminar.
	 * @throws IllegalArgumentException si el libro es {@code null}, no existe en la colección o si no está disponible (está prestado).
	 */
	public void eliminarLibro(Libro libro) {
		if (libro == null) {
			throw new IllegalArgumentException("No se puede eliminar un libro nulo.");
		}
		if (!coleccion.contains(libro)) {
			throw new IllegalArgumentException("No se puede eliminar. El libro seleccionado no existe en esta sucursal.");
		}
		Libro libroExistente = coleccion.get(coleccion.indexOf(libro));
		if (!libroExistente.isDisponible()) {
			throw new IllegalArgumentException("No se puede eliminar. El libro seleccionado se encuentra prestado.");
		}
		this.coleccion.remove(libro);
		libro.setSucursal(null);
	}

	/**
	 * Afilia un usuario a esta sucursal.
	 *
	 * @param usuario El usuario a afiliar.
	 * @throws IllegalArgumentException si el usuario es {@code null}, ya está afiliado a esta sucursal, o ya está afiliado a otra sucursal.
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
	 * Busca y retorna el primer libro en la colección que coincida con el título dado.
	 * La búsqueda es insensible a mayúsculas y minúsculas.
	 *
	 * @param tituloBuscado El título del libro a buscar.
	 * @return El objeto {@code Libro} encontrado.
	 * @throws IllegalArgumentException si la colección está vacía o el libro con ese título no se encuentra.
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
	 * Busca y retorna el primer libro en la colección cuyo autor coincida con el nombre dado.
	 * La búsqueda es insensible a mayúsculas y minúsculas.
	 *
	 * @param autorBuscado El nombre del autor a buscar.
	 * @return El objeto {@code Libro} encontrado.
	 * @throws IllegalArgumentException si la colección está vacía o el libro con ese autor no se encuentra.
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
	 * Busca y retorna el libro en la colección que coincida con el ISBN dado.
	 * La búsqueda es insensible a mayúsculas y minúsculas.
	 *
	 * @param isbnBuscado El ISBN del libro a buscar.
	 * @return El objeto {@code Libro} encontrado.
	 * @throws IllegalArgumentException si la colección está vacía o el libro con ese ISBN no se encuentra.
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
	 * Compara si dos objetos {@code Sucursal} son iguales basándose únicamente en su **código**.
	 * Este método es fundamental para el correcto funcionamiento en colecciones (ej. {@code HashMap}).
	 *
	 * @param o El objeto a comparar.
	 * @return {@code true} si los códigos son iguales, {@code false} de lo contrario.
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
	 * Retorna una representación en cadena concisa de la sucursal,
	 * incluyendo el número de libros y usuarios afiliados.
	 *
	 * @return Un {@code String} que describe a la sucursal.
	 */
	@Override
	public String toString() {
		return String.format(
				"Sucursal: %s (Código: %s, Dirección: %s, Libros: %d, Usuarios Afiliados: %d)",
				nombre, codigo, direccion, coleccion.size(), usuariosAfiliados.size());
	}
}