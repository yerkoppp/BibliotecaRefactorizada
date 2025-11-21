/**
 * @author Yerko Osorio
 * @version 1.5
 */
package gestion;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * La clase GestorLibro administra la lógica de inventario de la biblioteca,
* centralizando las operaciones de listado, búsqueda avanzada y la transferencia
 * de libros entre las diferentes sucursales del sistema.
 *
 */
public class GestorLibro {

	 /**
     * Lista de todas las sucursales del sistema, utilizada para la transferencia
     * de libros y para búsquedas basadas en la ubicación.
     */
    private ArrayList<Sucursal> sucursales;

    /**
     * Mapa central que almacena todos los objetos {@code Libro} del sistema,
     * indexados por su ISBN como clave para una búsqueda rápida.
     */
    private HashMap<String, Libro> librosPorISBN;

    /**
     * Constructor del GestorLibro.
     * Inicializa el gestor con las colecciones centrales del sistema.
     *
     * @param sucursales La lista de todas las sucursales.
     * @param librosPorISBN El mapa de libros indexado por ISBN.
     */
    public GestorLibro(ArrayList<Sucursal> sucursales, HashMap<String, Libro> librosPorISBN) {
        this.sucursales = sucursales;
        this.librosPorISBN = librosPorISBN;
    }

