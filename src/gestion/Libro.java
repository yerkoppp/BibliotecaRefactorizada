/**
* @author Yerko Osorio
* @version 1.5
*/
package gestion;

import java.util.Objects;
/**
 * La clase Libro representa un ejemplar en la colección de la biblioteca.
 * Contiene información detallada sobre el libro (título, autor, ISBN, etc.)
 * y su estado de disponibilidad para el préstamo.
 */
public class Libro {

	/**
	 * El título completo del libro.
	 */
	private String titulo;

	/**
	 * El nombre del autor o autores principales del libro.
	 */
	private String autor;

	/**
	 * El ISBN (International Standard Book Number), que sirve como identificador único.
	 */
	private String isbn;

	/**
	 * El año de publicación del libro.
	 */
	private int anio;

	/**
	 * La categoría temática a la que pertenece el libro.
	 */
	private String genero;

	/**
	 * La sucursal específica de la biblioteca a la que está asignado físicamente el libro.
	 */
	private Sucursal sucursal; // Asumo que existe una clase Sucursal

	/**
	 * Estado que indica si el libro está disponible (`true`) para ser prestado o no (`false`).
	 */
	private boolean disponible;
	
	/**
	 * Constructor principal para la clase Libro.
	 * Inicializa un nuevo libro con todos sus atributos esenciales.
	 * Por defecto, el libro se establece como disponible (`true`).
	 *
	 * @param titulo El título del libro.
	 * @param autor El autor del libro.
	 * @param isbn El ISBN único del libro (identificador principal).
	 * @param anio El año de publicación del libro.
	 * @param genero El género o categoría temática del libro.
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
	 * Constructor para crear un libro con datos básicos (título, autor, ISBN).
	 * Los valores por defecto utilizados son:
	 * <ul>
	 * <li>Año: 0</li>
	 * <li>Género: "Sin especificar"</li>
	 * </ul>
	 *
	 * @param titulo El título del libro.
	 * @param autor El autor del libro.
	 * @param isbn El ISBN único del libro.
	 */
    public Libro(String titulo, String autor, String isbn) {
        this(titulo, autor, isbn, 0, "Sin especificar"); // Llama al constructor principal
    }
    
    /**
     * Constructor para crear un libro sin especificar el año de publicación.
     * El valor por defecto para el año es **0**.
     *
     * @param titulo El título del libro.
     * @param autor El autor del libro.
     * @param isbn El ISBN único del libro.
     * @param genero El género o categoría temática del libro.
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
	 * Obtiene el ISBN del libro (identificador único).
	 * @return El ISBN del libro.
	 */
	public String getIsbn() {
		return isbn;
	}

	/**
	 * Establece el ISBN del libro (identificador único).
	 * **Nota**: Cambiar el ISBN puede afectar el método `equals` y `hashCode`.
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
	 * Obtiene el género o categoría temática del libro.
	 * @return El género del libro.
	 */
	public String getGenero() {
		return genero;
	}

	/**
	 * Establece el género o categoría temática del libro.
	 * @param genero El nuevo género.
	 */
	public void setGenero(String genero) {
		this.genero = genero;
	}

	/**
	 * Obtiene la sucursal a la que pertenece el libro (su ubicación física).
	 * @return La sucursal o `null` si aún no está asignado a ninguna.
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