/**
 * @author Yerko
 * @version 1.5
 */
package gestion;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

/**
 * La clase SistemaBiblioteca es la clase principal que contiene el método
 * {@code main} y actúa como el punto de entrada de la aplicación de gestión de biblioteca.
 *
 * <p>Esta clase se encarga de:</p>
 * <ul>
 * <li>Inicializar las colecciones de datos compartidas (listas y mapas estáticos).</li>
 * <li>Instanciar los componentes del sistema, como {@code GestorBiblioteca} y {@code Menu}.</li>
 * <li>Contener el bucle principal de la aplicación y gestionar la navegación
 * entre los diferentes submenús de gestión (Sucursales, Libros, Préstamos, Usuarios, Reportes).</li>
 * <li>Manejar la interacción directa con el usuario (entrada/salida por consola).</li>
 * </ul>
 *
 */
public class SistemaBiblioteca {
    
	// Colecciones de datos compartidas

    /**
     * Lista central que almacena todas las sucursales del sistema.
     */
    private static ArrayList<Sucursal> sucursales = new ArrayList<>();

    /**
     * Lista central que almacena todos los registros de préstamos (activos e históricos).
     */
    private static ArrayList<Prestamo> prestamos = new ArrayList<>();

    /**
     * Mapa de todos los usuarios del sistema, indexados por su RUT, para acceso rápido.
     */
    private static HashMap<String, Usuario> usuariosPorRUT = new HashMap<>();

    /**
     * Mapa de todos los libros del sistema, indexados por su ISBN.
     */
    private static HashMap<String, Libro> librosPorISBN = new HashMap<>();

    /**
     * Mapa de todas las sucursales, indexadas por su código único.
     */
    private static HashMap<String, Sucursal> sucursalesPorCodigo = new HashMap<>();
    
 // Componentes del sistema

    /**
     * El gestor principal de la lógica de negocio, centralizando la manipulación
     * de todas las colecciones de datos.
     */
    private static GestorBiblioteca gestorBiblioteca = new GestorBiblioteca(
        sucursales, prestamos, usuariosPorRUT, librosPorISBN, sucursalesPorCodigo);

    /**
     * Componente responsable de generar el texto de los menús y capturar
     * la entrada de datos del usuario.
     */
    private static Menu menu;
    
    /**
	 * El método {@code main} es el punto de entrada de la aplicación.
	 * Inicializa el sistema, muestra el menú principal y gestiona la navegación
	 * entre los diferentes submenús.
	 *
	 * @param args Argumentos de línea de comandos (no utilizados).
	 */
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            menu = new Menu(sc);
            
            // Inicialización del sistema
            System.out.println(menu.generarMensajeBienvenida());
            gestorBiblioteca.cargarDatosDePrueba();
            System.out.println("\nPresione Enter para continuar...");
            sc.nextLine();
            
            // Bucle principal
            boolean continuar = true;
            while (continuar) {
                try {
                    System.out.println(menu.generarMenuPrincipal());
                    int opcionPrincipal = menu.capturarOpcion();
                    
                    switch (opcionPrincipal) {
                        case 1: // Sucursales
                            ejecutarMenuSucursales();
                            break;
                        case 2: // Libros
                            ejecutarMenuLibros();
                            break;
                        case 3: // Préstamos
                            ejecutarMenuPrestamos();
                            break;
                        case 4: // Usuarios
                            ejecutarMenuUsuarios();
                            break;
                        case 5: // Reportes
                            ejecutarMenuReportes();
                            break;
                        case 6: // Salir
                            continuar = false;
                            break;
                        default:
                            System.out.println("Opción no válida. Intente nuevamente.");
                            break;
                    }
                    
                } catch (Exception e) {
                    System.out.println("Error inesperado: " + e.getMessage());
                }
            }
            