    /**
     * Ejecuta una opción de gestión de libro basada en un número y parámetros variables.
     * Este método centraliza la ejecución de las funciones del menú de gestión de libros.
     *
     * @param opcion El número entero que indica la operación a realizar (ej. 1 para mostrar, 3 para transferir).
     * @param parametros Argumentos adicionales necesarios para la operación (ej. título, ISBN, código de sucursal).
     * @return Una cadena de texto con el resultado de la operación (listado, mensaje de éxito o error).
     */
    public String ejecutarOpcion(int opcion, String... parametros) {
        try {
            switch (opcion) {
                case 1: // Mostrar todos los libros
                    return mostrarTodosLosLibros();
                case 2: // Mostrar solo disponibles
                    return mostrarSoloLibrosDisponibles();
                case 3: // Transferir libro
                    if (parametros.length >= 2) {
                        return transferirLibroSucursal(parametros[0], parametros[1]);
                    } else {
                        return "Faltan parámetros para transferir libro.";
                    }
                case 4: // Buscar por título
                    if (parametros.length >= 1) {
                        return buscarLibrosPor("titulo", parametros[0]);
                    } else {
                        return "Falta el título para buscar.";
                    }
                case 5: // Buscar por autor
                    if (parametros.length >= 1) {
                        return buscarLibrosPor("autor", parametros[0]);
                    } else {
                        return "Falta el autor para buscar.";
                    }
                case 6: // Buscar por año
                    if (parametros.length >= 1) {
                        return buscarLibrosPor("anio", parametros[0]);
                    } else {
                        return "Falta el año para buscar.";
                    }
                case 7: // Buscar por ISBN
                    if (parametros.length >= 1) {
                        return buscarLibrosPor("isbn", parametros[0]);
                    } else {
                        return "Falta el ISBN para buscar.";
                    }
                case 8: // Buscar por género
                    if (parametros.length >= 1) {
                        return buscarLibrosPor("genero", parametros[0]);
                    } else {
                        return "Falta el género para buscar.";
                    }
                case 9: // Buscar por sucursal
                    if (parametros.length >= 1) {
                        return buscarLibrosPor("sucursal", parametros[0]);
                    } else {
                        return "Falta el código de sucursal para buscar.";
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
     * Transfiere un libro entre sucursales. La transferencia implica actualizar
     * las listas de libros en las sucursales de origen y destino, así como la
     * referencia de sucursal dentro del objeto {@code Libro}.
     *
     * @param titulo El título del libro a transferir.
     * @param codigoDestino El código único de la sucursal de destino.
     * @return Un mensaje de éxito con detalles o un mensaje de error.
     * @throws IllegalArgumentException Si el libro no se encuentra, no está disponible,
     * la sucursal de destino no existe, o el libro ya está en destino.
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
     * Busca un libro por su título en la colección central.
     * La búsqueda es parcial e insensible a mayúsculas y minúsculas (case-insensitive).
     *
     * @param titulo El título (o parte del título) a buscar.
     * @return El primer objeto {@code Libro} que coincida, o {@code null} si no se encuentra.
     */
    private Libro buscarLibroPorTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            return null;
        }
        
        titulo = titulo.trim().toLowerCase();
        
        for (Libro libro : librosPorISBN.values()) {
            if (libro.getTitulo().toLowerCase().contains(titulo)) {
                return libro;
            }
        }
        return null;
    }

    /**
     * Muestra todos los libros existentes en el mapa central.
     *
     * @return Una cadena de texto con el listado completo y formateado del inventario.
     */
    private String mostrarTodosLosLibros() {
        StringBuilder sb = new StringBuilder();
        if (librosPorISBN.isEmpty()) {
            sb.append("No hay libros registrados en el sistema.");
        } else {
            sb.append("=== LISTADO DE TODOS LOS LIBROS ===\n");
            for (Libro libro : librosPorISBN.values()) {
                sb.append(formatearLibro(libro)).append("\n");
            }
        }
        return sb.toString();
    }

    /**
     * Genera una lista formateada de solo aquellos libros que están disponibles
     * para préstamo ({@code disponible} es {@code true}).
     *
     * @return Una cadena de texto con el listado de libros disponibles.
     */
    private String mostrarSoloLibrosDisponibles() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== LIBROS DISPONIBLES PARA PRÉSTAMO ===\n");
        boolean hayDisponibles = false;
        
        for (Libro libro : librosPorISBN.values()) {
            if (libro.isDisponible()) {
                sb.append(formatearLibro(libro)).append("\n");
                hayDisponibles = true;
            }
        }
        
        if (!hayDisponibles) {
            sb.append("No hay libros disponibles para préstamo en este momento.");
        }
        
        return sb.toString();
    }

    /**
     * Busca y filtra libros de la colección central que coincidan con un criterio específico.
     * La búsqueda es sensible a mayúsculas y minúsculas (case-insensitive) y parcial
     * para la mayoría de los campos.
     *
     * @param criterio El campo por el cual se desea buscar ("titulo", "autor", "anio", "isbn", "genero", "sucursal").
     * @param valor El valor a buscar dentro de ese campo.
     * @return Una cadena de texto con el listado de libros que cumplen con el criterio, o un mensaje de no encontrado.
     * @throws IllegalArgumentException Si el valor de búsqueda es nulo o si el criterio 'anio' no es un número.
     */
    private String buscarLibrosPor(String criterio, String valor) {
        StringBuilder sb = new StringBuilder();
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El valor de búsqueda es obligatorio.");
        }
        
        valor = valor.trim().toLowerCase();
        boolean libroEncontrado = false;
        
        sb.append("=== RESULTADOS DE BÚSQUEDA POR ").append(criterio.toUpperCase())
          .append(" '").append(valor).append("' ===\n");
        
        for (Libro libro : librosPorISBN.values()) {
            boolean coincide = false;
            
            switch (criterio) {
                case "titulo":
                    coincide = libro.getTitulo().toLowerCase().contains(valor);
                    break;
                case "autor":
                    coincide = libro.getAutor().toLowerCase().contains(valor);
                    break;
                case "anio":
                    try {
                        int anio = Integer.parseInt(valor);
                        coincide = libro.getAnio() == anio;
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("El año debe ser un número válido.");
                    }
                    break;
                case "isbn":
                    coincide = libro.getIsbn().toLowerCase().contains(valor);
                    break;
                case "genero":
                    coincide = libro.getGenero().toLowerCase().contains(valor);
                    break;
                case "sucursal":
                    if (libro.getSucursal() != null) {
                        coincide = libro.getSucursal().getCodigo().toLowerCase().contains(valor) ||
                                  libro.getSucursal().getNombre().toLowerCase().contains(valor);
                    }
                    break;
            }
            
            if (coincide) {
                sb.append(formatearLibro(libro)).append("\n");
                libroEncontrado = true;
            }
        }
        
        if (!libroEncontrado) {
            sb.append("No se encontraron libros que coincidan con el criterio de búsqueda.");
        }
        
        return sb.toString();
    }

    /**
     * Formatea la información clave de un objeto {@code Libro} en una cadena concisa
     * para su visualización en listados y resultados de búsqueda.
     *
     * @param libro El objeto {@code Libro} a formatear.
     * @return Una cadena formateada con los detalles esenciales del libro.
     */
    private String formatearLibro(Libro libro) {
        return String.format("• %s - %s (%d) | ISBN: %s | Género: %s | Sucursal: %s | Estado: %s",
                libro.getTitulo(),
                libro.getAutor(),
                libro.getAnio(),
                libro.getIsbn(),
                libro.getGenero(),
                libro.getSucursal() != null ? libro.getSucursal().getNombre() : "No asignada",
                libro.isDisponible() ? "Disponible" : "Prestado");
    }
    
    /**
     * Busca una sucursal en la lista de sucursales por su código único.
     *
     * @param codigo El código de la sucursal a buscar.
     * @return El objeto {@code Sucursal} si se encuentra, o {@code null} en caso contrario.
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