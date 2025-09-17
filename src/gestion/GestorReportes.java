package biblioteca;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class GestorReportes {
    private ArrayList<Sucursal> sucursales;
    private ArrayList<Prestamo> prestamos;
    private Scanner sc;

    public GestorReportes(ArrayList<Sucursal> sucursales, ArrayList<Prestamo> prestamos, Scanner sc) {
        this.sucursales = sucursales;
        this.prestamos = prestamos;
        this.sc = sc;
    }

    public String ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1: return librosMasPrestadosPorSucursal();
            case 2: return usuariosConMasPrestamosActivos();
            case 3: return prestamosVencidos();
            case 4: return estadisticasGeneralesDelSistema();
            case 0: return "";
            default: return "Opción no válida. Por favor, intente de nuevo.";
        }
    }

    private String librosMasPrestadosPorSucursal() {
        StringBuilder sb = new StringBuilder();
        sb.append("== LIBROS MÁS PRESTADOS POR SUCURSAL ==\n");

        for (Sucursal sucursal : sucursales) {
            Map<Libro, Long> conteoPrestamos = prestamos.stream()
                    .filter(p -> p.getLibro().getSucursal().getCodigo().equals(sucursal.getCodigo()))
                    .collect(Collectors.groupingBy(Prestamo::getLibro, Collectors.counting()));

            sb.append("--- Sucursal: ").append(sucursal.getNombre()).append(" ---\n");
            if (conteoPrestamos.isEmpty()) {
                sb.append("No hay préstamos registrados para esta sucursal.\n");
            } else {
                conteoPrestamos.entrySet().stream()
                        .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                        .limit(5)
                        .forEach(entry -> sb.append(String.format("  - %s: %d préstamos\n", entry.getKey().getTitulo(), entry.getValue())));
            }
        }
        return sb.toString();
    }
    
    private String usuariosConMasPrestamosActivos() {
        StringBuilder sb = new StringBuilder();
        sb.append("== USUARIOS CON MÁS PRÉSTAMOS ACTIVOS ==\n");

        Map<Usuario, Long> conteoPrestamos = prestamos.stream()
                .filter(p -> p.getFechaDevolucion() == null)
                .collect(Collectors.groupingBy(Prestamo::getUsuario, Collectors.counting()));
        
        conteoPrestamos.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(5)
                .forEach(entry -> sb.append(String.format("  - %s: %d préstamos\n", entry.getKey().getNombre(), entry.getValue())));
                
        if (conteoPrestamos.isEmpty()) {
            sb.append("No hay préstamos activos.");
        }
        return sb.toString();
    }

    private String prestamosVencidos() {
        StringBuilder sb = new StringBuilder();
        sb.append("== PRÉSTAMOS VENCIDOS ==\n");
        boolean vencidosEncontrados = false;
        
        for (Prestamo prestamo : prestamos) {
            if (prestamo.getFechaDevolucion() == null && LocalDate.now().isAfter(prestamo.getFechaVencimiento())) {
                sb.append("  - ").append(prestamo.getUsuario().getNombre()).append(" - ").append(prestamo.getLibro().getTitulo()).append(" (Venció el: ").append(prestamo.getFechaVencimiento()).append(")\n");
                vencidosEncontrados = true;
            }
        }
        if (!vencidosEncontrados) {
            sb.append("No hay préstamos vencidos.");
        }
        return sb.toString();
    }
    
    private String estadisticasGeneralesDelSistema() {
        StringBuilder sb = new StringBuilder();
        sb.append("== ESTADÍSTICAS GENERALES ==\n");
        sb.append("=".repeat(60)).append("\n");

        long totalLibros = sucursales.stream().mapToLong(s -> s.getColeccion().size()).sum();
        long totalUsuarios = sucursales.stream().mapToLong(s -> s.getUsuariosAfiliados().size()).sum();
        
        long prestamosActivos = prestamos.stream().filter(p -> p.getFechaDevolucion() == null).count();
        long prestamosVencidos = prestamos.stream().filter(p -> p.getFechaDevolucion() == null && LocalDate.now().isAfter(p.getFechaVencimiento())).count();
        long prestamosDevueltos = prestamos.stream().filter(p -> p.getFechaDevolucion() != null).count();

        sb.append("   • Total de sucursales: ").append(sucursales.size()).append("\n");
        sb.append("   • Total de libros: ").append(totalLibros).append("\n");
        sb.append("   • Total de usuarios: ").append(totalUsuarios).append("\n");
        sb.append("   • Préstamos activos: ").append(prestamosActivos).append("\n");
        sb.append("   • Préstamos vencidos: ").append(prestamosVencidos).append("\n");
        sb.append("   • Préstamos devueltos: ").append(prestamosDevueltos).append("\n");
        sb.append("=".repeat(60));
        return sb.toString();
    }
}