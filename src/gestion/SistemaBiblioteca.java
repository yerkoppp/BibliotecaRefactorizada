package gestion;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class SistemaBiblioteca {

    static Scanner sc = new Scanner(System.in);
    static GestorBiblioteca gestor;

    public static void main(String[] args) {

        ArrayList<Sucursal> sucursales = new ArrayList<>();
        ArrayList<Prestamo> prestamos = new ArrayList<>();
        HashMap<String, Usuario> usuariosPorRUT = new HashMap<>();
        HashMap<String, Libro> librosPorISBN = new HashMap<>();
        HashMap<String, Sucursal> sucursalesPorCodigo = new HashMap<>();

        gestor = new GestorBiblioteca(sucursales, prestamos, usuariosPorRUT, librosPorISBN, sucursalesPorCodigo, sc);

        mostrarBienvenida();

        do {
            int opcion = Menu.mostrarMenu();
            ejecutarOpcion(opcion);
        } while (true);
    }

    public static void ejecutarOpcion(int opcion) {
        String mensaje = "";
        switch (opcion) {
            case 1: // Menú de Préstamos
                int opcionPrestamo = Menu.mostrarSubMenuPrestamos();
                mensaje = gestor.ejecutarOpcionPrestamos(opcionPrestamo);
                break;
            case 2: // Menú de Usuarios
                int opcionUsuario = Menu.mostrarSubMenuUsuarios();
                mensaje = gestor.ejecutarOpcionUsuarios(opcionUsuario);
                break;
            case 3: // Menú de Libros
                int opcionLibro = Menu.mostrarSubMenuLibros();
                mensaje = gestor.ejecutarOpcionLibros(opcionLibro);
                break;
            case 4: // Menú de Sucursales
                int opcionSucursal = Menu.mostrarSubMenuSucursales();
                mensaje = gestor.ejecutarOpcionSucursales(opcionSucursal);
                break;
            case 5: // Menú de Reportes
                int opcionReporte = Menu.mostrarSubMenuReportes();
                mensaje = gestor.ejecutarOpcionReportes(opcionReporte);
                break;
            case 6: // Datos de prueba
                gestor.cargarDatosDePrueba();
                mensaje = "Datos de prueba cargados exitosamente.";
                break;
            case 0:
                System.out.println("Saliendo del sistema...");
                sc.close();
                System.exit(0);
                break;
            default:
                mensaje = "Opción no válida. Por favor, intente de nuevo.";
                break;
        }
        System.out.println(mensaje);
    }

    public static void mostrarBienvenida() {
        StringBuilder sb = new StringBuilder();
        sb.append("=".repeat(50)).append("\n");
        sb.append("-".repeat(6)).append(" BIENVENIDO AL SISTEMA DE BIBLIOTECA ").append("-".repeat(6)).append("\n");
        sb.append("=".repeat(50)).append("\n\n");
        sb.append("Por favor, seleccione una opción para comenzar.\n\n");
        sb.append("Si no desea cargar los datos de prueba, ingrese '0' en el menú principal y siga las instrucciones.\n");
        sb.append("=".repeat(50)).append("\n");
        System.out.println(sb.toString());
    }
}