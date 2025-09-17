package gestion;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class GestorBiblioteca {

    private GestorLibro gestorLibros;
    private GestorUsuario gestorUsuarios;
    private GestorPrestamo gestorPrestamos;
    private GestorReportes gestorReportes;
    private GestorSucursal gestorSucursal;
    private DatosDePrueba datosDePrueba;

    public GestorBiblioteca(ArrayList<Sucursal> sucursales, ArrayList<Prestamo> prestamos, HashMap<String, Usuario> usuariosPorRUT, HashMap<String, Libro> librosPorISBN, HashMap<String, Sucursal> sucursalesPorCodigo, Scanner sc) {
        this.gestorLibros = new GestorLibro(sucursales, librosPorISBN, sc);
        this.gestorUsuarios = new GestorUsuario(sucursales, usuariosPorRUT, sc);
        this.gestorPrestamos = new GestorPrestamo(sucursales, prestamos, usuariosPorRUT, sc);
        this.gestorSucursal = new GestorSucursal(sucursales, sucursalesPorCodigo, sc);
        this.gestorReportes = new GestorReportes(sucursales, prestamos, sc);
        this.datosDePrueba = new DatosDePrueba(sucursales, prestamos, usuariosPorRUT, librosPorISBN, sucursalesPorCodigo);
    }

    // Métodos para delegar a los gestores correspondientes
    public String ejecutarOpcionPrestamos(int opcion) {
        return gestorPrestamos.ejecutarOpcion(opcion);
    }

    public String ejecutarOpcionUsuarios(int opcion) {
        return gestorUsuarios.ejecutarOpcion(opcion);
    }
    
    public String ejecutarOpcionLibros(int opcion) {
        return gestorLibros.ejecutarOpcion(opcion);
    }
    
    public String ejecutarOpcionSucursales(int opcion) {
        return gestorSucursal.ejecutarOpcion(opcion);
    }
    
    public String ejecutarOpcionReportes(int opcion) {
        return gestorReportes.ejecutarOpcion(opcion);
    }
    
    public void cargarDatosDePrueba() {
        datosDePrueba.llenarDatosPrueba();
    }
}

