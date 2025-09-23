/**
 * La clase GestorUsuario se encarga de las operaciones de negocio
 * relacionadas con la gestión de usuarios, como el registro, la
 * modificación y la eliminación.
 */
package gestion;

import java.util.ArrayList;
import java.util.HashMap;

public class GestorUsuario {
    
    private ArrayList<Sucursal> sucursales;
    private HashMap<String, Usuario> usuariosPorRUT;
    
    /**
     * Constructor de la clase GestorUsuario.
     *
     * @param sucursales Una lista de sucursales disponibles.
     * @param usuariosPorRUT Un mapa para almacenar los usuarios por su RUT.
     */
    public GestorUsuario(ArrayList<Sucursal> sucursales, HashMap<String, Usuario> usuariosPorRUT) {
        this.sucursales = sucursales;
        this.usuariosPorRUT = usuariosPorRUT;
    }

    /**
     * Ejecuta una opción de gestión de usuario basada en un número y parámetros.
     *
     * @param opcion El número de la opción a ejecutar.
     * @param parametros Los datos necesarios para la operación.
     * @return Un mensaje que indica el resultado de la operación.
     */
    public String ejecutarOpcion(int opcion, String... parametros) {
        switch (opcion) {
            case 1:
                if (parametros.length >= 3) {
                    return registrarUsuario(parametros[0], parametros[1], parametros[2]);
                } else {
                    return "Faltan parámetros para registrar usuario.";
                }
            case 2:
                if (parametros.length >= 2) {
                    return cambiarSucursalUsuario(parametros[0], parametros[1]);
                } else {
                    return "Faltan parámetros para cambiar sucursal.";
                }
            case 3:
                if (parametros.length >= 1) {
                    return eliminarUsuario(parametros[0]);
                } else {
                    return "Falta el RUT para eliminar usuario.";
                }
            case 4:
                if (parametros.length >= 1) {
                    return mostrarDatosUsuario(parametros[0]);
                } else {
                    return "Falta el RUT para mostrar datos de usuario.";
                }
            case 0:
                return "";
            default:
                return "Opción no válida. Por favor, intente de nuevo.";
        }
    }

    /**
     * Registra un nuevo usuario en el sistema.
     *
     * @param rut El RUT del usuario a registrar.
     * @param nombre El nombre del usuario.
     * @param codigoSucursal El código de la sucursal de afiliación.
     * @return Un mensaje con el resultado del registro.
     */
    public String registrarUsuario(String rut, String nombre, String codigoSucursal) {
        StringBuilder sb = new StringBuilder();
        if (rut == null || rut.trim().isEmpty() || nombre == null || nombre.trim().isEmpty() || codigoSucursal == null || codigoSucursal.trim().isEmpty()) {
            sb.append("Error: Todos los campos son obligatorios.");
            return sb.toString();
        }
        rut = rut.trim().toUpperCase();
        if (usuariosPorRUT.containsKey(rut)) {
            sb.append("Error: RUT ya registrado.");
            return sb.toString();
        }
        
        Sucursal sucursalEncontrada = buscarSucursalPorCodigo(codigoSucursal.trim());
        if (sucursalEncontrada == null) {
            sb.append("Error: Sucursal no encontrada.");
            return sb.toString();
        }
        
        try {
        	rut = ValidadorRUT.normalizarRut(rut);
        	if (!ValidadorRUT.esRutValido(rut)) {
        	    throw new IllegalArgumentException("RUT inválido. Formato esperado: 12345678-9 o 12345678-K");
        	}
            Usuario nuevoUsuario = new Usuario(nombre.trim(), rut, null, null);
            
            // El método afiliarUsuario ya maneja la lógica de agregar el usuario a la sucursal
            sucursalEncontrada.afiliarUsuario(nuevoUsuario);
            usuariosPorRUT.put(rut, nuevoUsuario);
            
            sb.append("Usuario registrado exitosamente.\n");
            sb.append("  - RUT: ").append(rut).append("\n");
            sb.append("  - Nombre: ").append(nombre.trim()).append("\n");
            sb.append("  - Sucursal: ").append(sucursalEncontrada.getNombre());
            return sb.toString();
        } catch (IllegalArgumentException e) {
            // Captura la excepción si el RUT es inválido
            return "Error: " + e.getMessage();
        }
    }
    
