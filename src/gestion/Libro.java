/**
 * 
 */
package gestion;

import java.util.Objects;

/**
 * 
 */
public class Libro {

	private String titulo;
	private String autor;
	private String isbn;
	private int anio;
	private String genero;
	private Sucursal sucursal;
	private boolean disponible;
	
	/**
	 * 
	 */
	public Libro() {
		this.disponible = true;
	}
	
	// Constructor con datos básicos
    public Libro(String titulo, String autor, String isbn) {
        this(titulo, autor, isbn, 0, "Sin especificar");
    }
    
    // Constructor sin año
    public Libro(String titulo, String autor, String isbn, String genero) {
        this(titulo, autor, isbn, 0, genero);
    }

	/**
	 * @param titulo
	 * @param autor
	 * @param isbn
	 * @param anio
	 * @param genero
	 * @param estaDisponible
	 */
	public Libro(String titulo, String autor, String isbn, int anio, String genero) {
		super();
		this.titulo = titulo;
		this.autor = autor;
		this.isbn = isbn;
		this.anio = anio;
		this.genero = genero;
		this.disponible = true;
	}
	
	
	/**
	 * @return el título del libro.
	 */
	public String getTitulo() {
		return titulo;
	}

	/**
	 * @param titulo the titulo to set
	 */
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	/**
	 * @return el autor del libro.
	 */
	public String getAutor() {
		return autor;
	}

	/**
	 * @param autor the autor to set
	 */
	public void setAutor(String autor) {
		this.autor = autor;
	}

	/**
	 * @return the isbn
	 */
	public String getIsbn() {
		return isbn;
	}

	/**
	 * @param isbn the isbn to set
	 */
	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}

	/**
	 * @return the anio
	 */
	public int getAnio() {
		return anio;
	}

	/**
	 * @param anio the anio to set
	 */
	public void setAnio(int anio) {
		this.anio = anio;
	}

	/**
	 * @return the genero
	 */
	public String getGenero() {
		return genero;
	}

	/**
	 * @param genero the genero to set
	 */
	public void setGenero(String genero) {
		this.genero = genero;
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
	 * @return true si el libro está disponible, false en caso contrario.
	 */
	public boolean isDisponible() {
		return disponible;
	}

	/**
	 * @param estaDisponible the estaDisponible to set
	 */
	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}

	/**
	 * Compara este objeto Libro con el objeto especificado para verificar si son iguales.
	 * Dos libros se consideran iguales si tienen el mismo ISBN.
	 *
	 * @param obj el objeto con el que comparar.
	 * @return true si los objetos son iguales, false en caso contrario.
	 */
	@Override
	public boolean equals(Object obj) {
		// 1. Verificación de identidad: Si es el mismo objeto en memoria, son iguales.
		if (this == obj) {
			return true;
		}
		// 2. Verificación de tipo nulo y tipo de clase: Si el objeto es null o no es de la misma clase, no son iguales.
		//    getClass() es más estricto (misma clase exacta), instanceof es más flexible (misma clase o subclase).
		//    Para entidades de negocio como Libro, getClass() suele ser preferible.
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		// 3. Casteo: El objeto es del mismo tipo, se puede castear.
		Libro otroLibro = (Libro) obj;
		// 4. Comparación de atributos clave: Dos libros son iguales si sus ISBNs son iguales.
		//    Usamos Objects.equals() para manejar posibles valores null en el ISBN de forma segura.
		return Objects.equals(this.isbn, otroLibro.isbn);
	}

	/**
	 * Retorna un valor de código hash para el objeto.
	 * Este método es compatible con equals(); dos objetos que son iguales según
	 * el método equals() deben tener el mismo valor de código hash.
	 *
	 * @return un valor de código hash para este objeto.
	 */
	@Override
	public int hashCode() {
		// Genera el código hash basándose en el mismo atributo que se usa para equals (ISBN).
		return Objects.hash(isbn);
	}
	
	@Override
	public String toString() {
		return String.format("Título: %s, Autor: %s, ISBN: %s, Año: %d, "
				+ "Género: %s, Sucursal: %s, Disponible: %s%n",
				this.titulo,this.autor,this.isbn,this.anio, this.genero, 
				this.sucursal.getNombre(), this.disponible ? "Sí" : "No");
	}
	
	

}
