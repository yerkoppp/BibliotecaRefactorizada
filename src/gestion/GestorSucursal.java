package biblioteca;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class GestorSucursal {
    private ArrayList<Sucursal> sucursales;
    private HashMap<String, Sucursal> sucursalesPorCodigo;
    private Scanner sc;

    public GestorSucursal(ArrayList<Sucursal> sucursales, HashMap<String, Sucursal> sucursalesPorCodigo, Scanner sc) {
        this.sucursales = sucursales;
        this.sucursalesPorCodigo = sucursalesPorCodigo;
        this.sc = sc;
    }

    public String ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1: return crearNuevaSucursal();
            case 2: return eliminarSucursal();
            case 3: return mostrarTodasSucursales();
            case 0: return "";
            default: return "Opción no válida. Por favor, intente de nuevo.";
        }
    }
    
    private String crearNuevaSucursal() {
        StringBuilder sb = new StringBuilder();
        System.out.println("== CREAR SUCURSAL ==");
        System.out.println("Ingrese código de la sucursal:");
        String codigo = sc.nextLine().trim();

        if (sucursalesPorCodigo.containsKey(codigo)) {
            sb.append("Error: Ya existe una sucursal con el código '").append(codigo).append("'.");
            return sb.toString();
        }
        
        System.out.println("Ingrese nombre de la sucursal:");
        String nombre = sc.nextLine().trim();
        System.out.println("Ingrese dirección de la sucursal:");
        String direccion = sc.nextLine().trim();

        Sucursal nuevaSucursal = new Sucursal(nombre, direccion, codigo);
        sucursales.add(nuevaSucursal);
        sucursalesPorCodigo.put(codigo, nuevaSucursal);

        sb.append("Sucursal '").append(nombre).append("' creada exitosamente con el código '").append(codigo).append("'.");
        return sb.toString();
    }
    
    private String eliminarSucursal() {
        StringBuilder sb = new StringBuilder();
        System.out.println("== ELIMINAR SUCURSAL ==");
        System.out.println("Ingrese el código de la sucursal a eliminar:");
        String codigo = sc.nextLine().trim();
        
        Sucursal sucursalAEliminar = sucursalesPorCodigo.get(codigo);
        if (sucursalAEliminar == null) {
            sb.append("Error: La sucursal con el código '").append(codigo).append("' no existe.");
            return sb.toString();
        }
        
        if (!sucursalAEliminar.getColeccion().isEmpty()) {
            sb.append("Error: La sucursal '").append(sucursalAEliminar.getNombre()).append("' tiene libros y no puede ser eliminada.");
            return sb.toString();
        }
        
        if (!sucursalAEliminar.getUsuariosAfiliados().isEmpty()) {
            sb.append("Error: La sucursal '").append(sucursalAEliminar.getNombre()).append("' tiene usuarios afiliados y no puede ser eliminada.");
            return sb.toString();
        }
        
        sucursales.remove(sucursalAEliminar);
        sucursalesPorCodigo.remove(codigo);
        
        sb.append("Sucursal '").append(sucursalAEliminar.getNombre()).append("' eliminada exitosamente.");
        return sb.toString();
    }

    private String mostrarTodasSucursales() {
        StringBuilder sb = new StringBuilder();
        sb.append("== SUCURSALES REGISTRADAS ==\n");
        if (sucursales.isEmpty()) {
            sb.append("No hay sucursales creadas.");
        } else {
            sb.append(String.format("%s\t| %s\t | %s%n", "Código", "Nombre sucursal", "Direccion"));
            for (Sucursal sucursal : sucursales) {
                sb.append(String.format("%s\t| %s\t | %s%n", sucursal.getCodigo(), sucursal.getNombre(), sucursal.getDireccion()));
            }
        }
        return sb.toString();
    }
}