/**
 * La clase GestorLibro se encarga de las operaciones de negocio
 * relacionadas con la gestión del inventario de libros, como la
 * transferencia y la búsqueda. Modificada para usar búsqueda por título.
 * Lanza IllegalArgumentException en caso de errores de negocio.
 */
package gestion;

import java.util.ArrayList;
import java.util.HashMap;

public class GestorLibro {

    private ArrayList<Sucursal> sucursales;
    private HashMap<String, Libro> librosPorISBN;

    /**
     * Constructor de la clase GestorLibro.
     */
    public GestorLibro(ArrayList<Sucursal> sucursales, HashMap<String, Libro> librosPorISBN) {
        this.sucursales = sucursales;
        this.librosPorISBN = librosPorISBN;
    }

    /**
     * Ejecuta una opción de gestión de libro basada en un número y parámetros.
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
     * Transfiere un libro entre sucursales usando el título del libro.
     * Si hay múltiples libros con el mismo título, transfiere el primero disponible.
     *
     * @param titulo El título del libro a transferir.
     * @param codigoDestino El código de la sucursal de destino.
     * @return Un mensaje que indica el éxito de la transferencia.
     * @throws IllegalArgumentException si el libro no existe, no está disponible
     * para transferencia, o si la sucursal de destino no es válida.
     */
    public String transferirLibroSucursal(String titulo, String codigoDestino) {
        if (titulo == null || titulo.trim().isEmpty() || codigoDestino == null || codigoDestino.trim().isEmpty()) {
            throw new IllegalArgumentException("Todos los campos son obligatorios.");
        }
        
        Libro libro = buscarLibroPorTitulo(titulo.trim());
        if (libro == null) {
            throw new IllegalArgumentException("No se encontró ningún libro disponible con el título: " + titulo);
        }
        
        if (!libro.isDisponible()) {
            throw new IllegalArgumentException("No se puede transferir un libro prestado.");
        }
        
        Sucursal sucursalOrigen = libro.getSucursal();
        Sucursal sucursalDestino = buscarSucursalPorCodigo(codigoDestino.trim());
        if (sucursalDestino == null) {
            throw new IllegalArgumentException("Sucursal de destino no encontrada.");
        }
        
        if (sucursalOrigen.equals(sucursalDestino)) {
            throw new IllegalArgumentException("El libro ya se encuentra en la sucursal de destino.");
        }
        
        if (sucursalOrigen != null) {
            sucursalOrigen.eliminarLibro(libro);
        }
        sucursalDestino.agregarLibro(libro);
        
        return String.format("Libro '%s' transferido exitosamente de '%s' a '%s'.", 
                           libro.getTitulo(), 
                           sucursalOrigen != null ? sucursalOrigen.getNombre() : "Sin asignar",
                           sucursalDestino.getNombre());
    }

    /**
     * Busca un libro disponible por título en todas las sucursales.
     * Prioriza el primer libro disponible que encuentre.
     *
     * @param titulo El título del libro a buscar.
     * @return El libro encontrado y disponible, o null si no se encuentra.
     */
    private Libro buscarLibroPorTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            return null;
        }
        
        titulo = titulo.trim().toLowerCase();
        
        for (Libro libro : librosPorISBN.values()) {
            if (libro.getTitulo().toLowerCase().contains(titulo) && libro.isDisponible()) {
                return libro;
            }
        }
        return null;
    }

    /**
     * Muestra todos los libros en el sistema.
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
            if ((tipoBusqueda == 1 && libro.getTitulo().toLowerCase().contains(valor)) || 
                (tipoBusqueda == 2 && libro.getAutor().toLowerCase().contains(valor))) {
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