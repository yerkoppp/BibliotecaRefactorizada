/**
 * @author: Yerko Osorio
 * @version: 1.5
 */
package gestion;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * La clase GestorBiblioteca actúa como la fachada (Facade) o controlador principal
 * del sistema. Su rol es centralizar el acceso y delegar las operaciones de gestión
 * de la biblioteca a los gestores especializados (Libros, Usuarios, Préstamos, Sucursales y Reportes).
 *
 * <p>Esta arquitectura promueve la modularidad y la separación de responsabilidades,
 * permitiendo que la clase principal {@code SistemaBiblioteca} solo interactúe con esta fachada.</p>
 *
 */
public class GestorBiblioteca {

	/**
     * Gestor encargado de la lógica relacionada con el inventario y las búsquedas de libros.
     */
    private GestorLibro gestorLibros;
    /**
     * Gestor encargado de la lógica relacionada con el registro y la modificación de usuarios.
     */
    private GestorUsuario gestorUsuarios;
    /**
     * Gestor encargado de la lógica de negocio de los préstamos (prestar, devolver, extender).
     */
    private GestorPrestamo gestorPrestamos;
    /**
     * Gestor encargado de generar informes estadísticos y resúmenes del sistema.
     */
    private GestorReportes gestorReportes;
    /**
     * Gestor encargado de la creación, eliminación y gestión de sucursales.
     */
    private GestorSucursal gestorSucursal;
    /**
     * Componente utilitario para la carga inicial de datos ficticios en el sistema.
     */
    private DatosDePrueba datosDePrueba;

    /**
     * Constructor principal de la fachada GestorBiblioteca.
     * Inicializa todos los gestores especializados, inyectándoles las colecciones de datos compartidas.
     *
     * @param sucursales La lista de sucursales del sistema.
     * @param prestamos La lista de todos los préstamos (históricos y activos).
     * @param usuariosPorRUT El mapa de usuarios indexados por RUT.
     * @param librosPorISBN El mapa de libros indexados por ISBN.
     * @param sucursalesPorCodigo El mapa de sucursales indexadas por código.
     */
    public GestorBiblioteca(ArrayList<Sucursal> sucursales, ArrayList<Prestamo> prestamos, 
            HashMap<String, Usuario> usuariosPorRUT, HashMap<String, Libro> librosPorISBN, 
            HashMap<String, Sucursal> sucursalesPorCodigo) {
        
        this.gestorLibros = new GestorLibro(sucursales, librosPorISBN);
        this.gestorUsuarios = new GestorUsuario(sucursales, usuariosPorRUT);
        this.gestorPrestamos = new GestorPrestamo(prestamos, usuariosPorRUT, librosPorISBN);
        this.gestorSucursal = new GestorSucursal(sucursales, sucursalesPorCodigo);
        this.gestorReportes = new GestorReportes(sucursales, prestamos);
        this.datosDePrueba = new DatosDePrueba(sucursales, prestamos, usuariosPorRUT, librosPorISBN, sucursalesPorCodigo);
    }

    /**
     * Delega la ejecución de una opción del submenú de préstamos al {@code GestorPrestamo}.
     *
     * @param opcion El código de la operación a ejecutar (ej. 1 para Prestar, 2 para Devolver).
     * @param parametros Los parámetros necesarios para la operación (ej. RUT, título del libro).
     * @return El resultado de la operación en formato String (éxito o error).
     */
    public String ejecutarOpcionPrestamos(int opcion, String... parametros) {
        return gestorPrestamos.ejecutarOpcion(opcion, parametros);
    }

    /**
     * Delega la ejecución de una opción del submenú de gestión de usuarios al {@code GestorUsuario}.
     *
     * @param opcion El código de la operación a ejecutar (ej. 1 para Registrar, 4 para Eliminar).
     * @param parametros Los parámetros necesarios para la operación (ej. RUT, nombre, código de sucursal).
     * @return El resultado de la operación en formato String.
     */
    public String ejecutarOpcionUsuarios(int opcion, String... parametros) {
        return gestorUsuarios.ejecutarOpcion(opcion, parametros);
    }
    
    /**
     * Delega la ejecución de opciones específicas de edición de datos de usuario al {@code GestorUsuario}.
     *
     * @param opcion El código de la operación de edición a ejecutar (ej. 1 para Nombre, 2 para RUT).
     * @param parametros Los parámetros necesarios para la edición (ej. RUT actual, nuevo valor).
     * @return El resultado de la edición en formato String.
     */
    public String ejecutarOpcionEdicionUsuarios(int opcion, String... parametros) {
        return gestorUsuarios.ejecutarOpcionEdicion(opcion, parametros);
    }
    
    /**
     * Delega la ejecución de una opción del submenú de libros al {@code GestorLibro}.
     * Este método incluye las funcionalidades de búsqueda avanzada y transferencia de libros.
     *
     * @param opcion El código de la operación a ejecutar (ej. 4 para Buscar por título, 3 para Transferir).
     * @param parametros Los parámetros necesarios para la búsqueda o transferencia.
     * @return El resultado de la operación en formato String, generalmente una lista de libros.
     */
    public String ejecutarOpcionLibros(int opcion, String... parametros) {
        return gestorLibros.ejecutarOpcion(opcion, parametros);
    }
    
    /**
     * Delega la ejecución de una opción del submenú de sucursales al {@code GestorSucursal}.
     *
     * @param opcion El código de la operación a ejecutar (ej. 1 para Crear, 3 para Mostrar todas).
     * @param parametros Los parámetros necesarios para la operación (ej. nombre, dirección, código).
     * @return El resultado de la operación en formato String.
     */
    public String ejecutarOpcionSucursales(int opcion, String... parametros) {
        return gestorSucursal.ejecutarOpcion(opcion, parametros);
    }
    
    /**
     * Delega la ejecución de una opción del submenú de reportes al {@code GestorReportes}.
     *
     * @param opcion El código del reporte a generar (ej. 1 para Libros más prestados, 3 para Préstamos vencidos).
     * @param parametros (Opcional) Parámetros que puedan ser requeridos por un reporte específico (no utilizados actualmente).
     * @return El reporte generado en formato String.
     */
    public String ejecutarOpcionReportes(int opcion, String... parametros) {
        return gestorReportes.ejecutarOpcion(opcion);
    }
    
    /**
     * Busca y muestra libros disponibles por título.
     * Este método es una interfaz directa con el gestor de préstamos para la búsqueda rápida
     * en el flujo de prestar un libro.
     *
     * @param titulo El fragmento del título a buscar.
     * @return Una cadena que contiene la lista de libros disponibles que coinciden con el título.
     */
    public String buscarLibrosDisponibles(String titulo) {
        return gestorPrestamos.mostrarLibrosDisponiblesPorTitulo(titulo);
    }
    
    /**
     * Inicializa todas las colecciones de datos del sistema con un conjunto de datos de prueba.
     *
     * <p>Esta es una operación fundamental al inicio de la aplicación para fines de demostración y testing.</p>
     */
    public void cargarDatosDePrueba() {
        datosDePrueba.llenarDatosPrueba();
    }
}