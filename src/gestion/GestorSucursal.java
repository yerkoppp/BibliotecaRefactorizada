/**
 * @author Yerko Osorio
 * @version 1.5
 */
package gestion;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * La clase GestorSucursal administra la lógica de negocio para la gestión
 * de sucursales dentro del sistema de biblioteca. Sus responsabilidades incluyen
 * la creación, eliminación, listado y reporte del inventario por sucursal.
 *
 */
public class GestorSucursal {
	/**
     * Lista de todas las sucursales del sistema. Es utilizada principalmente
     * para operaciones de iteración y listado.
     */
    private ArrayList<Sucursal> sucursales;

    /**
     * Mapa central que almacena todos los objetos {@code Sucursal} del sistema,
     * indexados por su código único como clave para una búsqueda rápida.
     */
    private HashMap<String, Sucursal> sucursalesPorCodigo;
    
    /**
     * Constructor del GestorSucursal.
     * Inicializa el gestor con las colecciones centrales de sucursales.
     *
     * @param sucursales La lista mutable de todas las sucursales.
     * @param sucursalesPorCodigo El mapa mutable de sucursales indexadas por su código.
     */
    public GestorSucursal(ArrayList<Sucursal> sucursales, HashMap<String, Sucursal> sucursalesPorCodigo) {
        this.sucursales = sucursales;
        this.sucursalesPorCodigo = sucursalesPorCodigo;
    }

