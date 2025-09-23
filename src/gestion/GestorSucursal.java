/**
 * La clase GestorSucursal se encarga de las operaciones de negocio
 * relacionadas con la gestión de sucursales, como la creación y
 * eliminación. Lanza IllegalArgumentException en caso de errores.
 */
package gestion;

import java.util.ArrayList;
import java.util.HashMap;

public class GestorSucursal {
    private ArrayList<Sucursal> sucursales;
    private HashMap<String, Sucursal> sucursalesPorCodigo;

    /**
     * Constructor de la clase GestorSucursal.
     *
     * @param sucursales La lista principal de sucursales.
     * @param sucursalesPorCodigo Un mapa para un acceso rápido a las sucursales.
     */
    public GestorSucursal(ArrayList<Sucursal> sucursales, HashMap<String, Sucursal> sucursalesPorCodigo) {
        this.sucursales = sucursales;
        this.sucursalesPorCodigo = sucursalesPorCodigo;
    }

    /**
     * Ejecuta una opción de gestión de sucursal.
     *
     * @param opcion El número de la opción a ejecutar.
     * @param parametros Los datos necesarios para la operación.
     * @return Un mensaje que indica el resultado de la operación.
     */
    public String ejecutarOpcion(int opcion, String... parametros) {
        try {
            switch (opcion) {
                case 1:
                    if (parametros.length >= 3) {
                        crearNuevaSucursal(parametros[0], parametros[1], parametros[2]);
                        return "Sucursal creada exitosamente.";
                    } else {
                        return "Faltan parámetros para crear sucursal.";
                    }
                case 2:
                    if (parametros.length >= 1) {
                        eliminarSucursal(parametros[0]);
                        return "Sucursal eliminada exitosamente.";
                    } else {
                        return "Falta el código para eliminar sucursal.";
                    }
                case 3:
                    return mostrarTodasSucursales();
                case 4:
                    //return buscarSucursalPorCodigo(null);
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
     * Crea una nueva sucursal y la agrega al sistema.
     *
     * @param nombre El nombre de la sucursal.
     * @param direccion La dirección de la sucursal.
     * @param codigo El código único de la sucursal.
     * @throws IllegalArgumentException si el código ya existe.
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
     * Elimina una sucursal del sistema.
     *
     * @param codigo El código de la sucursal a eliminar.
     * @throws IllegalArgumentException si la sucursal no existe,
     * o si tiene libros o usuarios afiliados.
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
     * Muestra una lista de todas las sucursales registradas.
     *
     * @return Una cadena con la lista de sucursales.
     */
    public String mostrarTodasSucursales() {
        StringBuilder sb = new StringBuilder();
        if (sucursales.isEmpty()) {
            sb.append("No hay sucursales registradas.");
        } else {
            sb.append("Lista de Sucursales:\n");
            for (Sucursal sucursal : sucursales) {
                sb.append(sucursal).append("\n");
            }
        }
        return sb.toString();
    }
    
 
}