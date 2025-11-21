/**
 * @author Yerko
 * @version 1.5
 */
package gestion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * La clase GestorReportes se encarga de generar informes y estadísticas
 * sobre la actividad de la biblioteca, como los préstamos y la situación del inventario.
 * Su propósito es leer datos, no modificarlos, por lo que devuelve Strings con los
 * resultados en lugar de lanzar excepciones, siguiendo el principio de diseño de reportes.
 *
 */
public class GestorReportes {

	/**
     * Lista de todas las sucursales del sistema, utilizada para reportes
     * que requieren filtrar o agrupar datos por sucursal (ej. Libros más prestados por sucursal).
     */
    private ArrayList<Sucursal> sucursales;
    
    /**
     * Lista de todos los préstamos registrados en el sistema (activos e históricos).
     * Es la fuente principal de datos para todos los informes estadísticos.
     */
    private ArrayList<Prestamo> prestamos;

    /**
     * Constructor de la clase GestorReportes.
     * Inicializa el gestor con las fuentes de datos principales del sistema.
     *
     * @param sucursales La lista principal de sucursales del sistema.
     * @param prestamos La lista de todos los préstamos registrados (historial completo).
     */
    public GestorReportes(ArrayList<Sucursal> sucursales, ArrayList<Prestamo> prestamos) {
        this.sucursales = sucursales;
        this.prestamos = prestamos;
    }

    /**
     * Ejecuta una opción de reporte basada en el número proporcionado.
     * Este método actúa como el despachador central del menú de reportes.
     *
     * <p>Mapeo de opciones:</p>
     * <ul>
     * <li>1: {@link #librosMasPrestadosPorSucursal()}</li>
     * <li>2: {@link #usuariosConMasPrestamosActivos()}</li>
     * <li>3: {@link #prestamosVencidos()}</li>
     * <li>4: {@link #estadisticasGeneralesDelSistema()}</li>
     * <li>0: Salir (retorna cadena vacía)</li>
     * </ul>
     *
     * @param opcion El número del reporte a generar.
     * @return Una cadena que contiene el reporte solicitado o un mensaje de error si la opción es inválida.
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
     * Utiliza la API Stream de Java para agrupar, contar y limitar los resultados.
     * El conteo incluye todos los préstamos (activos e históricos) para cada libro.
     *
     * @return Un String con el reporte formateado, mostrando el título del libro y el número de veces que ha sido prestado por sucursal.
     */
    private String librosMasPrestadosPorSucursal() {
        StringBuilder sb = new StringBuilder();
        sb.append("== LIBROS MÁS PRESTADOS POR SUCURSAL ==\n");
        for (Sucursal sucursal : sucursales) {
            sb.append("\nSucursal: ").append(sucursal.getNombre()).append("\n");
            
            Map<Libro, Long> conteoPrestamos = prestamos.stream()
                .filter(p -> p.getSucursal() != null && p.getSucursal().equals(sucursal))
                .collect(Collectors.groupingBy(Prestamo::getLibroPrestado, Collectors.counting()));
            
            conteoPrestamos.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(5)
                .forEach(entry -> sb.append(String.format("  - %s (Prestado %d veces)\n", entry.getKey().getTitulo(), entry.getValue())));
        }
        return sb.toString();
    }

    /**
     * Genera un reporte de los 5 usuarios con la mayor cantidad de préstamos activos.
     * Se considera un préstamo 'activo' si la fecha de devolución es nula.
     *
     * @return Un String con el reporte formateado, mostrando el nombre, RUT y el número de préstamos activos de los 5 usuarios principales.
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
     * Genera un reporte de todos los préstamos que actualmente están vencidos.
     * Un préstamo está vencido si no tiene fecha de devolución y su fecha de vencimiento es anterior a la fecha actual.
     *
     * @return Un String con el listado de préstamos vencidos, incluyendo el usuario, el libro y la fecha de vencimiento original. Si no hay, retorna un mensaje de no hay vencidos.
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
                        prestamo.getLibroPrestado().getTitulo(),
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
     * Genera un reporte con estadísticas generales del sistema de biblioteca.
     * Este reporte proporciona un resumen de las métricas clave del sistema.
     *
     * @return Un String con las estadísticas formateadas, incluyendo el total de sucursales, total de préstamos (históricos), préstamos activos y préstamos vencidos.
     */
    private String estadisticasGeneralesDelSistema() {
    	StringBuilder sb = new StringBuilder();
        sb.append("== ESTADÍSTICAS GENERALES DEL SISTEMA ==\n");
        sb.append("Total de sucursales: ").append(sucursales.size()).append("\n");
        sb.append("Total de préstamos: ").append(prestamos.size()).append("\n");
        
        // Conteo de préstamos activos (sin fecha de devolución)
        long prestamosActivos = prestamos.stream().filter(p -> p.getFechaDevolucion() == null).count();
        sb.append("Préstamos activos: ").append(prestamosActivos).append("\n");
        
        // Conteo de préstamos vencidos (activos y con fecha de vencimiento pasada)
        long prestamosVencidos = prestamos.stream()
            .filter(p -> p.getFechaDevolucion() == null && p.getFechaVencimiento().isBefore(LocalDate.now()))
            .count();
        sb.append("Préstamos vencidos: ").append(prestamosVencidos).append("\n");
        
        return sb.toString();
    }
}