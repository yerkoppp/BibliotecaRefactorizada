/**
 * @author Yerko Osorio
 * @version 1.5
 */
package gestion;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * La clase GestorUsuario administra la lógica central para el manejo de cuentas de usuario
 * en el sistema de la biblioteca. Sus funciones principales incluyen el registro, la edición de datos
 * personales (nombre, RUT, correo), la eliminación segura, el cambio de sucursal de afiliación
 * y la consulta detallada de información de un usuario.
 *
 */
public class GestorUsuario {
    
	/**
     * Lista de todas las sucursales del sistema. Se utiliza para validar la
     * existencia de la sucursal al momento de registrar o cambiar la afiliación de un usuario.
     */
    private ArrayList<Sucursal> sucursales;

    /**
     * Mapa central que almacena todos los objetos {@code Usuario} del sistema,
     * indexados por su RUT (Rol Único Tributario) como clave única para una búsqueda rápida.
     */
    private HashMap<String, Usuario> usuariosPorRUT;
    
    /**
     * Constructor del GestorUsuario.
     * Inicializa el gestor con las colecciones centrales de datos del sistema.
     *
     * @param sucursales La lista de todas las sucursales del sistema.
     * @param usuariosPorRUT El mapa de usuarios indexado por su RUT.
     */
    public GestorUsuario(ArrayList<Sucursal> sucursales, HashMap<String, Usuario> usuariosPorRUT) {
        this.sucursales = sucursales;
        this.usuariosPorRUT = usuariosPorRUT;
    }

