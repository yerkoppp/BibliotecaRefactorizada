/**
 * La clase GestorReportes se encarga de generar informes y estadísticas
 * sobre la actividad de la biblioteca, como los préstamos y la situación del inventario.
 * Su propósito es leer datos, no modificarlos, por lo que devuelve Strings con los
 * resultados en lugar de lanzar excepciones.
 */
package gestion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;
import java.util.stream.Collectors;

public class GestorReportes {
    private ArrayList<Sucursal> sucursales;
    private ArrayList<Prestamo> prestamos;

    /**
     * Constructor de la clase GestorReportes.
     *
     * @param sucursales La lista principal de sucursales del sistema.
     * @param prestamos La lista de todos los préstamos registrados.
     */
    public GestorReportes(ArrayList<Sucursal> sucursales, ArrayList<Prestamo> prestamos) {
        this.sucursales = sucursales;
        this.prestamos = prestamos;
    }

    /**
     * Ejecuta una opción de reporte basada en el número proporcionado.
     *
     * @param opcion El número del reporte a generar.
     * @return Una cadena que contiene el reporte solicitado.
     */
    public String ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                return librosMasPrestadosPorSucursal();
            case 2:
                return usuariosConMasPrestamosActivos();
            case 3:
                return prestamosVencidos();
            case 4:
                return estadisticasGeneralesDelSistema();
            case 0:
                return "";
            default:
                return "Opción de reporte no válida. Por favor, intente de nuevo.";
        }
    }
    
    /**
     * Genera un reporte de los 5 libros más prestados por cada sucursal.
     *
     * @return Un String con el reporte formateado.
     */
    private String librosMasPrestadosPorSucursal() {
        StringBuilder sb = new StringBuilder();
        sb.append("== LIBROS MÁS PRESTADOS POR SUCURSAL ==\n");
        for (Sucursal sucursal : sucursales) {
            sb.append("\nSucursal: ").append(sucursal.getNombre()).append("\n");
            
            Map<Libro, Long> conteoPrestamos = prestamos.stream()
                .filter(p -> p.getSucursal() != null && p.getSucursal().equals(sucursal))
                .collect(Collectors.groupingBy(Prestamo::getLibro, Collectors.counting()));
            
            conteoPrestamos.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(5)
                .forEach(entry -> sb.append(String.format("  - %s (Prestado %d veces)\n", entry.getKey().getTitulo(), entry.getValue())));
        }
        return sb.toString();
    }

    /**
     * Genera un reporte de los 5 usuarios con más préstamos activos.
     *
     * @return Un String con el reporte formateado.
     */
    private String usuariosConMasPrestamosActivos() {
        StringBuilder sb = new StringBuilder();
        sb.append("== USUARIOS CON MÁS PRÉSTAMOS ACTIVOS ==\n");
        Map<Usuario, Long> conteoPrestamos = prestamos.stream()
            .filter(p -> p.getFechaDevolucion() == null)
            .collect(Collectors.groupingBy(Prestamo::getUsuario, Collectors.counting()));
        
        conteoPrestamos.entrySet().stream()
            .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
            .limit(5)
            .forEach(entry -> sb.append(String.format("  - %s (RUT: %s) con %d préstamos activos\n",
                    entry.getKey().getNombre(), entry.getKey().getRut(), entry.getValue())));

        return sb.toString();
    }

    /**
     * Genera un reporte de los préstamos vencidos.
     *
     * @return Un String con el reporte formateado.
     */
    private String prestamosVencidos() {
        StringBuilder sb = new StringBuilder();
        sb.append("== PRÉSTAMOS VENCIDOS ==\n");
        LocalDate hoy = LocalDate.now();
        boolean hayVencidos = false;
        for (Prestamo prestamo : prestamos) {
            if (prestamo.getFechaDevolucion() == null && prestamo.getFechaVencimiento().isBefore(hoy)) {
                sb.append(String.format("  - Usuario: %s, Libro: %s, Vencido el: %s\n",
                        prestamo.getUsuario().getNombre(),
                        prestamo.getLibro().getTitulo(),
                        prestamo.getFechaVencimiento()));
                hayVencidos = true;
            }
        }
        if (!hayVencidos) {
            sb.append("No hay préstamos vencidos.\n");
        }
        return sb.toString();
    }

    /**
     * Genera un reporte con estadísticas generales del sistema.
     *
     * @return Un String con el reporte formateado.
     */
    private String estadisticasGeneralesDelSistema() {
        StringBuilder sb = new StringBuilder();
        sb.append("== ESTADÍSTICAS GENERALES DEL SISTEMA ==\n");
        sb.append("Total de sucursales: ").append(sucursales.size()).append("\n");
        sb.append("Total de préstamos: ").append(prestamos.size()).append("\n");
        long prestamosActivos = prestamos.stream().filter(p -> p.getFechaDevolucion() == null).count();
        sb.append("Préstamos activos: ").append(prestamosActivos).append("\n");
        long prestamosVencidos = prestamos.stream().filter(p -> p.getFechaDevolucion() == null && p.getFechaVencimiento().isBefore(LocalDate.now())).count();
        sb.append("Préstamos vencidos: ").append(prestamosVencidos).append("\n");
        return sb.toString();
    }
}