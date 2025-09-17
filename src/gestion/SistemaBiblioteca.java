package gestion;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.regex.Pattern;

public class SistemaBiblioteca {
    
    // El escáner se cierra en la clase principal
    private static Scanner sc = new Scanner(System.in);
    
    // Colecciones de datos compartidas por todo el sistema
    private static ArrayList<Sucursal> sucursales = new ArrayList<>();
    private static ArrayList<Prestamo> prestamos = new ArrayList<>();
    private static HashMap<String, Usuario> usuariosPorRUT = new HashMap<>();
    private static HashMap<String, Libro> librosPorISBN = new HashMap<>();
    private static HashMap<String, Sucursal> sucursalesPorCodigo = new HashMap<>();

    // Orquestador central del sistema
    private static GestorBiblioteca gestorBiblioteca = new GestorBiblioteca(sucursales, prestamos, usuariosPorRUT, librosPorISBN, sucursalesPorCodigo);
    
    public static void main(String[] args) {
        mostrarBienvenida();
        gestorBiblioteca.cargarDatosDePrueba();

        boolean continuar = true;
        do {
            try {
                int opcion = mostrarMenuPrincipal();
                ejecutarOpcion(opcion);
                System.out.println("=".repeat(50));
            } catch (IllegalArgumentException e) {
                System.out.println("Error de entrada de datos: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Ha ocurrido un error inesperado: " + e.getMessage());
            }
        } while (continuar);
        
        sc.close();
    }
    
