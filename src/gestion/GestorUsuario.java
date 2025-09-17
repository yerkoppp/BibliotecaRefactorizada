package gestion;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.regex.Pattern;

public class GestorUsuario {
    
    private ArrayList<Sucursal> sucursales;
    private HashMap<String, Usuario> usuariosPorRUT;
    private Scanner sc;
    
    public GestorUsuario(ArrayList<Sucursal> sucursales, HashMap<String, Usuario> usuariosPorRUT, Scanner sc) {
        this.sucursales = sucursales;
        this.usuariosPorRUT = usuariosPorRUT;
        this.sc = sc;
    }

    public String ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1: return registrarUsuario();
            case 2: return cambiarSucursalUsuario();
            case 3: return eliminarUsuario();
            case 4: return mostrarDatosUsuario();
            case 0: return "";
            default: return "Opción no válida. Por favor, intente de nuevo.";
        }
    }

    private String registrarUsuario() {
        StringBuilder sb = new StringBuilder();
        System.out.println("== REGISTRAR USUARIO ==");
        
        System.out.println("Ingrese el RUT del usuario (ej: 12345678-9):");
        String rut = sc.nextLine().trim().toUpperCase();
        if (!validarRut(rut) || usuariosPorRUT.containsKey(rut)) {
            sb.append("Error: RUT inválido o ya registrado.");
            return sb.toString();
        }
        
        System.out.println("Ingrese el nombre del usuario:");
        String nombre = sc.nextLine().trim();
        System.out.println("Ingrese la sucursal de afiliación (código):");
        String codigoSucursal = sc.nextLine().trim();

        Sucursal sucursalEncontrada = buscarSucursalPorCodigo(codigoSucursal);
        if (sucursalEncontrada == null) {
            sb.append("Error: Sucursal no encontrada.");
            return sb.toString();
        }

        Usuario nuevoUsuario = new Usuario(nombre, rut, sucursalEncontrada);
        sucursalEncontrada.getUsuariosAfiliados().add(nuevoUsuario);
        usuariosPorRUT.put(rut, nuevoUsuario);

        sb.append("Usuario registrado exitosamente:\n");
        sb.append(nuevoUsuario.toString());
        return sb.toString();
    }
    
    private String cambiarSucursalUsuario() {
        StringBuilder sb = new StringBuilder();
        System.out.println("== CAMBIAR SUCURSAL DE USUARIO ==");
        System.out.println("Ingrese RUT del usuario:");
        String rut = sc.nextLine().trim().toUpperCase();

        Usuario usuario = usuariosPorRUT.get(rut);
        if (usuario == null) {
            sb.append("Error: Usuario no encontrado.");
            return sb.toString();
        }

        System.out.println("Ingrese el código de la nueva sucursal:");
        String codigoNuevaSucursal = sc.nextLine().trim();
        Sucursal nuevaSucursal = buscarSucursalPorCodigo(codigoNuevaSucursal);

        if (nuevaSucursal == null) {
            sb.append("Error: Nueva sucursal no encontrada.");
            return sb.toString();
        }

        usuario.getSucursalAfiliacion().getUsuariosAfiliados().remove(usuario);
        nuevaSucursal.getUsuariosAfiliados().add(usuario);
        usuario.setSucursalAfiliacion(nuevaSucursal);

        sb.append("Sucursal de '").append(usuario.getNombre()).append("' cambiada a '").append(nuevaSucursal.getNombre()).append("'.");
        return sb.toString();
    }
    
    private String eliminarUsuario() {
        StringBuilder sb = new StringBuilder();
        System.out.println("== ELIMINAR USUARIO ==");
        System.out.println("Ingrese RUT del usuario a eliminar:");
        String rut = sc.nextLine().trim().toUpperCase();

        Usuario usuario = usuariosPorRUT.get(rut);
        if (usuario == null) {
            sb.append("Error: Usuario no encontrado.");
            return sb.toString();
        }

        if (!usuario.getLibrosPrestados().isEmpty()) {
            sb.append("Error: El usuario tiene préstamos activos y no puede ser eliminado.");
            return sb.toString();
        }

        usuario.getSucursalAfiliacion().getUsuariosAfiliados().remove(usuario);
        usuariosPorRUT.remove(rut);
        sb.append("Usuario '").append(usuario.getNombre()).append("' eliminado exitosamente.");
        return sb.toString();
    }
    
    private String mostrarDatosUsuario() {
        StringBuilder sb = new StringBuilder();
        System.out.println("== MOSTRAR DATOS DE USUARIO ==");
        System.out.println("Ingrese RUT del usuario:");
        String rut = sc.nextLine().trim().toUpperCase();
        
        Usuario usuario = usuariosPorRUT.get(rut);
        if (usuario == null) {
            sb.append("Error: Usuario no encontrado.");
            return sb.toString();
        }
        sb.append(usuario.toString());
        return sb.toString();
    }
    
    private boolean validarRut(String rut) {
        Pattern pattern = Pattern.compile("^\\d{7,8}-[\\dkK]$");
        return pattern.matcher(rut).matches();
    }
    
    private Sucursal buscarSucursalPorCodigo(String codigo) {
        for (Sucursal s : sucursales) {
            if (s.getCodigo().equalsIgnoreCase(codigo)) {
                return s;
            }
        }
        return null;
    }
}