    /**
     * Ejecuta una operación de gestión de sucursal basada en un número de opción.
     * Centraliza la lógica de ejecución del menú de gestión de sucursales.
     *
     * @param opcion El número entero que indica la operación a realizar (ej. 1 para crear, 4 para mostrar libros).
     * @param parametros Argumentos adicionales necesarios para la operación (ej. nombre, dirección, código de sucursal).
     * @return Una cadena de texto con el resultado de la operación (mensaje de éxito/error o listado).
     */
    public String ejecutarOpcion(int opcion, String... parametros) {
        try {
            switch (opcion) {
                case 1: // Crear nueva sucursal
                    if (parametros.length >= 3) {
                        crearNuevaSucursal(parametros[0], parametros[1], parametros[2]);
                        return "Sucursal creada exitosamente.";
                    } else {
                        return "Faltan parámetros para crear sucursal.";
                    }
                case 2: // Eliminar sucursal
                    if (parametros.length >= 1) {
                        eliminarSucursal(parametros[0]);
                        return "Sucursal eliminada exitosamente.";
                    } else {
                        return "Falta el código para eliminar sucursal.";
                    }
                case 3: // Mostrar todas las sucursales
                    return mostrarTodasSucursales();
                case 4: // Mostrar libros de una sucursal
                    if (parametros.length >= 1) {
                        return mostrarLibrosDeSucursal(parametros[0]);
                    } else {
                        return "Falta el código de sucursal para mostrar libros.";
                    }
                case 0:
                    return "";
                default:
                    return "Opción no válida. Por favor, intente de nuevo.";
            }
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }

    /**
     * Crea una nueva sucursal, valida que su código no exista previamente y la
     * agrega a las colecciones centrales del sistema.
     *
     * @param nombre El nombre de la sucursal.
     * @param direccion La dirección física de la sucursal.
     * @param codigo El código único que identificará a la sucursal.
     * @throws IllegalArgumentException Si ya existe una sucursal con el código especificado.
     */
    public void crearNuevaSucursal(String nombre, String direccion, String codigo) {
        if (sucursalesPorCodigo.containsKey(codigo)) {
            throw new IllegalArgumentException("Ya existe una sucursal con el código " + codigo);
        }
        Sucursal nuevaSucursal = new Sucursal(nombre, direccion, codigo);
        sucursales.add(nuevaSucursal);
        sucursalesPorCodigo.put(codigo, nuevaSucursal);
    }

    /**
     * Elimina una sucursal del sistema, verificando previamente que no tenga
     * libros en su colección ni usuarios afiliados.
     *
     * @param codigo El código de la sucursal a eliminar.
     * @throws IllegalArgumentException Si la sucursal no existe o si aún tiene libros y/o usuarios asociados.
     */
    public void eliminarSucursal(String codigo) {
        Sucursal sucursalAEliminar = sucursalesPorCodigo.get(codigo);
        if (sucursalAEliminar == null) {
            throw new IllegalArgumentException("No existe ninguna sucursal con el código '" + codigo + "'.");
        }
        if (!sucursalAEliminar.getColeccion().isEmpty()) {
            throw new IllegalArgumentException("No se puede eliminar la sucursal. Aún tiene " + sucursalAEliminar.getColeccion().size() + " libros en su colección.");
        }
        if (!sucursalAEliminar.getUsuariosAfiliados().isEmpty()) {
            throw new IllegalArgumentException("No se puede eliminar la sucursal. Aún tiene " + sucursalAEliminar.getUsuariosAfiliados().size() + " usuarios afiliados.");
        }
        sucursales.remove(sucursalAEliminar);
        sucursalesPorCodigo.remove(codigo);
    }

    /**
     * Genera y retorna una lista formateada de todas las sucursales registradas.
     *
     * @return Una cadena de texto que contiene el listado completo de sucursales.
     */
    public String mostrarTodasSucursales() {
        StringBuilder sb = new StringBuilder();
        if (sucursales.isEmpty()) {
            sb.append("No hay sucursales registradas.");
        } else {
            sb.append("=== LISTADO DE SUCURSALES ===\n");
            for (Sucursal sucursal : sucursales) {
                sb.append(formatearSucursal(sucursal)).append("\n");
            }
        }
        return sb.toString();
    }

    /**
     * Muestra el inventario completo de libros para una sucursal específica,
     * incluyendo un resumen de disponibilidad.
     *
     * @param codigoSucursal El código de la sucursal cuyo inventario se desea ver.
     * @return Una cadena de texto con el listado de libros y el resumen de disponibilidad.
     * @throws IllegalArgumentException Si el código de sucursal es nulo/vacío o si la sucursal no existe.
     */
    public String mostrarLibrosDeSucursal(String codigoSucursal) {
        if (codigoSucursal == null || codigoSucursal.trim().isEmpty()) {
            throw new IllegalArgumentException("El código de sucursal es obligatorio.");
        }

        Sucursal sucursal = sucursalesPorCodigo.get(codigoSucursal.trim());
        if (sucursal == null) {
            throw new IllegalArgumentException("No se encontró la sucursal con código: " + codigoSucursal);
        }

        StringBuilder sb = new StringBuilder();
        sb.append("=== LIBROS EN SUCURSAL: ").append(sucursal.getNombre()).append(" ===\n");

        if (sucursal.getColeccion() == null || sucursal.getColeccion().isEmpty()) {
            sb.append("Esta sucursal no tiene libros en su colección.");
        } else {
            sb.append("Total de libros: ").append(sucursal.getColeccion().size()).append("\n\n");
            
            int disponibles = 0;
            int prestados = 0;
            
            for (Libro libro : sucursal.getColeccion()) {
                sb.append(formatearLibroSucursal(libro)).append("\n");
                if (libro.isDisponible()) {
                    disponibles++;
                } else {
                    prestados++;
                }
            }
            
            sb.append("\n=== RESUMEN ===\n");
            sb.append("Libros disponibles: ").append(disponibles).append("\n");
            sb.append("Libros prestados: ").append(prestados).append("\n");
        }
        
        return sb.toString();
    }

    /**
     * Formatea la información esencial de una sucursal (nombre, código, dirección,
     * y contadores) para su visualización en listados.
     *
     * @param sucursal El objeto {@code Sucursal} a formatear.
     * @return Una cadena formateada con los detalles clave de la sucursal.
     */
    private String formatearSucursal(Sucursal sucursal) {
        return String.format("• %s (Código: %s)\n  Dirección: %s\n  Libros: %d | Usuarios: %d",
                sucursal.getNombre(),
                sucursal.getCodigo(),
                sucursal.getDireccion() != null ? sucursal.getDireccion() : "No especificada",
                sucursal.getColeccion().size(),
                sucursal.getUsuariosAfiliados().size());
    }

    /**
     * Formatea la información clave de un libro (título, autor, año y estado)
     * para mostrarla dentro de un listado de inventario de una sucursal.
     *
     * @param libro El objeto {@code Libro} a formatear.
     * @return Una cadena concisa con los detalles del libro y su estado de disponibilidad.
     */
    private String formatearLibroSucursal(Libro libro) {
        return String.format("  • %s - %s (%d) | Estado: %s",
                libro.getTitulo(),
                libro.getAutor(),
                libro.getAnio(),
                libro.isDisponible() ? "Disponible" : "Prestado");
    }
}