    private static void mostrarBienvenida() {
        System.out.println("=".repeat(50));
        System.out.println("-\".repeat(6) + \" BIENVENIDO AL SISTEMA DE BIBLIOTECA \" + \"-\".repeat(6));
        System.out.println("=".repeat(50));
        System.out.println("Se han cargado datos de prueba para iniciar el sistema.");
        System.out.println("=".repeat(50));
    }
    
    private static int mostrarMenuPrincipal() {
        System.out.println("Seleccione un gestor para interactuar:");
        System.out.println("1. Préstamos");
        System.out.println("2. Libros");
        System.out.println("3. Usuarios");
        System.out.println("4. Sucursales");
        System.out.println("5. Reportes");
        System.out.println("0. Salir");
        System.out.print("Ingrese su opción: ");
        int opcion = sc.nextInt();
        sc.nextLine(); // Consumir el salto de línea
        return opcion;
    }
    
    private static void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                ejecutarMenuPrestamos();
                break;
            case 2:
                ejecutarMenuLibros();
                break;
            case 3:
                ejecutarMenuUsuarios();
                break;
            case 4:
                ejecutarMenuSucursales();
                break;
            case 5:
                ejecutarMenuReportes();
                break;
            case 0:
                System.out.println("Saliendo del sistema. ¡Hasta luego!");
                // No es necesario un break, ya que el bucle `do-while` se encarga de esto.
                break;
            default:
                System.out.println("Opción no válida. Por favor, intente de nuevo.");
                break;
        }
    }
    
    private static void ejecutarMenuPrestamos() {
        System.out.println("--- MENÚ GESTIÓN DE PRÉSTAMOS ---");
        System.out.println("1. Prestar libro");
        System.out.println("2. Devolver libro");
        System.out.println("3. Extender fecha de préstamo");
        System.out.println("4. Mostrar préstamos activos de un usuario");
        System.out.println("0. Volver al menú principal");
        System.out.print("Ingrese su opción: ");
        int opcion = sc.nextInt();
        sc.nextLine();
        switch (opcion) {
            case 1:
                String rut = solicitarString("Ingrese el RUT del usuario:");
                String isbn = solicitarString("Ingrese el ISBN del libro:");
                System.out.println(gestorBiblioteca.ejecutarOpcionPrestamos(1, rut, isbn));
                break;
            case 2:
                rut = solicitarString("Ingrese el RUT del usuario:");
                isbn = solicitarString("Ingrese el ISBN del libro:");
                System.out.println(gestorBiblioteca.ejecutarOpcionPrestamos(2, rut, isbn));
                break;
            case 3:
                rut = solicitarString("Ingrese el RUT del usuario:");
                isbn = solicitarString("Ingrese el ISBN del libro:");
                System.out.println(gestorBiblioteca.ejecutarOpcionPrestamos(3, rut, isbn));
                break;
            case 4:
                rut = solicitarString("Ingrese el RUT del usuario:");
                System.out.println(gestorBiblioteca.ejecutarOpcionPrestamos(4, rut));
                break;
            case 0:
                break;
            default:
                System.out.println("Opción no válida.");
                break;
        }
    }
    
    private static void ejecutarMenuLibros() {
        System.out.println("--- MENÚ GESTIÓN DE LIBROS ---");
        System.out.println("1. Transferir libro a otra sucursal");
        System.out.println("2. Mostrar todos los libros");
        System.out.println("3. Buscar libro");
        System.out.println("0. Volver al menú principal");
        System.out.print("Ingrese su opción: ");
        int opcion = sc.nextInt();
        sc.nextLine();
        switch (opcion) {
            case 1:
                String isbn = solicitarString("Ingrese el ISBN del libro:");
                String codigoDestino = solicitarString("Ingrese el código de la sucursal de destino:");
                System.out.println(gestorBiblioteca.ejecutarOpcionLibros(1, isbn, codigoDestino));
                break;
            case 2:
                System.out.println(gestorBiblioteca.ejecutarOpcionLibros(2));
                break;
            case 3:
                String tipoBusqueda = solicitarString("Ingrese el tipo de búsqueda (1: título, 2: autor):");
                String valor = solicitarString("Ingrese el valor a buscar:");
                System.out.println(gestorBiblioteca.ejecutarOpcionLibros(3, tipoBusqueda, valor));
                break;
            case 0:
                break;
            default:
                System.out.println("Opción no válida.");
                break;
        }
    }

    private static void ejecutarMenuUsuarios() {
        System.out.println("--- MENÚ GESTIÓN DE USUARIOS ---");
        System.out.println("1. Registrar nuevo usuario");
        System.out.println("2. Cambiar sucursal de usuario");
        System.out.println("3. Eliminar usuario");
        System.out.println("4. Mostrar datos de usuario");
        System.out.println("0. Volver al menú principal");
        System.out.print("Ingrese su opción: ");
        int opcion = sc.nextInt();
        sc.nextLine();
        switch (opcion) {
            case 1:
                String rut = solicitarString("Ingrese el RUT del usuario:");
                String nombre = solicitarString("Ingrese el nombre del usuario:");
                String codigoSucursal = solicitarString("Ingrese el código de la sucursal a afiliar:");
                System.out.println(gestorBiblioteca.ejecutarOpcionUsuarios(1, nombre, rut, codigoSucursal));
                break;
            case 2:
                rut = solicitarString("Ingrese el RUT del usuario:");
                codigoSucursal = solicitarString("Ingrese el nuevo código de sucursal:");
                System.out.println(gestorBiblioteca.ejecutarOpcionUsuarios(2, rut, codigoSucursal));
                break;
            case 3:
                rut = solicitarString("Ingrese el RUT del usuario:");
                System.out.println(gestorBiblioteca.ejecutarOpcionUsuarios(3, rut));
                break;
            case 4:
                rut = solicitarString("Ingrese el RUT del usuario:");
                System.out.println(gestorBiblioteca.ejecutarOpcionUsuarios(4, rut));
                break;
            case 0:
                break;
            default:
                System.out.println("Opción no válida.");
                break;
        }
    }
    
    private static void ejecutarMenuSucursales() {
        System.out.println("--- MENÚ GESTIÓN DE SUCURSALES ---");
        System.out.println("1. Crear nueva sucursal");
        System.out.println("2. Eliminar sucursal");
        System.out.println("3. Mostrar todas las sucursales");
        System.out.println("0. Volver al menú principal");
        System.out.print("Ingrese su opción: ");
        int opcion = sc.nextInt();
        sc.nextLine();
        switch (opcion) {
            case 1:
                String nombre = solicitarString("Ingrese el nombre de la sucursal:");
                String direccion = solicitarString("Ingrese la dirección de la sucursal:");
                String codigo = solicitarString("Ingrese el código único de la sucursal:");
                System.out.println(gestorBiblioteca.ejecutarOpcionSucursales(1, nombre, direccion, codigo));
                break;
            case 2:
                codigo = solicitarString("Ingrese el código de la sucursal a eliminar:");
                System.out.println(gestorBiblioteca.ejecutarOpcionSucursales(2, codigo));
                break;
            case 3:
                System.out.println(gestorBiblioteca.ejecutarOpcionSucursales(3));
                break;
            case 0:
                break;
            default:
                System.out.println("Opción no válida.");
                break;
        }
    }
    
    private static void ejecutarMenuReportes() {
        System.out.println("--- MENÚ DE REPORTES ---");
        System.out.println("1. Libros más prestados por sucursal");
        System.out.println("2. Usuarios con más préstamos activos");
        System.out.println("3. Préstamos vencidos");
        System.out.println("4. Estadísticas generales del sistema");
        System.out.println("0. Volver al menú principal");
        System.out.print("Ingrese su opción: ");
        int opcion = sc.nextInt();
        sc.nextLine();
        System.out.println(gestorBiblioteca.ejecutarOpcionReportes(opcion));
    }
    
    // Métodos de utilidad para la entrada de datos
    private static String solicitarString(String mensaje) {
        System.out.println(mensaje);
        return sc.nextLine();
    }
}