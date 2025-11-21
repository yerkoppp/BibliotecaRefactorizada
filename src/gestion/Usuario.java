/**
 * @author Yerko Osorio
 * @version 1.5
 */
package gestion;

import java.util.ArrayList;
import java.util.Objects;

/**
 * La clase Usuario representa a un miembro del sistema de biblioteca.
 * Almacena información personal del usuario, su estado de préstamos y la
 * sucursal a la que está afiliado.
 * La identidad de un usuario se define por su Rol Único Tributario (RUT).
 *
 */
public class Usuario {
    
	/**
     * El número máximo de libros que un usuario puede tener en préstamo simultáneamente.
     * El valor actual es {@value #PRESTAMOS_MAXIMO}.
     */
    public static final int PRESTAMOS_MAXIMO = 5;
    
    /**
     * Nombre completo del usuario.
     */
    private String nombre;
    
    /**
     * Rol Único Tributario (RUT) del usuario, utilizado como identificador único.
     * Es el campo usado para los métodos {@code equals} y {@code hashCode}.
     */
    private String rut;
    
    /**
     * Dirección de correo electrónico del usuario. Puede ser {@code null}.
     */
    private String correo;
    
    /**
     * Número de libros que el usuario tiene actualmente en préstamo.
     * Se inicializa en 0.
     */
    private int prestamosActivos;
    
    /**
     * La sucursal de la biblioteca a la que el usuario está afiliado. Puede ser {@code null}.
     */
    private Sucursal sucursalAfiliada;
    
    /**
     * Lista de los libros que el usuario tiene actualmente en préstamo.
     * Se inicializa como una lista vacía.
     */
    private ArrayList<Libro> librosPrestados;
    
    /**
     * Constructor principal de la clase Usuario.
     * Inicializa un nuevo usuario, estableciendo {@code prestamosActivos} a 0
     * y {@code librosPrestados} a una lista vacía.
     *
     * @param nombre El nombre completo del usuario.
     * @param rut El RUT (identificador único) del usuario.
     * @param correo La dirección de correo electrónico del usuario.
     * @param sucursalAfiliada La sucursal a la que el usuario se afilia, puede ser {@code null}.
     * @throws IllegalArgumentException Si el RUT proporcionado no es válido (asumiendo que se implementará la validación).
     */
    public Usuario(String nombre, String rut, String correo, Sucursal sucursalAfiliada) {
        
        this.nombre = nombre;
        this.rut = rut;
        this.correo = correo;
        this.sucursalAfiliada = sucursalAfiliada;
        this.prestamosActivos = 0;
        this.librosPrestados = new ArrayList<>();
    }
    
    /**
     * Constructor para crear un usuario con solo nombre y RUT.
     * Se establecen como {@code null} los campos de correo y sucursal de afiliación.
     *
     * @param nombre El nombre del usuario.
     * @param rut El RUT del usuario.
     */
    public Usuario(String nombre, String rut) {
        this(nombre, rut, null, null);
    }
    
    /**
     * Constructor para crear un usuario con nombre, RUT y correo electrónico.
     * La sucursal de afiliación se establece como {@code null}.
     *
     * @param nombre El nombre del usuario.
     * @param rut El RUT del usuario.
     * @param correo La dirección de correo electrónico del usuario.
     */
    public Usuario(String nombre, String rut, String correo) {
        this(nombre, rut, correo, null);
    }
    
    /**
     * Constructor utilizado para la gestión rápida de usuarios, que recibe el RUT,
     * el nombre y la sucursal de afiliación.
     * El correo electrónico se establece como {@code null}.
     *
     * @param rut El RUT del usuario.
     * @param nombre El nombre del usuario.
     * @param sucursalAfiliada La sucursal a la que el usuario se afilia.
     */
    public Usuario(String rut, String nombre, Sucursal sucursalAfiliada) {
        this(nombre, rut, null, sucursalAfiliada);
    }
    
    /**
     * Obtiene la dirección de correo electrónico del usuario.
     *
     * @return El correo electrónico del usuario o {@code null}.
     */
    public String getCorreo() {
        return correo;
    }

