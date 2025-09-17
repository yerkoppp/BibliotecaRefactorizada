/**
 * La clase GestorBiblioteca actúa como el orquestador central del sistema,
 * instanciando y coordinando a todos los gestores especializados (libros,
 * usuarios, préstamos, sucursales y reportes). Su función es delegar las
 * operaciones a la clase gestora correspondiente.
 */
package gestion;

import java.util.ArrayList;
import java.util.HashMap;

public class GestorBiblioteca {

    private GestorLibro gestorLibros;
    private GestorUsuario gestorUsuarios;
    private GestorPrestamo gestorPrestamos;
    private GestorReportes gestorReportes;
    private GestorSucursal gestorSucursal;
    private DatosDePrueba datosDePrueba;

    /**
     * Constructor principal de GestorBiblioteca.
     * Inicializa todas las clases gestoras con las estructuras de datos
     * compartidas del sistema.
     *
     * @param sucursales La lista principal de sucursales.
     * @param prestamos La lista de todos los préstamos.
     * @param usuariosPorRUT Un mapa de usuarios para un acceso rápido.
     * @param librosPorISBN Un mapa de libros para un acceso rápido.
     * @param sucursalesPorCodigo Un mapa de sucursales para un acceso rápido.
     */
    public GestorBiblioteca(ArrayList<Sucursal> sucursales, ArrayList<Prestamo> prestamos, HashMap<String, Usuario> usuariosPorRUT, HashMap<String, Libro> librosPorISBN, HashMap<String, Sucursal> sucursalesPorCodigo) {
        this.gestorLibros = new GestorLibro(sucursales, librosPorISBN, null);
        this.gestorUsuarios = new GestorUsuario(sucursales, usuariosPorRUT);
        this.gestorPrestamos = new GestorPrestamo(prestamos, usuariosPorRUT); // Corregido para coincidir con el constructor de GestorPrestamo
        this.gestorSucursal = new GestorSucursal(sucursales, sucursalesPorCodigo);
        this.gestorReportes = new GestorReportes(sucursales, prestamos);
        this.datosDePrueba = new DatosDePrueba(sucursales, prestamos, usuariosPorRUT, librosPorISBN, sucursalesPorCodigo);
    }

    /**
     * Delega la ejecución de una opción de préstamos al gestor correspondiente.
     *
     * @param opcion El número de la opción.
     * @param parametros Los datos necesarios para la operación.
     * @return El resultado de la operación.
     */
    public String ejecutarOpcionPrestamos(int opcion, String... parametros) {
        return gestorPrestamos.ejecutarOpcion(opcion, parametros);
    }

    /**
     * Delega la ejecución de una opción de usuarios al gestor correspondiente.
     *
     * @param opcion El número de la opción.
     * @param parametros Los datos necesarios para la operación.
     * @return El resultado de la operación.
     */
    public String ejecutarOpcionUsuarios(int opcion, String... parametros) {
        return gestorUsuarios.ejecutarOpcion(opcion, parametros);
    }
    
    /**
     * Delega la ejecución de una opción de libros al gestor correspondiente.
     *
     * @param opcion El número de la opción.
     * @param parametros Los datos necesarios para la operación.
     * @return El resultado de la operación.
     */
    public String ejecutarOpcionLibros(int opcion, String... parametros) {
        return gestorLibros.ejecutarOpcion(opcion, parametros);
    }
    
    /**
     * Delega la ejecución de una opción de sucursales al gestor correspondiente.
     *
     * @param opcion El número de la opción.
     * @param parametros Los datos necesarios para la operación.
     * @return El resultado de la operación.
     */
    public String ejecutarOpcionSucursales(int opcion, String... parametros) {
        return gestorSucursal.ejecutarOpcion(opcion, parametros);
    }
    
    /**
     * Delega la ejecución de una opción de reportes al gestor correspondiente.
     *
     * @param opcion El número de la opción.
     * @param parametros Los datos necesarios para la operación.
     * @return El resultado de la operación.
     */
    public String ejecutarOpcionReportes(int opcion, String... parametros) {
        return gestorReportes.ejecutarOpcion(opcion, parametros);
    }
    
    /**
     * Carga los datos de prueba en el sistema para facilitar las pruebas.
     */
    public void cargarDatosDePrueba() {
        datosDePrueba.llenarDatosPrueba();
    }
}