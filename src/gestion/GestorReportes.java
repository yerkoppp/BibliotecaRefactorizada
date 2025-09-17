
package gestion;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;

public class GestorReportes {
    private ArrayList<Prestamo> prestamos;
    private ArrayList<Usuario> usuarios;
    private ArrayList<Sucursal> sucursales;

    public GestorReportes(ArrayList<Prestamo> prestamos, ArrayList<Sucursal> sucursales) {
        this.prestamos = prestamos;
        this.sucursales = sucursales;
    }
    
    // Método para generar el reporte de libros más prestados por sucursal
    public String librosMasPrestadosPorSucursal() {
        StringBuilder reporte = new StringBuilder("--- LIBROS MÁS PRESTADOS POR SUCURSAL ---\n");
        if (prestamos.isEmpty()) {
            reporte.append("No hay préstamos registrados para generar el reporte.\n");
            return reporte.toString();
        }

        for (Sucursal sucursal : sucursales) {
			reporte.append("\n--- " + sucursal.getNombre() + " ---\n");

			// Contar préstamos por libro en esta sucursal
			HashMap<String, Integer> contadorLibros = new HashMap<>();

			for (Prestamo prestamo : prestamos) {
				if (prestamo.getSucursal().getCodigo().equals(sucursal.getCodigo())) {
					String tituloLibro = prestamo.getLibroPrestado().getTitulo();
					contadorLibros.put(tituloLibro, contadorLibros.getOrDefault(tituloLibro, 0) + 1);
				}
			}

			if (contadorLibros.isEmpty()) {
				reporte.append("No hay préstamos registrados en esta sucursal.\n");
				continue;
			}

			// Ordenar y mostrar top 5
			contadorLibros.entrySet().stream().sorted(Map.Entry.<String, Integer>comparingByValue().reversed()).limit(5)
					.forEach(entry -> {
						reporte.append("  " + entry.getKey() + " - " + entry.getValue() + " préstamos\n");
					});
		}
        
        return reporte.toString();
        
       /* Map<String, Map<String, Long>> conteoPorSucursal = prestamos.stream()
            .collect(Collectors.groupingBy(
                p -> p.getSucursal().getNombre(),
                Collectors.groupingBy(p -> p.getLibroPrestado().getTitulo(), Collectors.counting())
            ));

        conteoPorSucursal.forEach((nombreSucursal, librosPorSucursal) -> {
            reporte.append("\nSucursal: ").append(nombreSucursal).append("\n");
            librosPorSucursal.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(5)
                .forEach(e -> reporte.append(String.format("  - %s: %d préstamos\n", e.getKey(), e.getValue())));
        });
        return reporte.toString();*/
    }
    
    // Método para generar el reporte de usuarios con más préstamos activos
    public String usuariosConMasPrestamosActivos() {
        StringBuilder reporte = new StringBuilder("\n=== USUARIOS CON MÁS PRÉSTAMOS ACTIVOS ===\n");
        
        HashMap<String, Integer> contadorUsuarios = new HashMap<>();
        HashMap<String, String> nombresUsuarios = new HashMap<>();

        for (Prestamo prestamo : prestamos) {
            if (prestamo.getFechaDevolucion() == null) {
                String rutUsuario = prestamo.getUsuario().getRut();
                contadorUsuarios.put(rutUsuario, contadorUsuarios.getOrDefault(rutUsuario, 0) + 1);
                nombresUsuarios.put(rutUsuario, prestamo.getUsuario().getNombre());
            }
        }

        if (contadorUsuarios.isEmpty()) {
            reporte.append("No hay préstamos activos en el sistema.\n");
            return reporte.toString();
        }
        
        int totalPrestamosActivos = contadorUsuarios.values().stream().mapToInt(Integer::intValue).sum();
        double promedioPrestamos = (double) totalPrestamosActivos / contadorUsuarios.size();
        
        int maxPrestamos = contadorUsuarios.values().stream().mapToInt(Integer::intValue).max().orElse(0);

        reporte.append("📈 Estadísticas de Préstamos:\n");
        reporte.append(String.format("  • Promedio préstamos por usuario: %.2f\n", promedioPrestamos));
        reporte.append("  • Máximo préstamos por usuario: " + maxPrestamos + "\n");
        reporte.append("\n");

        reporte.append(String.format("%-12s %-20s %-15s%n", "RUT", "Nombre", "Préstamos Activos"));
        reporte.append("-".repeat(50) + "\n");

        contadorUsuarios.entrySet().stream().sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
            .forEach(entry -> {
                reporte.append(String.format("%-12s %-20s %-15d%n", entry.getKey(), nombresUsuarios.get(entry.getKey()), entry.getValue()));
            });
            
        return reporte.toString();
    }

    
    // Aquí irían los demás métodos de reportes, siguiendo la misma lógica:
    // public String prestamosVencidos() { ... }
    // public String estadisticasGeneralesDelSistema() { ... }
}