    /**
     * Establece la dirección de correo electrónico del usuario.
     *
     * @param correo La nueva dirección de correo electrónico.
     */
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /**
     * Obtiene el número de libros que el usuario tiene actualmente en préstamo.
     *
     * @return El número de préstamos activos (un entero entre 0 y {@value #PRESTAMOS_MAXIMO}).
     */
    public int getPrestamosActivos() {
        return prestamosActivos;
    }

    /**
     * Establece el número de préstamos activos del usuario.
     * Debe ser actualizado por los métodos de préstamo/devolución.
     *
     * @param prestamosActivos El nuevo número de préstamos activos.
     */
    public void setPrestamosActivos(int prestamosActivos) {
        this.prestamosActivos = prestamosActivos;
    }

    /**
     * Obtiene la sucursal a la que el usuario está afiliado.
     *
     * @return La sucursal afiliada (objeto {@code Sucursal}) o {@code null} si no está afiliado.
     */
    public Sucursal getSucursalAfiliada() {
        return sucursalAfiliada;
    }

    /**
     * Establece la sucursal a la que el usuario está afiliado.
     *
     * @param sucursalAfiliada La nueva sucursal afiliada (objeto {@code Sucursal}).
     */
    public void setSucursalAfiliada(Sucursal sucursalAfiliada) {
        this.sucursalAfiliada = sucursalAfiliada;
    }

    /**
     * Obtiene el nombre del usuario.
     *
     * @return El nombre del usuario.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del usuario.
     *
     * @param nombre El nuevo nombre del usuario.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Establece el Rol Único Tributario (RUT) del usuario.
     * **Nota**: Cambiar el RUT afectará los métodos {@code equals} y {@code hashCode}.
     *
     * @param rut El nuevo RUT del usuario.
     */
    public void setRut(String rut) {
        this.rut = rut;
    }

    /**
     * Obtiene el Rol Único Tributario (RUT) del usuario.
     *
     * @return El RUT del usuario.
     */
    public String getRut() {
        return rut;
    }
    
    /**
     * Obtiene la lista de objetos {@code Libro} que el usuario tiene actualmente en préstamo.
     *
     * @return La lista de libros prestados (puede estar vacía, pero nunca {@code null}).
     */
    public ArrayList<Libro> getLibrosPrestados() {
        return librosPrestados;
    }

    /**
     * Establece la lista de libros prestados al usuario, reemplazando la lista existente.
     *
     * @param librosPrestados La nueva lista de libros prestados.
     */
    public void setLibrosPrestados(ArrayList<Libro> librosPrestados) {
        this.librosPrestados = librosPrestados;
    }
    
    /**
     * Compara este objeto Usuario con otro para verificar si son iguales.
     * La igualdad se basa exclusivamente en el **RUT**, ya que es el identificador único.
     *
     * @param obj El objeto con el que se va a comparar.
     * @return {@code true} si los objetos tienen el mismo RUT, {@code false} en caso contrario.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Usuario otroUSuario = (Usuario) obj;
        return Objects.equals(this.rut, otroUSuario.rut);
    }

    /**
     * Genera un valor de código hash para el objeto Usuario, basado únicamente en el **RUT**.
     * Esto es fundamental para un correcto funcionamiento en colecciones (ej. {@code HashMap}).
     *
     * @return El valor del código hash.
     */
    @Override
    public int hashCode() {
        return Objects.hash(rut);
    }

    /**
     * Genera una representación en formato de cadena de texto (String) del objeto Usuario.
     * Incluye información clave como nombre, RUT, préstamos activos y sucursal.
     *
     * @return Una cadena que contiene los detalles del usuario.
     */
    @Override
    public String toString() {
        return String.format("Nombre: %s; RUT: %s; Email: %s; Préstamos Activos: %d; Sucursal: %s", 
                nombre, rut, correo, prestamosActivos, 
                sucursalAfiliada == null ? "No afiliado" : sucursalAfiliada.getNombre());
    }
}