package gestion;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class GestorLibro {

    private ArrayList<Sucursal> sucursales;
    private HashMap<String, Libro> librosPorISBN;
    private Scanner sc;

    public GestorLibro(ArrayList<Sucursal> sucursales, HashMap<String, Libro> librosPorISBN, Scanner sc) {
        this.sucursales = sucursales;
        this.librosPorISBN = librosPorISBN;
        this.sc = sc;
    }


	public String ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1: return transferirLibroSucursal();
            case 2: return mostrarTodosLosLibros();
            case 3: return mostrarLibrosPor();
            case 0: return "";
            default: return "Opción no válida. Por favor, intente de nuevo.";
        }
    }

    private String transferirLibroSucursal() {
        StringBuilder sb = new StringBuilder();
        System.out.println("== TRANSFERIR LIBRO ==");
        System.out.println("Ingrese ISBN del libro a transferir:");
        String isbn = sc.nextLine().trim();

        Libro libro = librosPorISBN.get(isbn);
        if (libro == null) {
            sb.append("Error: Libro no encontrado.");
            return sb.toString();
        }
        
        System.out.println("Ingrese el código de la sucursal de destino:");
        String codigoDestino = sc.nextLine().trim();
        Sucursal sucursalDestino = buscarSucursalPorCodigo(codigoDestino);

        if (sucursalDestino == null) {
            sb.append("Error: Sucursal de destino no encontrada.");
            return sb.toString();
        }

        if (!libro.isDisponible()) {
            sb.append("Error: El libro está prestado y no se puede transferir.");
            return sb.toString();
        }

        Sucursal sucursalOrigen = libro.getSucursal();
        if (sucursalOrigen.getColeccion().remove(libro)) {
            sucursalDestino.getColeccion().add(libro);
            libro.setSucursal(sucursalDestino);
            sb.append(String.format("Libro '%s' transferido exitosamente de sucursal '%s' a sucursal '%s'.%n",
                    libro.getTitulo(), sucursalOrigen.getNombre(), sucursalDestino.getNombre()));
        } else {
            sb.append("Error: No se pudo transferir el libro. Verifique los datos.");
        }
        return sb.toString();
    }

    private String mostrarTodosLosLibros() {
        StringBuilder sb = new StringBuilder();
        if (librosPorISBN.isEmpty()) {
            sb.append("No hay libros registrados en el sistema.");
            return sb.toString();
        }
        sb.append(String.format("%s\t| %s\t | %s\t | %s%n", "Título", "Autor", "ISBN", "Sucursal"));
        for (Libro libro : librosPorISBN.values()) {
            sb.append(String.format("%s\t| %s\t | %s\t | %s%n", libro.getTitulo(), libro.getAutor(), libro.getIsbn(), libro.getSucursal().getNombre()));
        }
        return sb.toString();
    }
    
    private String mostrarLibrosPor() {
        StringBuilder sb = new StringBuilder();
        System.out.println("== BUSCAR LIBROS POR ==");
        System.out.println("1. Título");
        System.out.println("2. Autor");
        System.out.println("Ingrese su opción:");
        int opcion = Integer.parseInt(sc.nextLine());

        String atributo = "";
        String valor = "";

        switch (opcion) {
            case 1: atributo = "título"; break;
            case 2: atributo = "autor"; break;
            default: return "Opción no válida.";
        }
        
        System.out.println("Ingrese el " + atributo + " a buscar:");
        valor = sc.nextLine().trim().toLowerCase();

        boolean libroEncontrado = false;
        sb.append("Resultados de la búsqueda por ").append(atributo).append(" '").append(valor).append("':\n");
        for (Libro libro : librosPorISBN.values()) {
            if ((opcion == 1 && libro.getTitulo().toLowerCase().contains(valor)) ||
                (opcion == 2 && libro.getAutor().toLowerCase().contains(valor))) {
                sb.append(libro.toString()).append("\n");
                libroEncontrado = true;
            }
        }

        if (!libroEncontrado) {
            sb.append("No se encontraron libros con ese ").append(atributo).append(" en ninguna sucursal.");
        }
        return sb.toString();
    }

    private Sucursal buscarSucursalPorCodigo(String codigo) {
        for (Sucursal s : sucursales) {
            if (s.getCodigo().equalsIgnoreCase(codigo)) {
                return s;
            }
        }
        return null;
    }
    
    //Manual
    
	/**
	 * Método auxiliar para actualizar los HashMaps cuando se agrega un libro
	 */
	private void actualizarMapaLibros(Libro libro) {
		librosPorISBN.put(libro.getIsbn().toUpperCase(), libro);
	}
}


