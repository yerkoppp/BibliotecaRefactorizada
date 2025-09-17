/**
 * La clase GestorLibro se encarga de las operaciones de negocio
 * relacionadas con la gestión del inventario de libros, como la
 * transferencia y la búsqueda. Lanza IllegalArgumentException en
 * caso de errores de negocio.
 */
package gestion;

import java.util.ArrayList;
import java.util.HashMap;

public class GestorLibro {

    private ArrayList<Sucursal> sucursales;
    private HashMap<String, Libro> librosPorISBN;

    /**
     * Constructor de la clase GestorLibro.
     *
     * @param sucursales Una lista de sucursales disponibles.
     * @param librosPorISBN Un mapa para almacenar los libros por su ISBN.
     */
    public GestorLibro(ArrayList<Sucursal> sucursales, HashMap<String, Libro> librosPorISBN) {
        this.sucursales = sucursales;
        this.librosPorISBN = librosPorISBN;
    }

    /**
     * Ejecuta una opción de gestión de libro basada en un número y parámetros.
     *
     * @param opcion El número de la opción a ejecutar.
     * @param parametros Los datos necesarios para la operación.
     * @return Un mensaje que indica el resultado de la operación.
     */
    public String ejecutarOpcion(int opcion, String... parametros) {
        try {
            switch (opcion) {
                case 1:
                    if (parametros.length >= 2) {
                        return transferirLibroSucursal(parametros[0], parametros[1]);
                    } else {
                        return "Faltan parámetros para transferir libro.";
                    }
                case 2:
                    return mostrarTodosLosLibros();
                case 3:
                    if (parametros.length >= 2) {
                        int tipoBusqueda = Integer.parseInt(parametros[0]);
                        return mostrarLibrosPor(tipoBusqueda, parametros[1]);
                    } else {
                        return "Faltan parámetros para buscar libros.";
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
     * Transfiere un libro entre sucursales.
     *
     * @param isbn El ISBN del libro a transferir.
     * @param codigoDestino El código de la sucursal de destino.
     * @return Un mensaje que indica el éxito de la transferencia.
     * @throws IllegalArgumentException si el libro no existe, no está disponible
     * para transferencia, o si la sucursal de destino no es válida.
     */
    public String transferirLibroSucursal(String isbn, String codigoDestino) {
        if (isbn == null || isbn.trim().isEmpty() || codigoDestino == null || codigoDestino.trim().isEmpty()) {
            throw new IllegalArgumentException("Todos los campos son obligatorios.");
        }
        Libro libro = librosPorISBN.get(isbn.trim());
        if (libro == null) {
            throw new IllegalArgumentException("Libro no encontrado.");
        }
        if (!libro.isDisponible()) {
            throw new IllegalArgumentException("No se puede transferir un libro prestado.");
        }
        Sucursal sucursalOrigen = libro.getSucursal();
        Sucursal sucursalDestino = buscarSucursalPorCodigo(codigoDestino.trim());
        if (sucursalDestino == null) {
            throw new IllegalArgumentException("Sucursal de destino no encontrada.");
        }
        if (sucursalOrigen != null) {
            sucursalOrigen.eliminarLibro(libro);
        }
        sucursalDestino.agregarLibro(libro);
        return "Libro " + libro.getTitulo() + " transferido exitosamente a la sucursal " + sucursalDestino.getNombre() + ".";
    }

    /**
     * Muestra todos los libros en el sistema.
     *
     * @return Una cadena con la lista de todos los libros.
     */
    private String mostrarTodosLosLibros() {
        StringBuilder sb = new StringBuilder();
        if (librosPorISBN.isEmpty()) {
            sb.append("No hay libros registrados en el sistema.");
        } else {
            sb.append("Listado de todos los libros:\n");
            for (Libro libro : librosPorISBN.values()) {
                sb.append(libro.toString()).append("\n");
            }
        }
        return sb.toString();
    }

    /**
     * Muestra los libros que coinciden con el criterio de búsqueda.
     *
     * @param tipoBusqueda El tipo de búsqueda (1 para título, 2 para autor).
     * @param valor El valor a buscar.
     * @return Una cadena con los resultados de la búsqueda.
     * @throws IllegalArgumentException si el tipo de búsqueda es inválido.
     */
    private String mostrarLibrosPor(int tipoBusqueda, String valor) {
        StringBuilder sb = new StringBuilder();
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El valor de búsqueda es obligatorio.");
        }
        valor = valor.trim().toLowerCase();
        String atributo = "";
        switch (tipoBusqueda) {
            case 1:
                atributo = "título";
                break;
            case 2:
                atributo = "autor";
                break;
            default:
                throw new IllegalArgumentException("Opción de búsqueda no válida. Use 1 para título o 2 para autor.");
        }
        boolean libroEncontrado = false;
        sb.append("Resultados de la búsqueda por ").append(atributo).append(" '").append(valor).append("':\n");
        for (Libro libro : librosPorISBN.values()) {
            if ((tipoBusqueda == 1 && libro.getTitulo().toLowerCase().contains(valor)) || (tipoBusqueda == 2 && libro.getAutor().toLowerCase().contains(valor))) {
                sb.append(libro.toString()).append("\n");
                libroEncontrado = true;
            }
        }
        if (!libroEncontrado) {
            sb.append("No se encontraron libros con ese ").append(atributo).append(" en ninguna sucursal.");
        }
        return sb.toString();
    }

    /**
     * Busca una sucursal por su código en la lista de sucursales.
     *
     * @param codigo El código de la sucursal a buscar.
     * @return La sucursal encontrada o null si no existe.
     */
    private Sucursal buscarSucursalPorCodigo(String codigo) {
        for (Sucursal s : sucursales) {
            if (s.getCodigo().equalsIgnoreCase(codigo)) {
                return s;
            }
        }
        return null;
    }
}