package gestion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class GestorPrestamo {

    private ArrayList<Sucursal> sucursales;
    private ArrayList<Prestamo> prestamos;
    private HashMap<String, Usuario> usuariosPorRUT;
    private Scanner sc;

    public GestorPrestamo(ArrayList<Sucursal> sucursales, ArrayList<Prestamo> prestamos, HashMap<String, Usuario> usuariosPorRUT, Scanner sc) {
        this.sucursales = sucursales;
        this.prestamos = prestamos;
        this.usuariosPorRUT = usuariosPorRUT;
        this.sc = sc;
    }

    public String ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1: return prestarLibro();
            case 2: return devolverLibro();
            case 3: return extenderFechaPrestamo();
            case 4: return mostrarPrestamosActivosUsuario();
            case 0: return "";
            default: return "Opción no válida. Por favor, intente de nuevo.";
        }
    }

    private String prestarLibro() {
        StringBuilder sb = new StringBuilder();
        System.out.println("== PRESTAR LIBRO ==");

        System.out.println("Ingrese RUT de usuario:");
        String rutUsuario = sc.nextLine().trim().toUpperCase();

        if (usuariosPorRUT.get(rutUsuario) == null) {
            sb.append("Error: Usuario no encontrado.");
            return sb.toString();
        }

        Usuario usuario = usuariosPorRUT.get(rutUsuario);
        if (contarPrestamosActivos(usuario.getRut()) >= 5) {
            sb.append("Error: El usuario ya ha alcanzado el límite de 5 préstamos.");
            return sb.toString();
        }

        System.out.println("Ingrese título de libro a prestar:");
        String tituloLibro = sc.nextLine().trim();

        Libro libroEncontrado = buscarLibroPorTitulo(tituloLibro);
        if (libroEncontrado == null || !libroEncontrado.isDisponible()) {
            sb.append("Error: Libro no encontrado o no disponible para préstamo.");
            return sb.toString();
        }

        System.out.println("Ingrese nombre de la sucursal:");
        String nombreSucursal = sc.nextLine().trim();

        Sucursal sucursalLibro = libroEncontrado.getSucursal();
        if (sucursalLibro == null || !sucursalLibro.getNombre().equalsIgnoreCase(nombreSucursal)) {
            sb.append("Error: El libro no se encuentra en la sucursal indicada.");
            return sb.toString();
        }
        
        LocalDate fechaVencimiento = LocalDate.now().plusDays(7);
        Prestamo nuevoPrestamo = new Prestamo(usuario, libroEncontrado, LocalDate.now(), fechaVencimiento);
        prestamos.add(nuevoPrestamo);
        libroEncontrado.setDisponible(false);

        sb.append("Préstamo realizado exitosamente.\n");
        sb.append("  - Usuario: ").append(usuario.getNombre()).append("\n");
        sb.append("  - Libro: ").append(libroEncontrado.getTitulo()).append(" de ").append(libroEncontrado.getAutor()).append("\n");
        sb.append("  - Vence: ").append(nuevoPrestamo.getFechaVencimiento()).append("\n");
        
        return sb.toString();
    }
    
    private String devolverLibro() {
        StringBuilder sb = new StringBuilder();
        System.out.println("== DEVOLVER LIBRO ==");
        System.out.println("Ingrese RUT del usuario:");
        String rutUsuario = sc.nextLine().trim().toUpperCase();
        System.out.println("Ingrese el título del libro a devolver:");
        String tituloLibro = sc.nextLine().trim();

        Prestamo prestamoEncontrado = buscarPrestamoActivo(rutUsuario, tituloLibro);

        if (prestamoEncontrado == null) {
            sb.append("Error: No se encontró un préstamo activo para ese usuario y libro.");
            return sb.toString();
        }

        prestamoEncontrado.setFechaDevolucion(LocalDate.now());
        prestamoEncontrado.getLibro().setDisponible(true);
        sb.append("Devolución realizada exitosamente.\n");
        sb.append("  - Usuario: ").append(prestamoEncontrado.getUsuario().getNombre()).append("\n");
        sb.append("  - Libro: ").append(prestamoEncontrado.getLibro().getTitulo()).append("\n");
        sb.append("  - Fecha de devolución: ").append(prestamoEncontrado.getFechaDevolucion());

        return sb.toString();
    }
    
    private String extenderFechaPrestamo() {
        StringBuilder sb = new StringBuilder();
        System.out.println("== EXTENDER FECHA DE PRÉSTAMO ==");
        System.out.println("Ingrese RUT del usuario:");
        String rutUsuario = sc.nextLine().trim().toUpperCase();
        System.out.println("Ingrese el título del libro del préstamo a extender:");
        String tituloLibro = sc.nextLine().trim();

        Prestamo prestamoEncontrado = buscarPrestamoActivo(rutUsuario, tituloLibro);

        if (prestamoEncontrado == null) {
            sb.append("Error: No se encontró un préstamo activo para ese usuario y libro.");
            return sb.toString();
        }

        LocalDate nuevaFechaVencimiento = prestamoEncontrado.getFechaVencimiento().plusDays(7);
        prestamoEncontrado.setFechaVencimiento(nuevaFechaVencimiento);
        sb.append("Fecha de vencimiento extendida exitosamente.\n");
        sb.append("  - Usuario: ").append(prestamoEncontrado.getUsuario().getNombre()).append("\n");
        sb.append("  - Libro: ").append(prestamoEncontrado.getLibro().getTitulo()).append("\n");
        sb.append("  - Nueva fecha de vencimiento: ").append(nuevaFechaVencimiento);
        return sb.toString();
    }
    
    private String mostrarPrestamosActivosUsuario() {
        StringBuilder sb = new StringBuilder();
        System.out.println("== MOSTRAR PRÉSTAMOS ACTIVOS POR USUARIO ==");
        System.out.println("Ingrese RUT del usuario:");
        String rutUsuario = sc.nextLine().trim().toUpperCase();

        Usuario usuario = usuariosPorRUT.get(rutUsuario);
        if (usuario == null) {
            sb.append("Error: Usuario no encontrado.");
            return sb.toString();
        }

        sb.append("Préstamos activos para el usuario ").append(usuario.getNombre()).append(":\n");
        boolean prestamosEncontrados = false;
        for (Prestamo prestamo : prestamos) {
            if (prestamo.getUsuario().equals(usuario) && prestamo.getFechaDevolucion() == null) {
                sb.append("  - Libro: ").append(prestamo.getLibro().getTitulo()).append(", Vence: ").append(prestamo.getFechaVencimiento()).append("\n");
                prestamosEncontrados = true;
            }
        }

        if (!prestamosEncontrados) {
            sb.append("No se encontraron préstamos activos para este usuario.");
        }
        return sb.toString();
    }

    private int contarPrestamosActivos(String rutUsuario) {
        int contador = 0;
        for (Prestamo prestamo : prestamos) {
            if (prestamo.getUsuario().getRut().equalsIgnoreCase(rutUsuario) && prestamo.getFechaDevolucion() == null) {
                contador++;
            }
        }
        return contador;
    }

    private Libro buscarLibroPorTitulo(String tituloLibro) {
        for (Sucursal sucursal : sucursales) {
            for (Libro libro : sucursal.getColeccion()) {
                if (libro.getTitulo().equalsIgnoreCase(tituloLibro) && libro.isDisponible()) {
                    return libro;
                }
            }
        }
        return null;
    }
    
    private Prestamo buscarPrestamoActivo(String rutUsuario, String tituloLibro) {
        for (Prestamo prestamo : prestamos) {
            if (prestamo.getUsuario().getRut().equalsIgnoreCase(rutUsuario) && 
                prestamo.getLibro().getTitulo().equalsIgnoreCase(tituloLibro) && 
                prestamo.getFechaDevolucion() == null) {
                return prestamo;
            }
        }
        return null;
    }
}