            System.out.println(menu.generarMensajeDespedida());
            
        } catch (Exception e) {
            System.out.println("Error crítico del sistema: " + e.getMessage());
        }
    }
    
    /**
     * Maneja la interacción y la lógica del submenú de gestión de sucursales (Opción 1 del Menú Principal).
     * Solicita la entrada de datos al usuario y delega las operaciones al {@code GestorBiblioteca}.
     * Las opciones incluyen: Crear, Eliminar, Mostrar todas y Mostrar libros de una sucursal.
     */
    private static void ejecutarMenuSucursales() {
        boolean enSubmenu = true;
        
        while (enSubmenu) {
            try {
                System.out.println(menu.generarSubmenuSucursales());
                int opcion = menu.capturarOpcion();
                
                switch (opcion) {
                    case 0: // Volver
                        enSubmenu = false;
                        break;
                    case 1: // Crear sucursal
                        System.out.println("Ingrese el nombre de la sucursal:");
                        String nombre = menu.solicitarTexto("");
                        System.out.println("Ingrese la dirección de la sucursal:");
                        String direccion = menu.solicitarTexto("");
                        System.out.println("Ingrese el código único de la sucursal:");
                        String codigo = menu.solicitarTexto("");
                        
                        String resultado = gestorBiblioteca.ejecutarOpcionSucursales(1, nombre, direccion, codigo);
                        System.out.println(resultado);
                        break;
                        
                    case 2: // Eliminar sucursal
                        System.out.println("Ingrese el código de la sucursal a eliminar:");
                        codigo = menu.solicitarTexto("");
                        
                        resultado = gestorBiblioteca.ejecutarOpcionSucursales(2, codigo);
                        System.out.println(resultado);
                        break;
                        
                    case 3: // Mostrar todas
                        resultado = gestorBiblioteca.ejecutarOpcionSucursales(3);
                        System.out.println(resultado);
                        break;
                        
                    case 4: // Mostrar libros de sucursal
                        System.out.println("Ingrese el código de la sucursal:");
                        codigo = menu.solicitarTexto("");
                        
                        resultado = gestorBiblioteca.ejecutarOpcionSucursales(4, codigo);
                        System.out.println(resultado);
                        break;
                        
                    default:
                        System.out.println("Opción no válida.");
                        break;
                }
                
                if (opcion != 0) {
                    System.out.println("\nPresione Enter para continuar...");
                    menu.solicitarTexto("");
                }
                
            } catch (Exception e) {
                System.out.println("Error en gestión de sucursales: " + e.getMessage());
            }
        }
    }
    
    /**
     * Maneja la interacción y la lógica del submenú de gestión de libros (Opción 2 del Menú Principal).
     * Implementa diversas opciones de búsqueda (título, autor, ISBN, etc.) y la funcionalidad de transferencia de libros.
     */
    private static void ejecutarMenuLibros() {
        boolean enSubmenu = true;
        
        while (enSubmenu) {
            try {
                System.out.println(menu.generarSubmenuLibros());
                int opcion = menu.capturarOpcion();
                
                switch (opcion) {
                    case 0: // Volver
                        enSubmenu = false;
                        break;
                    case 1: // Mostrar todos
                        String resultado = gestorBiblioteca.ejecutarOpcionLibros(1);
                        System.out.println(resultado);
                        break;
                    case 2: // Mostrar disponibles
                        resultado = gestorBiblioteca.ejecutarOpcionLibros(2);
                        System.out.println(resultado);
                        break;
                    case 3: // Transferir libro
                        System.out.println("Ingrese el título del libro a transferir:");
                        String titulo = menu.solicitarTexto("");
                        System.out.println("Ingrese el código de la sucursal destino:");
                        String codigoDestino = menu.solicitarTexto("");
                        
                        resultado = gestorBiblioteca.ejecutarOpcionLibros(3, titulo, codigoDestino);
                        System.out.println(resultado);
                        break;
                    case 4: // Buscar por título
                        System.out.println("Ingrese el título a buscar:");
                        titulo = menu.solicitarTexto("");
                        resultado = gestorBiblioteca.ejecutarOpcionLibros(4, titulo);
                        System.out.println(resultado);
                        break;
                    case 5: // Buscar por autor
                        System.out.println("Ingrese el autor a buscar:");
                        String autor = menu.solicitarTexto("");
                        resultado = gestorBiblioteca.ejecutarOpcionLibros(5, autor);
                        System.out.println(resultado);
                        break;
                    case 6: // Buscar por año
                        System.out.println("Ingrese el año a buscar:");
                        String anio = menu.solicitarTexto("");
                        resultado = gestorBiblioteca.ejecutarOpcionLibros(6, anio);
                        System.out.println(resultado);
                        break;
                    case 7: // Buscar por ISBN
                        System.out.println("Ingrese el ISBN a buscar:");
                        String isbn = menu.solicitarTexto("");
                        resultado = gestorBiblioteca.ejecutarOpcionLibros(7, isbn);
                        System.out.println(resultado);
                        break;
                    case 8: // Buscar por género
                        System.out.println("Ingrese el género a buscar:");
                        String genero = menu.solicitarTexto("");
                        resultado = gestorBiblioteca.ejecutarOpcionLibros(8, genero);
                        System.out.println(resultado);
                        break;
                    case 9: // Buscar por sucursal
                        System.out.println("Ingrese el código o nombre de sucursal:");
                        String sucursal = menu.solicitarTexto("");
                        resultado = gestorBiblioteca.ejecutarOpcionLibros(9, sucursal);
                        System.out.println(resultado);
                        break;
                    default:
                        System.out.println("Opción no válida.");
                        break;
                }
                
                if (opcion != 0) {
                    System.out.println("\nPresione Enter para continuar...");
                    menu.solicitarTexto("");
                }
                
            } catch (Exception e) {
                System.out.println("Error en gestión de libros: " + e.getMessage());
            }
        }
    }
    
    /**
     * Maneja la interacción y la lógica del submenú de gestión de préstamos (Opción 3 del Menú Principal).
     * Incluye funcionalidades clave como Prestar, Devolver, Extender la fecha de vencimiento,
     * y mostrar préstamos activos e historial.
     */
    private static void ejecutarMenuPrestamos() {
        boolean enSubmenu = true;
        
        while (enSubmenu) {
            try {
                System.out.println(menu.generarSubmenuPrestamos());
                int opcion = menu.capturarOpcion();
                
                switch (opcion) {
                    case 0: // Volver
                        enSubmenu = false;
                        break;
                    case 1: // Prestar libro
                    	System.out.println("Ingrese el RUT del usuario:");
                        String rut = menu.solicitarTexto("");
                        
                        // Validar RUT primero
                        String validacionUsuario = gestorBiblioteca.ejecutarOpcionUsuarios(5, rut); // Mostrar datos
                        if (validacionUsuario.contains("Error")) {
                            System.out.println(validacionUsuario);
                            break; // Salir sin pedir título
                        }
                        
                        System.out.println("Usuario encontrado:");
                        System.out.println(validacionUsuario);
                        System.out.println("\nIngrese el título del libro a prestar:");
                        String titulo = menu.solicitarTexto("");
                        
                        String resultado = gestorBiblioteca.ejecutarOpcionPrestamos(1, rut, titulo);
                        System.out.println(resultado);
                        break;
                        
                    case 2: // Devolver libro
                        System.out.println("Ingrese el RUT del usuario:");
                        rut = menu.solicitarTexto("");
                        System.out.println("Ingrese el título del libro a devolver:");
                        titulo = menu.solicitarTexto("");
                        
                        resultado = gestorBiblioteca.ejecutarOpcionPrestamos(2, rut, titulo);
                        System.out.println(resultado);
                        break;
                        
                    case 3: // Extender fecha
                        System.out.println("Ingrese el RUT del usuario:");
                        rut = menu.solicitarTexto("");
                        System.out.println("Ingrese el título del libro a extender:");
                        titulo = menu.solicitarTexto("");
                        
                        resultado = gestorBiblioteca.ejecutarOpcionPrestamos(3, rut, titulo);
                        System.out.println(resultado);
                        break;
                        
                    case 4: // Préstamos activos
                        System.out.println("Ingrese el RUT del usuario:");
                        rut = menu.solicitarTexto("");
                        
                        resultado = gestorBiblioteca.ejecutarOpcionPrestamos(4, rut);
                        System.out.println(resultado);
                        break;
                        
                    case 5: // Historial de préstamos
                        System.out.println("Ingrese el RUT del usuario:");
                        rut = menu.solicitarTexto("");
                        
                        resultado = gestorBiblioteca.ejecutarOpcionPrestamos(5, rut);
                        System.out.println(resultado);
                        break;
                        
                    case 6: // Buscar libros disponibles
                        System.out.println("Ingrese parte del título a buscar:");
                        titulo = menu.solicitarTexto("");
                        
                        resultado = gestorBiblioteca.ejecutarOpcionPrestamos(6, titulo);
                        System.out.println(resultado);
                        break;
                        
                    default:
                        System.out.println("Opción no válida.");
                        break;
                }
                
                if (opcion != 0) {
                    System.out.println("\nPresione Enter para continuar...");
                    menu.solicitarTexto("");
                }
                
            } catch (Exception e) {
                System.out.println("Error en gestión de préstamos: " + e.getMessage());
            }
        }
    }
    
    /**
     * Maneja la interacción y la lógica del submenú de gestión de usuarios (Opción 4 del Menú Principal).
     * Las opciones principales son: Registrar, Cambiar sucursal, Eliminar y Mostrar datos de un usuario.
     * También llama al submenú de edición de usuario.
     */
    private static void ejecutarMenuUsuarios() {
        boolean enSubmenu = true;
        
        while (enSubmenu) {
            try {
                System.out.println(menu.generarSubmenuUsuarios());
                int opcion = menu.capturarOpcion();
                
                switch (opcion) {
                    case 0: // Volver
                        enSubmenu = false;
                        break;
                    case 1: // Registrar usuario
                        System.out.println("Ingrese el RUT del usuario:");
                        String rut = menu.solicitarTexto("");
                        System.out.println("Ingrese el nombre del usuario:");
                        String nombre = menu.solicitarTexto("");
                        System.out.println("Ingrese el código de sucursal:");
                        String codigoSucursal = menu.solicitarTexto("");
                        
                        String resultado = gestorBiblioteca.ejecutarOpcionUsuarios(1, rut, nombre, codigoSucursal);
                        System.out.println(resultado);
                        break;
                        
                    case 2: // Editar usuario
                        ejecutarSubmenuEditarUsuario();
                        break;
                        
                    case 3: // Cambiar sucursal
                        System.out.println("Ingrese el RUT del usuario:");
                        rut = menu.solicitarTexto("");
                        System.out.println("Ingrese el código de la nueva sucursal:");
                        codigoSucursal = menu.solicitarTexto("");
                        
                        resultado = gestorBiblioteca.ejecutarOpcionUsuarios(3, rut, codigoSucursal);
                        System.out.println(resultado);
                        break;
                        
                    case 4: // Eliminar usuario
                        System.out.println("Ingrese el RUT del usuario a eliminar:");
                        rut = menu.solicitarTexto("");
                        
                        resultado = gestorBiblioteca.ejecutarOpcionUsuarios(4, rut);
                        System.out.println(resultado);
                        break;
                        
                    case 5: // Mostrar datos
                        System.out.println("Ingrese el RUT del usuario:");
                        rut = menu.solicitarTexto("");
                        
                        resultado = gestorBiblioteca.ejecutarOpcionUsuarios(5, rut);
                        System.out.println(resultado);
                        break;
                        
                    default:
                        System.out.println("Opción no válida.");
                        break;
                }
                
                if (opcion != 0 && opcion != 2) {
                    System.out.println("\nPresione Enter para continuar...");
                    menu.solicitarTexto("");
                }
                
            } catch (Exception e) {
                System.out.println("Error en gestión de usuarios: " + e.getMessage());
            }
        }
    }
    
    /**
     * Maneja la interacción y la lógica del submenú dedicado a la edición de datos de un usuario.
     * Permite modificar el nombre, el RUT y el correo electrónico de un usuario existente.
     */
    private static void ejecutarSubmenuEditarUsuario() {
        boolean enSubmenu = true;
        
        while (enSubmenu) {
            try {
                System.out.println(menu.generarSubmenuEditarUsuario());
                int opcion = menu.capturarOpcion();
                
                switch (opcion) {
                    case 0: // Salir
                        enSubmenu = false;
                        break;
                    case 1: // Editar nombre
                        System.out.println("Ingrese el RUT del usuario:");
                        String rut = menu.solicitarTexto("");
                        System.out.println("Ingrese el nuevo nombre:");
                        String nuevoNombre = menu.solicitarTexto("");
                        
                        String resultado = gestorBiblioteca.ejecutarOpcionEdicionUsuarios(1, rut, nuevoNombre);
                        System.out.println(resultado);
                        break;
                        
                    case 2: // Editar RUT
                        System.out.println("Ingrese el RUT actual:");
                        String rutActual = menu.solicitarTexto("");
                        System.out.println("Ingrese el nuevo RUT:");
                        String nuevoRut = menu.solicitarTexto("");
                        
                        resultado = gestorBiblioteca.ejecutarOpcionEdicionUsuarios(2, rutActual, nuevoRut);
                        System.out.println(resultado);
                        break;
                        
                    case 3: // Editar correo
                        System.out.println("Ingrese el RUT del usuario:");
                        rut = menu.solicitarTexto("");
                        System.out.println("Ingrese el nuevo correo:");
                        String nuevoCorreo = menu.solicitarTexto("");
                        
                        resultado = gestorBiblioteca.ejecutarOpcionEdicionUsuarios(3, rut, nuevoCorreo);
                        System.out.println(resultado);
                        break;
                        
                    default:
                        System.out.println("Opción no válida.");
                        break;
                }
                
                if (opcion != 0) {
                    System.out.println("\nPresione Enter para continuar...");
                    menu.solicitarTexto("");
                }
                
            } catch (Exception e) {
                System.out.println("Error en edición de usuario: " + e.getMessage());
            }
        }
    }
    
    /**
     * Maneja la interacción y la lógica del submenú de reportes (Opción 5 del Menú Principal).
     * Llama al gestor para generar reportes estadísticos, como libros más prestados
     * y préstamos vencidos.
     */
    private static void ejecutarMenuReportes() {
        boolean enSubmenu = true;
        
        while (enSubmenu) {
            try {
                System.out.println(menu.generarSubmenuReportes());
                int opcion = menu.capturarOpcion();
                
                switch (opcion) {
                    case 0: // Volver
                        enSubmenu = false;
                        break;
                    case 1: // Libros más prestados
                        String resultado = gestorBiblioteca.ejecutarOpcionReportes(1);
                        System.out.println(resultado);
                        break;
                    case 2: // Usuarios con más préstamos
                        resultado = gestorBiblioteca.ejecutarOpcionReportes(2);
                        System.out.println(resultado);
                        break;
                    case 3: // Préstamos vencidos
                        resultado = gestorBiblioteca.ejecutarOpcionReportes(3);
                        System.out.println(resultado);
                        break;
                    case 4: // Estadísticas generales
                        resultado = gestorBiblioteca.ejecutarOpcionReportes(4);
                        System.out.println(resultado);
                        break;
                    default:
                        System.out.println("Opción no válida.");
                        break;
                }
                
                if (opcion != 0) {
                    System.out.println("\nPresione Enter para continuar...");
                    menu.solicitarTexto("");
                }
                
            } catch (Exception e) {
                System.out.println("Error en generación de reportes: " + e.getMessage());
            }
        }
    }
}