    /**
     * Ejecuta una opción principal de gestión de usuario. Este método actúa como
     * el despachador central de las operaciones del menú de gestión.
     *
     * @param opcion El número entero que indica la operación a realizar (ej. 1 para registrar, 4 para eliminar).
     * @param parametros Argumentos adicionales necesarios para la operación (ej. RUT, nombre, código de sucursal).
     * @return Una cadena de texto con el resultado de la operación (mensaje de éxito, error, o datos del usuario).
     */
    public String ejecutarOpcion(int opcion, String... parametros) {
        switch (opcion) {
            case 1: // Registrar usuario
                if (parametros.length >= 3) {
                    return registrarUsuario(parametros[0], parametros[1], parametros[2]);
                } else {
                    return "Faltan parámetros para registrar usuario.";
                }
            case 2: // Editar usuario
                if (parametros.length >= 1) {
                    return "Para editar usuario, utilice el submenú de edición.";
                } else {
                    return "Falta el RUT para editar usuario.";
                }
            case 3: // Cambiar sucursal
                if (parametros.length >= 2) {
                    return cambiarSucursalUsuario(parametros[0], parametros[1]);
                } else {
                    return "Faltan parámetros para cambiar sucursal.";
                }
            case 4: // Eliminar usuario
                if (parametros.length >= 1) {
                    return eliminarUsuario(parametros[0]);
                } else {
                    return "Falta el RUT para eliminar usuario.";
                }
            case 5: // Mostrar datos usuario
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
     * Ejecuta opciones específicas dentro del submenú de edición de usuario.
     * Requiere que el RUT del usuario a editar sea el primer parámetro.
     *
     * @param opcion El número entero que indica el campo a editar (1: Nombre, 2: RUT, 3: Correo).
     * @param parametros Argumentos necesarios para la edición (ej. RUT actual, nuevo valor).
     * @return Una cadena de texto con el resultado de la edición (mensaje de éxito o error).
     * @throws IllegalArgumentException Si ocurre un error de validación durante la edición (ej. RUT inválido o existente).
     */
    public String ejecutarOpcionEdicion(int opcion, String... parametros) {
        try {
            switch (opcion) {
                case 1: // Editar nombre
                    if (parametros.length >= 2) {
                        return editarNombreUsuario(parametros[0], parametros[1]);
                    } else {
                        return "Faltan parámetros para editar nombre.";
                    }
                case 2: // Editar RUT
                    if (parametros.length >= 2) {
                        return editarRutUsuario(parametros[0], parametros[1]);
                    } else {
                        return "Faltan parámetros para editar RUT.";
                    }
                case 3: // Editar correo
                    if (parametros.length >= 2) {
                        return editarCorreoUsuario(parametros[0], parametros[1]);
                    } else {
                        return "Faltan parámetros para editar correo.";
                    }
                case 0:
                    return "";
                default:
                    return "Opción de edición no válida.";
            }
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }

    /**
     * Registra un nuevo usuario en el sistema, validando el RUT y la existencia de la sucursal.
     *
     * @param nombre El nombre completo del nuevo usuario.
     * @param rut El RUT del usuario (se normalizará y validará su formato).
     * @param codigoSucursal El código de la sucursal a la que se afiliará el usuario.
     * @return Mensaje de confirmación o error detallado.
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
            
            sucursalEncontrada.afiliarUsuario(nuevoUsuario);
            usuariosPorRUT.put(rut, nuevoUsuario);
            
            sb.append("Usuario registrado exitosamente.\n");
            sb.append("  - RUT: ").append(rut).append("\n");
            sb.append("  - Nombre: ").append(nombre.trim()).append("\n");
            sb.append("  - Sucursal: ").append(sucursalEncontrada.getNombre());
            return sb.toString();
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }
    
    /**
     * Modifica el nombre de un usuario existente en el sistema.
     *
     * @param rutActual El RUT del usuario a editar (se normalizará y validará).
     * @param nuevoNombre El nuevo nombre que se asignará al usuario.
     * @return Mensaje de éxito o error.
     * @throws IllegalArgumentException Si el RUT es inválido, el usuario no existe, o el nuevo nombre es nulo/vacío.
     */
    public String editarNombreUsuario(String rutActual, String nuevoNombre) {
        if (rutActual == null || rutActual.trim().isEmpty() || nuevoNombre == null || nuevoNombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT y el nuevo nombre son obligatorios.");
        }
        
        rutActual = ValidadorRUT.normalizarRut(rutActual);
        if (!ValidadorRUT.esRutValido(rutActual)) {
            throw new IllegalArgumentException("RUT inválido. Formato esperado: 12345678-9 o 12345678-K");
        }
        
        Usuario usuario = usuariosPorRUT.get(rutActual);
        if (usuario == null) {
            throw new IllegalArgumentException("Usuario no encontrado.");
        }
        
        String nombreAnterior = usuario.getNombre();
        usuario.setNombre(nuevoNombre.trim());
        
        return String.format("Nombre actualizado exitosamente:\n  Anterior: %s\n  Nuevo: %s", 
                nombreAnterior, nuevoNombre.trim());
    }
    
    /**
     * Modifica el RUT (Rol Único Tributario) de un usuario existente.
     * Requiere validar el nuevo RUT y verificar que no exista ya en el sistema.
     *
     * @param rutActual El RUT actual del usuario (se normalizará).
     * @param nuevoRut El nuevo RUT que se asignará al usuario (se validará y normalizará).
     * @return Mensaje de éxito o error.
     * @throws IllegalArgumentException Si alguno de los RUTs es inválido, el usuario no existe, o el nuevo RUT ya está en uso.
     */
    public String editarRutUsuario(String rutActual, String nuevoRut) {
        if (rutActual == null || rutActual.trim().isEmpty() || nuevoRut == null || nuevoRut.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT actual y el nuevo RUT son obligatorios.");
        }
        
        rutActual = ValidadorRUT.normalizarRut(rutActual);
        nuevoRut = ValidadorRUT.normalizarRut(nuevoRut);
        
        if (!ValidadorRUT.esRutValido(rutActual) || !ValidadorRUT.esRutValido(nuevoRut)) {
            throw new IllegalArgumentException("RUT inválido. Formato esperado: 12345678-9 o 12345678-K");
        }
        
        if (rutActual.equals(nuevoRut)) {
            throw new IllegalArgumentException("El nuevo RUT debe ser diferente al actual.");
        }
        
        Usuario usuario = usuariosPorRUT.get(rutActual);
        if (usuario == null) {
            throw new IllegalArgumentException("Usuario con RUT actual no encontrado.");
        }
        
        if (usuariosPorRUT.containsKey(nuevoRut)) {
            throw new IllegalArgumentException("El nuevo RUT ya está registrado en el sistema.");
        }
        
        // Actualizar RUT en el objeto usuario y en el HashMap
        usuario.setRut(nuevoRut);
        usuariosPorRUT.remove(rutActual);
        usuariosPorRUT.put(nuevoRut, usuario);
        
        return String.format("RUT actualizado exitosamente:\n  Anterior: %s\n  Nuevo: %s", 
                rutActual, nuevoRut);
    }
    
    /**
     * Modifica el correo electrónico de un usuario existente en el sistema.
     *
     * @param rut El RUT del usuario a editar (se normalizará).
     * @param nuevoCorreo El nuevo correo electrónico que se asignará al usuario.
     * @return Mensaje de éxito o error.
     * @throws IllegalArgumentException Si el RUT es inválido o el usuario no existe.
     */
    public String editarCorreoUsuario(String rut, String nuevoCorreo) {
        if (rut == null || rut.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT es obligatorio.");
        }
        
        rut = ValidadorRUT.normalizarRut(rut);
        if (!ValidadorRUT.esRutValido(rut)) {
            throw new IllegalArgumentException("RUT inválido. Formato esperado: 12345678-9 o 12345678-K");
        }
        
        Usuario usuario = usuariosPorRUT.get(rut);
        if (usuario == null) {
            throw new IllegalArgumentException("Usuario no encontrado.");
        }
        
        // Validación básica de formato de correo
        if (nuevoCorreo != null && !nuevoCorreo.trim().isEmpty()) {
            nuevoCorreo = nuevoCorreo.trim();
            if (!nuevoCorreo.contains("@") || !nuevoCorreo.contains(".")) {
                throw new IllegalArgumentException("Formato de correo inválido.");
            }
        }
        
        String correoAnterior = usuario.getCorreo() != null ? usuario.getCorreo() : "Sin correo";
        usuario.setCorreo(nuevoCorreo);
        
        return String.format("Correo actualizado exitosamente:\n  Anterior: %s\n  Nuevo: %s", 
                correoAnterior, nuevoCorreo != null ? nuevoCorreo : "Sin correo");
    }
    
    /**
     * Cambia la sucursal de afiliación de un usuario a una nueva sucursal.
     * Esta operación implica desvincularlo de la sucursal antigua y afiliarlo a la nueva.
     *
     * @param rut El RUT del usuario a mover (se normalizará).
     * @param codigoNuevaSucursal El código de la sucursal a la que se desea afiliar.
     * @return Mensaje de éxito o error.
     * @throws IllegalArgumentException Si el RUT o código de sucursal es inválido, o si el usuario/sucursal no existe.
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
        
        Sucursal sucursalAnterior = usuario.getSucursalAfiliada();
        if (sucursalAnterior != null && sucursalAnterior.getCodigo().equalsIgnoreCase(nuevaSucursal.getCodigo())) {
			sb.append("Error: El usuario ya está afiliado a esta sucursal.");
			return sb.toString();
		}
        
        try {
            if (sucursalAnterior != null) {
                sucursalAnterior.getUsuariosAfiliados().remove(usuario);
                usuario.setSucursalAfiliada(null);
            }
            
            nuevaSucursal.afiliarUsuario(usuario);
			
            String nombreSucursalAnterior = sucursalAnterior != null ? sucursalAnterior.getNombre() : "Ninguna";
            
            sb.append("Sucursal de '").append(usuario.getNombre()).append("' cambiada exitosamente.\n");
            sb.append("  - Anterior: ").append(nombreSucursalAnterior).append("\n");
            sb.append("  - Nueva: ").append(nuevaSucursal.getNombre());
            return sb.toString();
        } catch (IllegalArgumentException e) {
        	return "Error al cambiar sucursal: " + e.getMessage();
        }
    }
    
    /**
     * Elimina un usuario del sistema, verificando que no tenga préstamos activos.
     *
     * @param rut El RUT del usuario a eliminar (se normalizará).
     * @return Mensaje de éxito o error.
     * @throws IllegalArgumentException Si el RUT es inválido, el usuario no existe, o tiene préstamos activos.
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
        if (!usuariosPorRUT.containsKey(rut)) {
			sb.append("Error: Usuario no encontrado.");
			return sb.toString();
		}
        if (usuariosPorRUT.get(rut).getPrestamosActivos() > 0) {
        				sb.append("Error: No se puede eliminar el usuario. Tiene préstamos activos.");
			return sb.toString();
        }      
          
        Usuario usuario = usuariosPorRUT.remove(rut);
        
        if (usuario.getSucursalAfiliada() != null) {
            usuario.getSucursalAfiliada().getUsuariosAfiliados().remove(usuario);
        }

        sb.append("Usuario con RUT ").append(rut).append(" eliminado exitosamente.");
        return sb.toString();
    }
    
    /**
     * Muestra la información detallada de un usuario, incluyendo su estado de préstamos.
     *
     * @param rut El RUT del usuario a buscar (se normalizará y validará).
     * @return Una cadena de texto con los datos del usuario formateados o un mensaje de error.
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
        sb.append("=== DATOS DEL USUARIO ===\n");
        sb.append("  - RUT: ").append(usuario.getRut()).append("\n");
        sb.append("  - Nombre: ").append(usuario.getNombre()).append("\n");
        sb.append("  - Correo: ").append(usuario.getCorreo() != null ? usuario.getCorreo() : "No especificado").append("\n");
        sb.append("  - Sucursal: ").append(usuario.getSucursalAfiliada() != null ? usuario.getSucursalAfiliada().getNombre() : "No afiliado").append("\n");
        sb.append("  - Préstamos activos: ").append(usuario.getPrestamosActivos()).append("/").append(Usuario.PRESTAMOS_MAXIMO);
        return sb.toString();
    }

    /**
     * Busca una sucursal en la lista de sucursales por su código único.
     * Este es un método utilitario interno del gestor.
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