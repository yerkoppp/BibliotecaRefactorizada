package gestion;

import java.util.ArrayList;

public class GestorBiblioteca {
    private GestorSucursal gestorSucursales;
    private GestorUsuario gestorUsuario;
    private GestorLibro gestorLibros;
    private GestorPrestamo gestorPrestamos;
    
    // El constructor recibe las listas de datos y crea los gestores
    public GestorBiblioteca(ArrayList<Sucursal> sucursales, ArrayList<Usuario> usuarios, ArrayList<Libro> libros, ArrayList<Prestamo> prestamos) {
        this.gestorSucursales = new GestorSucursal();
        this.gestorUsuario = new GestorUsuario();
        this.gestorLibros = new GestorLibro();
        this.gestorPrestamos = new GestorPrestamo(prestamos);
    }
    
    /*public String gestionarNuevoPrestamo(String rutUsuario, String isbnLibro) {
        // Lógica de negocio orquestada
        Usuario usuario = gestorUsuario.buscarUsuario(rutUsuario);
        Libro libro = gestorLibros.buscarLibro(isbnLibro);

        if (usuario != null && libro != null) {
            return gestorPrestamos.prestarLibro(usuario, libro); // El gestor de préstamos hace la validación
        }
        return "Error: Usuario o libro no encontrado.";
    }*/
    
    
}