    /**
     * Cambia la sucursal de afiliación de un usuario.
     *
     * @param rut El RUT del usuario a modificar.
     * @param codigoNuevaSucursal El código de la nueva sucursal.
     * @return Un mensaje con el resultado del cambio.
     */
    public String cambiarSucursalUsuario(String rut, String codigoNuevaSucursal) {
        StringBuilder sb = new StringBuilder();
        if (rut == null || rut.trim().isEmpty() || codigoNuevaSucursal == null || codigoNuevaSucursal.trim().isEmpty()) {
            sb.append("Error: Todos los campos son obligatorios.");
            return sb.toString();
        }
        rut = ValidadorRUT.normalizarRut(rut);
        if (!ValidadorRUT.esRutValido(rut)) {
            return "Error: RUT inválido. Formato esperado: 12345678-9 o 12345678-K";
        }
        Usuario usuario = usuariosPorRUT.get(rut);
        if (usuario == null) {
            sb.append("Error: Usuario no encontrado.");
            return sb.toString();
        }
        Sucursal nuevaSucursal = buscarSucursalPorCodigo(codigoNuevaSucursal.trim());
        if (nuevaSucursal == null) {
            sb.append("Error: Nueva sucursal no encontrada.");
            return sb.toString();
        }
        
        // La lógica de desvincular el usuario de la sucursal anterior se maneja
        // implícitamente al afiliarlo a la nueva sucursal,
        // ya que la clase Sucursal lo gestiona por sí misma.
        
        try {
            if (usuario.getSucursalAfiliada() != null) {
                usuario.getSucursalAfiliada().getUsuariosAfiliados().remove(usuario);
            }
            nuevaSucursal.afiliarUsuario(usuario);
            
            sb.append("Sucursal de '").append(usuario.getNombre()).append("' cambiada a '").append(nuevaSucursal.getNombre()).append("'.");
            return sb.toString();
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }
    
    /**
     * Elimina un usuario del sistema.
     *
     * @param rut El RUT del usuario a eliminar.
     * @return Un mensaje con el resultado de la eliminación.
     */
    public String eliminarUsuario(String rut) {
        StringBuilder sb = new StringBuilder();
        if (rut == null || rut.trim().isEmpty()) {
            sb.append("Error: El RUT no puede estar vacío.");
            return sb.toString();
        }
        rut = ValidadorRUT.normalizarRut(rut);
        if (!ValidadorRUT.esRutValido(rut)) {
            return "Error: RUT inválido. Formato esperado: 12345678-9 o 12345678-K";
        }
        Usuario usuario = usuariosPorRUT.remove(rut);
        if (usuario == null) {
            sb.append("Error: Usuario no encontrado.");
            return sb.toString();
        }
        
        if (usuario.getSucursalAfiliada() != null) {
            usuario.getSucursalAfiliada().getUsuariosAfiliados().remove(usuario);
        }

        sb.append("Usuario con RUT ").append(rut).append(" eliminado exitosamente.");
        return sb.toString();
    }
    
    /**
     * Muestra los datos de un usuario.
     *
     * @param rut El RUT del usuario a mostrar.
     * @return Una cadena con los datos del usuario.
     */
    public String mostrarDatosUsuario(String rut) {
        StringBuilder sb = new StringBuilder();
        if (rut == null || rut.trim().isEmpty()) {
            sb.append("Error: El RUT no puede estar vacío.");
            return sb.toString();
        }
        rut = ValidadorRUT.normalizarRut(rut);
        if (!ValidadorRUT.esRutValido(rut)) {
            return "Error: RUT inválido. Formato esperado: 12345678-9 o 12345678-K";
        }
        Usuario usuario = usuariosPorRUT.get(rut);
        if (usuario == null) {
            sb.append("Error: Usuario no encontrado.");
            return sb.toString();
        }
        sb.append("Datos del usuario:\n");
        sb.append("  - RUT: ").append(usuario.getRut()).append("\n");
        sb.append("  - Nombre: ").append(usuario.getNombre()).append("\n");
        sb.append("  - Sucursal: ").append(usuario.getSucursalAfiliacion() != null ? usuario.getSucursalAfiliacion().getNombre() : "No afiliado");
        return sb.toString();
    }

    /**
     * Busca una sucursal por su código en la lista de sucursales.
     *
     * @param codigo El código de la sucursal a buscar.
     * @return La sucursal encontrada o null si no existe.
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