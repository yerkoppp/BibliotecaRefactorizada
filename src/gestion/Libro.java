/**
 * La clase Libro representa un ejemplar en la colección de la biblioteca.
 * Contiene información detallada sobre el libro y su estado de disponibilidad.
 */
package gestion;

import java.util.Objects;

public class Libro {

	private String titulo;
	private String autor;
	private String isbn;
	private int anio;
	private String genero;
	private Sucursal sucursal;
	private boolean disponible;
	
	/**
	 * Constructor principal para la clase Libro.
	 * Inicializa un nuevo libro con todos sus atributos.
	 *
	 * @param titulo El título del libro.
	 * @param autor El autor del libro.
	 * @param isbn El ISBN único del libro.
	 * @param anio El año de publicación del libro.
	 * @param genero El género del libro.
	 */
	public Libro(String titulo, String autor, String isbn, int anio, String genero) {
		this.titulo = titulo;
		this.autor = autor;
		this.isbn = isbn;
		this.anio = anio;
		this.genero = genero;
		this.disponible = true; // Un libro se inicializa como disponible
	}
	
	/**
	 * Constructor para crear un libro con datos básicos.
	 * Los valores por defecto para año y género son 0 y "Sin especificar".
	 *
	 * @param titulo El título del libro.
	 * @param autor El autor del libro.
	 * @param isbn El ISBN único del libro.
	 */
    public Libro(String titulo, String autor, String isbn) {
        this(titulo, autor, isbn, 0, "Sin especificar"); // Llama al constructor principal
    }
    
    /**
     * Constructor para crear un libro sin especificar el año.
     *
     * @param titulo El título del libro.
     * @param autor El autor del libro.
     * @param isbn El ISBN único del libro.
     * @param genero El género del libro.
     */
    public Libro(String titulo, String autor, String isbn, String genero) {
        this(titulo, autor, isbn, 0, genero); // Llama al constructor principal
    }
	
	// --- Métodos de acceso (Getters y Setters) con Javadoc ---

	/**
	 * Obtiene el título del libro.
	 * @return El título del libro.
	 */
	public String getTitulo() {
		return titulo;
	}

	/**
	 * Establece el título del libro.
	 * @param titulo El nuevo título.
	 */
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	/**
	 * Obtiene el autor del libro.
	 * @return El autor del libro.
	 */
	public String getAutor() {
		return autor;
	}

	/**
	 * Establece el autor del libro.
	 * @param autor El nuevo autor.
	 */
	public void setAutor(String autor) {
		this.autor = autor;
	}

	/**
	 * Obtiene el ISBN del libro.
	 * @return El ISBN del libro.
	 */
	public String getIsbn() {
		return isbn;
	}

	/**
	 * Establece el ISBN del libro.
	 * @param isbn El nuevo ISBN.
	 */
	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}

	/**
	 * Obtiene el año de publicación del libro.
	 * @return El año de publicación.
	 */
	public int getAnio() {
		return anio;
	}

	/**
	 * Establece el año de publicación del libro.
	 * @param anio El nuevo año de publicación.
	 */
	public void setAnio(int anio) {
		this.anio = anio;
	}

	/**
	 * Obtiene el género del libro.
	 * @return El género del libro.
	 */
	public String getGenero() {
		return genero;
	}

	/**
	 * Establece el género del libro.
	 * @param genero El nuevo género.
	 */
	public void setGenero(String genero) {
		this.genero = genero;
	}

	/**
	 * Obtiene la sucursal a la que pertenece el libro.
	 * @return La sucursal o null si no está asignado.
	 */
	public Sucursal getSucursal() {
		return sucursal;
	}

	/**
	 * Establece la sucursal a la que pertenece el libro.
	 * @param sucursal La sucursal.
	 */
	public void setSucursal(Sucursal sucursal) {
		this.sucursal = sucursal;
	}

	/**
	 * Verifica si el libro está disponible para préstamo.
	 * @return true si el libro está disponible, false de lo contrario.
	 */
	public boolean isDisponible() {
		return disponible;
	}

	/**
	 * Establece el estado de disponibilidad del libro.
	 * @param disponible El nuevo estado de disponibilidad.
	 */
	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}

	/**
	 * Compara si este objeto Libro es igual a otro.
	 * La igualdad se basa en el ISBN.
	 * @param obj El objeto a comparar.
	 * @return true si los libros tienen el mismo ISBN, false de lo contrario.
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		Libro otroLibro = (Libro) obj;
		return Objects.equals(this.isbn, otroLibro.isbn);
	}

	/**
	 * Genera un código hash basado en el ISBN del libro.
	 * @return El código hash.
	 */
	@Override
	public int hashCode() {
		return Objects.hash(isbn);
	}
	
	/**
	 * Retorna una representación en cadena de la información del libro.
	 * @return Una cadena formateada con los detalles del libro.
	 */
	@Override
	public String toString() {
		return String.format("Título: %s, Autor: %s, ISBN: %s, Año: %d, "
				+ "Género: %s, Sucursal: %s, Disponible: %s",
				this.titulo, this.autor, this.isbn, this.anio, this.genero,
				this.sucursal == null ? "No asignada" : this.sucursal.getNombre(),
				this.disponible ? "Sí" : "No");
	}
}