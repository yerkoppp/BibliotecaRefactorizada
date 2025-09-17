/**
 * La clase Usuario representa a un miembro del sistema de biblioteca.
 * Almacena información personal del usuario, su estado de préstamos y la
 * sucursal a la que está afiliado.
 */
package gestion;

import java.util.ArrayList;
import java.util.Objects;

public class Usuario {
    
    /**
     * El número máximo de libros que un usuario puede tener en préstamo simultáneamente.
     */
    public static final int PRESTAMOS_MAXIMO = 5;
    
    /**
     * Nombre completo del usuario.
     */
    private String nombre;
    
    /**
     * Rol Único Tributario (RUT) del usuario, utilizado como identificador único.
     */
    private String rut;
    
    /**
     * Dirección de correo electrónico del usuario.
     */
    private String correo;
    
    /**
     * Número de libros que el usuario tiene actualmente en préstamo.
     */
    private int prestamosActivos;
    
    /**
     * La sucursal de la biblioteca a la que el usuario está afiliado.
     */
    private Sucursal sucursalAfiliada;
    
    /**
     * Lista de los libros que el usuario tiene actualmente en préstamo.
     */
    private ArrayList<Libro> librosPrestados;
    
    /**
     * Constructor principal de la clase Usuario.
     *
     * @param nombre El nombre del usuario.
     * @param rut El RUT del usuario.
     * @param correo La dirección de correo electrónico del usuario.
     * @param sucursalAfiliada La sucursal a la que el usuario se afilia.
     * @throws IllegalArgumentException Si el RUT proporcionado no es válido.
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
     *
     * @param nombre El nombre del usuario.
     * @param rut El RUT del usuario.
     */
    public Usuario(String nombre, String rut) {
        this(nombre, rut, null, null);
    }
    
    /**
     * Constructor para crear un usuario con nombre, RUT y correo electrónico.
     *
     * @param nombre El nombre del usuario.
     * @param rut El RUT del usuario.
     * @param correo La dirección de correo electrónico del usuario.
     */
    public Usuario(String nombre, String rut, String correo) {
        this(nombre, rut, correo, null);
    }
    
    /**
     * Constructor utilizado para la gestión de usuarios, que recibe el RUT,
     * el nombre y la sucursal de afiliación.
     *
     * @param rut El RUT del usuario.
     * @param nombre El nombre del usuario.
     * @param sucursalAfiliada La sucursal a la que el usuario se afilia.
     */
    public Usuario(String rut, String nombre, Sucursal sucursalAfiliada) {
        this(nombre, rut, null, sucursalAfiliada);
    }

    /**
     * Obtiene la sucursal a la que el usuario está afiliado.
     *
     * @return La sucursal de afiliación.
     */
    public Sucursal getSucursalAfiliacion() {
        return sucursalAfiliada;
    }

    /**
     * Establece la sucursal de afiliación del usuario.
     *
     * @param sucursal La sucursal a establecer.
     */
    public void setSucursalAfiliacion(Sucursal sucursal) {
        this.sucursalAfiliada = sucursal;
    }
    
    /**
     * Obtiene el correo electrónico del usuario.
     *
     * @return El correo electrónico del usuario.
     */
    public String getCorreo() {
        return correo;
    }

    /**
     * Establece el correo electrónico del usuario.
     *
     * @param correo La nueva dirección de correo electrónico.
     */
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /**
     * Obtiene el número de préstamos activos del usuario.
     *
     * @return El número de préstamos activos.
     */
    public int getPrestamosActivos() {
        return prestamosActivos;
    }

    /**
     * Establece el número de préstamos activos del usuario.
     *
     * @param prestamosActivos El nuevo número de préstamos activos.
     */
    public void setPrestamosActivos(int prestamosActivos) {
        this.prestamosActivos = prestamosActivos;
    }

    /**
     * Obtiene la sucursal a la que el usuario está afiliado.
     *
     * @return La sucursal afiliada.
     */
    public Sucursal getSucursalAfiliada() {
        return sucursalAfiliada;
    }

    /**
     * Establece la sucursal a la que el usuario está afiliado.
     *
     * @param sucursalAfiliada La nueva sucursal afiliada.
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
     * Establece el RUT del usuario.
     *
     * @param rut El nuevo RUT del usuario.
     */
    public void setRut(String rut) {
        this.rut = rut;
    }

    /**
     * Obtiene el RUT del usuario.
     *
     * @return El RUT del usuario.
     */
    public String getRut() {
        return rut;
    }
    
    /**
     * Obtiene la lista de libros prestados al usuario.
     *
     * @return La lista de libros prestados.
     */
    public ArrayList<Libro> getLibrosPrestados() {
        return librosPrestados;
    }

    /**
     * Establece la lista de libros prestados al usuario.
     *
     * @param librosPrestados La nueva lista de libros prestados.
     */
    public void setLibrosPrestados(ArrayList<Libro> librosPrestados) {
        this.librosPrestados = librosPrestados;
    }
    
    /**
     * Compara este objeto Usuario con otro para verificar si son iguales.
     * La comparación se basa en el RUT, ya que es el identificador único.
     *
     * @param obj El objeto con el que se va a comparar.
     * @return true si los objetos son iguales (tienen el mismo RUT), false en caso contrario.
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
     * Genera un valor de código hash para el objeto Usuario, basado en el RUT.
     *
     * @return El valor del código hash.
     */
    @Override
    public int hashCode() {
        return Objects.hash(rut);
    }

    /**
     * Genera una representación en formato de cadena de texto del objeto Usuario.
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