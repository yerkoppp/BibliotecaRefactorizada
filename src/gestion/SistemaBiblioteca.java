/**
 * Clase principal del Sistema de Biblioteca que maneja la interfaz de usuario
 * y coordina las operaciones entre los diferentes gestores del sistema.
 * 
 * Esta clase actúa como punto de entrada del sistema y proporciona menús
 * interactivos para gestionar préstamos, libros, usuarios, sucursales y reportes.
 * 
 * @author Sistema de Biblioteca
 * @version 1.0
 */
package gestion;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class SistemaBiblioteca {
    
    // Constantes para opciones de menú principal
    /** Opción para acceder al gestor de préstamos */
    private static final int OPCION_PRESTAMOS = 1;
    /** Opción para acceder al gestor de libros */
    private static final int OPCION_LIBROS = 2;
    /** Opción para acceder al gestor de usuarios */
    private static final int OPCION_USUARIOS = 3;
    /** Opción para acceder al gestor de sucursales */
    private static final int OPCION_SUCURSALES = 4;
    /** Opción para acceder al gestor de reportes */
    private static final int OPCION_REPORTES = 5;
    /** Opción para salir del sistema */
    private static final int OPCION_SALIR = 0;
    
    // Constantes para opciones de submenús
    /** Opción para volver al menú anterior */
    private static final int OPCION_VOLVER = 0;
    /** Primera opción en cualquier submenú */
    private static final int OPCION_UNO = 1;
    /** Segunda opción en cualquier submenú */
    private static final int OPCION_DOS = 2;
    /** Tercera opción en cualquier submenú */
    private static final int OPCION_TRES = 3;
    /** Cuarta opción en cualquier submenú */
    private static final int OPCION_CUATRO = 4;
    /** Quinta opción en cualquier submenú */
    private static final int OPCION_CINCO = 5;
    
    // Constantes para búsqueda de libros
    /** Constante para búsqueda por título */
    private static final int BUSQUEDA_POR_TITULO = 1;
    /** Constante para búsqueda por autor */
    private static final int BUSQUEDA_POR_AUTOR = 2;
    
    // Constantes para formateo de mensajes
    /** Longitud de líneas de separación */
    private static final int LONGITUD_SEPARADOR = 50;
    /** Longitud de líneas de título */
    private static final int LONGITUD_TITULO = 6;
    
    // Colecciones de datos compartidas por todo el sistema
    /** Lista principal de todas las sucursales del sistema */
    private static ArrayList<Sucursal> sucursales = new ArrayList<>();
    /** Lista de todos los préstamos registrados */
    private static ArrayList<Prestamo> prestamos = new ArrayList<>();
    /** Mapa para acceso rápido a usuarios por su RUT */
    private static HashMap<String, Usuario> usuariosPorRUT = new HashMap<>();
    /** Mapa para acceso rápido a libros por su ISBN */
    private static HashMap<String, Libro> librosPorISBN = new HashMap<>();
    /** Mapa para acceso rápido a sucursales por su código */
    private static HashMap<String, Sucursal> sucursalesPorCodigo = new HashMap<>();

    /** Orquestador central del sistema que coordina todos los gestores */
    private static GestorBiblioteca gestorBiblioteca = new GestorBiblioteca(
        sucursales, prestamos, usuariosPorRUT, librosPorISBN, sucursalesPorCodigo);
    
    /**
     * Método principal que inicializa el sistema y maneja el bucle principal
     * de interacción con el usuario.
     * 
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            mostrarBienvenida();
            gestorBiblioteca.cargarDatosDePrueba();

            boolean continuar = true;
            do {
                try {
                    int opcion = mostrarMenuPrincipal(sc);
                    continuar = ejecutarOpcion(opcion, sc);
                    System.out.println("=".repeat(LONGITUD_SEPARADOR));
                } catch (IllegalArgumentException e) {
                    System.out.println("Error de entrada de datos: " + e.getMessage());
                } catch (Exception e) {
                    System.out.println("Ha ocurrido un error inesperado: " + e.getMessage());
                }
            } while (continuar);
        }
    }
    
    /**
     * Muestra el mensaje de bienvenida al usuario al iniciar el sistema.
     */
    private static void mostrarBienvenida() {
        System.out.println("=".repeat(LONGITUD_SEPARADOR));
        System.out.println("-".repeat(LONGITUD_TITULO) + " BIENVENIDO AL SISTEMA DE BIBLIOTECA " + "-".repeat(LONGITUD_TITULO));
        System.out.println("=".repeat(LONGITUD_SEPARADOR));
        System.out.println("Se han cargado datos de prueba para iniciar el sistema.");
        System.out.println("=".repeat(LONGITUD_SEPARADOR));
    }
    
    /**
     * Muestra el menú principal del sistema y captura la opción seleccionada.
     * 
     * @param sc Scanner para leer la entrada del usuario
     * @return La opción seleccionada por el usuario
     */
    private static int mostrarMenuPrincipal(Scanner sc) {
        System.out.println("Seleccione un gestor para interactuar:");
        System.out.println(OPCION_PRESTAMOS + ". Préstamos");
        System.out.println(OPCION_LIBROS + ". Libros");
        System.out.println(OPCION_USUARIOS + ". Usuarios");
        System.out.println(OPCION_SUCURSALES + ". Sucursales");
        System.out.println(OPCION_REPORTES + ". Reportes");
        System.out.println(OPCION_SALIR + ". Salir");
        System.out.print("Ingrese su opción: ");
        int opcion = sc.nextInt();
        sc.nextLine(); // Consumir el salto de línea
        return opcion;
    }
    
    /**
     * Ejecuta la opción seleccionada en el menú principal.
     * 
     * @param opcion La opción seleccionada por el usuario
     * @param sc Scanner para leer la entrada del usuario
     * @return true si el sistema debe continuar ejecutándose, false para salir
     */
    private static boolean ejecutarOpcion(int opcion, Scanner sc) {
        switch (opcion) {
            case OPCION_PRESTAMOS:
                ejecutarMenuPrestamos(sc);
                return true;
            case OPCION_LIBROS:
                ejecutarMenuLibros(sc);
                return true;
            case OPCION_USUARIOS:
                ejecutarMenuUsuarios(sc);
                return true;
            case OPCION_SUCURSALES:
                ejecutarMenuSucursales(sc);
                return true;
            case OPCION_REPORTES:
                ejecutarMenuReportes(sc);
                return true;
            case OPCION_SALIR:
                System.out.println("Saliendo del sistema. ¡Hasta luego!");
                return false;
            default:
                System.out.println("Opción no válida. Por favor, intente de nuevo.");
                return true;
        }
    }
    
    /**
     * Muestra y maneja el menú de gestión de préstamos.
     * 
     * @param sc Scanner para leer la entrada del usuario
     */
    private static void ejecutarMenuPrestamos(Scanner sc) {
        System.out.println("--- MENÚ GESTIÓN DE PRÉSTAMOS ---");
        System.out.println(OPCION_UNO + ". Prestar libro");
        System.out.println(OPCION_DOS + ". Devolver libro");
        System.out.println(OPCION_TRES + ". Extender fecha de préstamo");
        System.out.println(OPCION_CUATRO + ". Mostrar préstamos activos de un usuario");
        System.out.println(OPCION_CINCO + ". Buscar libros disponibles por título");
        System.out.println(OPCION_VOLVER + ". Volver al menú principal");
        System.out.print("Ingrese su opción: ");
        int opcion = sc.nextInt();
        sc.nextLine();
        
        switch (opcion) {
            case OPCION_UNO:
                String rut = solicitarString("Ingrese el RUT del usuario:", sc);
                String titulo = solicitarString("Ingrese el título del libro (o parte de él):", sc);
                System.out.println(gestorBiblioteca.ejecutarOpcionPrestamos(OPCION_UNO, rut, titulo));
                break;
            case OPCION_DOS:
                rut = solicitarString("Ingrese el RUT del usuario:", sc);
                titulo = solicitarString("Ingrese el título del libro a devolver (o parte de él):", sc);
                System.out.println(gestorBiblioteca.ejecutarOpcionPrestamos(OPCION_DOS, rut, titulo));
                break;
            case OPCION_TRES:
                rut = solicitarString("Ingrese el RUT del usuario:", sc);
                titulo = solicitarString("Ingrese el título del libro a extender (o parte de él):", sc);
                System.out.println(gestorBiblioteca.ejecutarOpcionPrestamos(OPCION_TRES, rut, titulo));
                break;
            case OPCION_CUATRO:
                rut = solicitarString("Ingrese el RUT del usuario:", sc);
                System.out.println(gestorBiblioteca.ejecutarOpcionPrestamos(OPCION_CUATRO, rut));
                break;
            case OPCION_CINCO:
                titulo = solicitarString("Ingrese el título a buscar (o parte de él):", sc);
                System.out.println(gestorBiblioteca.buscarLibrosDisponibles(titulo));
                break;
            case OPCION_VOLVER:
                break;
            default:
                System.out.println("Opción no válida.");
                break;
        }
    }
    
    /**
     * Muestra y maneja el menú de gestión de libros.
     * 
     * @param sc Scanner para leer la entrada del usuario
     */
    private static void ejecutarMenuLibros(Scanner sc) {
        System.out.println("--- MENÚ GESTIÓN DE LIBROS ---");
        System.out.println(OPCION_UNO + ". Transferir libro a otra sucursal");
        System.out.println(OPCION_DOS + ". Mostrar todos los libros");
        System.out.println(OPCION_TRES + ". Buscar libro");
        System.out.println(OPCION_VOLVER + ". Volver al menú principal");
        System.out.print("Ingrese su opción: ");
        int opcion = sc.nextInt();
        sc.nextLine();
        
        switch (opcion) {
            case OPCION_UNO:
                String titulo = solicitarString("Ingrese el título del libro a transferir:", sc);
                String codigoDestino = solicitarString("Ingrese el código de la sucursal de destino:", sc);
                System.out.println(gestorBiblioteca.ejecutarOpcionLibros(OPCION_UNO, titulo, codigoDestino));
                break;
            case OPCION_DOS:
                System.out.println(gestorBiblioteca.ejecutarOpcionLibros(OPCION_DOS));
                break;
            case OPCION_TRES:
                String tipoBusqueda = solicitarString("Ingrese el tipo de búsqueda (" + 
                    BUSQUEDA_POR_TITULO + ": título, " + BUSQUEDA_POR_AUTOR + ": autor):", sc);
                String valor = solicitarString("Ingrese el valor a buscar:", sc);
                System.out.println(gestorBiblioteca.ejecutarOpcionLibros(OPCION_TRES, tipoBusqueda, valor));
                break;
            case OPCION_VOLVER:
                break;
            default:
                System.out.println("Opción no válida.");
                break;
        }
    }

    /**
     * Muestra y maneja el menú de gestión de usuarios.
     * 
     * @param sc Scanner para leer la entrada del usuario
     */
    private static void ejecutarMenuUsuarios(Scanner sc) {
        System.out.println("--- MENÚ GESTIÓN DE USUARIOS ---");
        System.out.println(OPCION_UNO + ". Registrar nuevo usuario");
        System.out.println(OPCION_DOS + ". Cambiar sucursal de usuario");
        System.out.println(OPCION_TRES + ". Eliminar usuario");
        System.out.println(OPCION_CUATRO + ". Mostrar datos de usuario");
        System.out.println(OPCION_VOLVER + ". Volver al menú principal");
        System.out.print("Ingrese su opción: ");
        int opcion = sc.nextInt();
        sc.nextLine();
        
        switch (opcion) {
            case OPCION_UNO:
                String rut = solicitarString("Ingrese el RUT del usuario:", sc);
                String nombre = solicitarString("Ingrese el nombre del usuario:", sc);
                String codigoSucursal = solicitarString("Ingrese el código de la sucursal a afiliar:", sc);
                System.out.println(gestorBiblioteca.ejecutarOpcionUsuarios(OPCION_UNO, rut, nombre, codigoSucursal));
                break;
            case OPCION_DOS:
                rut = solicitarString("Ingrese el RUT del usuario:", sc);
                codigoSucursal = solicitarString("Ingrese el nuevo código de sucursal:", sc);
                System.out.println(gestorBiblioteca.ejecutarOpcionUsuarios(OPCION_DOS, rut, codigoSucursal));
                break;
            case OPCION_TRES:
                rut = solicitarString("Ingrese el RUT del usuario:", sc);
                System.out.println(gestorBiblioteca.ejecutarOpcionUsuarios(OPCION_TRES, rut));
                break;
            case OPCION_CUATRO:
                rut = solicitarString("Ingrese el RUT del usuario:", sc);
                System.out.println(gestorBiblioteca.ejecutarOpcionUsuarios(OPCION_CUATRO, rut));
                break;
            case OPCION_VOLVER:
                break;
            default:
                System.out.println("Opción no válida.");
                break;
        }
    }
    
    /**
     * Muestra y maneja el menú de gestión de sucursales.
     * 
     * @param sc Scanner para leer la entrada del usuario
     */
    private static void ejecutarMenuSucursales(Scanner sc) {
        System.out.println("--- MENÚ GESTIÓN DE SUCURSALES ---");
        System.out.println(OPCION_UNO + ". Crear nueva sucursal");
        System.out.println(OPCION_DOS + ". Eliminar sucursal");
        System.out.println(OPCION_TRES + ". Mostrar todas las sucursales");
        System.out.println(OPCION_VOLVER + ". Volver al menú principal");
        System.out.print("Ingrese su opción: ");
        int opcion = sc.nextInt();
        sc.nextLine();
        
        switch (opcion) {
            case OPCION_UNO:
                String nombre = solicitarString("Ingrese el nombre de la sucursal:", sc);
                String direccion = solicitarString("Ingrese la dirección de la sucursal:", sc);
                String codigo = solicitarString("Ingrese el código único de la sucursal:", sc);
                System.out.println(gestorBiblioteca.ejecutarOpcionSucursales(OPCION_UNO, nombre, direccion, codigo));
                break;
            case OPCION_DOS:
                codigo = solicitarString("Ingrese el código de la sucursal a eliminar:", sc);
                System.out.println(gestorBiblioteca.ejecutarOpcionSucursales(OPCION_DOS, codigo));
                break;
            case OPCION_TRES:
                System.out.println(gestorBiblioteca.ejecutarOpcionSucursales(OPCION_TRES));
                break;
            case OPCION_VOLVER:
                break;
            default:
                System.out.println("Opción no válida.");
                break;
        }
    }
    
    /**
     * Muestra y maneja el menú de reportes del sistema.
     * 
     * @param sc Scanner para leer la entrada del usuario
     */
    private static void ejecutarMenuReportes(Scanner sc) {
        System.out.println("--- MENÚ DE REPORTES ---");
        System.out.println(OPCION_UNO + ". Libros más prestados por sucursal");
        System.out.println(OPCION_DOS + ". Usuarios con más préstamos activos");
        System.out.println(OPCION_TRES + ". Préstamos vencidos");
        System.out.println(OPCION_CUATRO + ". Estadísticas generales del sistema");
        System.out.println(OPCION_VOLVER + ". Volver al menú principal");
        System.out.print("Ingrese su opción: ");
        int opcion = sc.nextInt();
        sc.nextLine();
        System.out.println(gestorBiblioteca.ejecutarOpcionReportes(opcion));
    }
    
    /**
     * Método utilitario para solicitar una entrada de texto al usuario.
     * 
     * @param mensaje El mensaje a mostrar al usuario
     * @param sc Scanner para leer la entrada del usuario
     * @return La cadena ingresada por el usuario
     */
    private static String solicitarString(String mensaje, Scanner sc) {
        System.out.println(mensaje);
        return sc.nextLine();
    }
}