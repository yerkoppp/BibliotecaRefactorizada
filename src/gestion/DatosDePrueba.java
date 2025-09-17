package gestion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Arrays;

public class DatosDePrueba {

    private ArrayList<Sucursal> sucursales;
    private ArrayList<Prestamo> prestamos;
    private HashMap<String, Usuario> usuariosPorRUT;
    private HashMap<String, Libro> librosPorISBN;
    private HashMap<String, Sucursal> sucursalesPorCodigo;

    public DatosDePrueba(ArrayList<Sucursal> sucursales, ArrayList<Prestamo> prestamos, HashMap<String, Usuario> usuariosPorRUT, HashMap<String, Libro> librosPorISBN, HashMap<String, Sucursal> sucursalesPorCodigo) {
        this.sucursales = sucursales;
        this.prestamos = prestamos;
        this.usuariosPorRUT = usuariosPorRUT;
        this.librosPorISBN = librosPorISBN;
        this.sucursalesPorCodigo = sucursalesPorCodigo;
    }

    public void cargarDatos() {
        if (!sucursales.isEmpty()) {
            return; // Ya se cargaron los datos
        }

        // Crear Sucursales
        Sucursal sucCentral = new Sucursal("Biblioteca Central", "Av. Principal 123", "CENTRAL");
        Sucursal sucSur = new Sucursal("Sucursal Sur", "Calle Sur 456", "SUR");
        sucursales.addAll(Arrays.asList(sucCentral, sucSur));
        sucursalesPorCodigo.put("CENTRAL", sucCentral);
        sucursalesPorCodigo.put("SUR", sucSur);

        // Crear Usuarios
        Usuario u1 = new Usuario("María", "12345678-5", sucCentral);
        Usuario u2 = new Usuario("Pedro", "98765432-1", sucCentral);
        Usuario u3 = new Usuario("Laura", "11223344-K", sucSur);
        Usuario u4 = new Usuario("Diego", "55667788-9", sucSur);
        Usuario u5 = new Usuario("Roberto", "88776655-4", sucCentral);
        sucCentral.getUsuariosAfiliados().add(u1);
        sucCentral.getUsuariosAfiliados().add(u2);
        sucCentral.getUsuariosAfiliados().add(u5);
        sucSur.getUsuariosAfiliados().add(u3);
        sucSur.getUsuariosAfiliados().add(u4);
        usuariosPorRUT.put("12345678-5", u1);
        usuariosPorRUT.put("98765432-1", u2);
        usuariosPorRUT.put("11223344-K", u3);
        usuariosPorRUT.put("55667788-9", u4);
        usuariosPorRUT.put("88776655-4", u5);
        
        // Crear Libros
        Libro l1 = new Libro("Cien Años de Soledad", "Gabriel García Márquez", "978-0307455298", "Realismo Mágico", sucCentral);
        Libro l2 = new Libro("El Señor de los Anillos", "J.R.R. Tolkien", "978-0618053267", "Fantasía", sucCentral);
        Libro l3 = new Libro("1984", "George Orwell", "978-0451524935", "Distopía", sucSur);
        Libro l4 = new Libro("Crónica de una Muerte Anunciada", "Gabriel García Márquez", "978-0307389771", "Novela", sucCentral);
        Libro l5 = new Libro("La Odisea", "Homero", "978-0140268867", "Épica", sucSur);
        Libro l6 = new Libro("El Principito", "Antoine de Saint-Exupéry", "978-0156013926", "Fábula", sucCentral);
        sucCentral.getColeccion().addAll(Arrays.asList(l1, l2, l4, l6));
        sucSur.getColeccion().addAll(Arrays.asList(l3, l5));
        librosPorISBN.put("978-0307455298", l1);
        librosPorISBN.put("978-0618053267", l2);
        librosPorISBN.put("978-0451524935", l3);
        librosPorISBN.put("978-0307389771", l4);
        librosPorISBN.put("978-0140268867", l5);
        librosPorISBN.put("978-0156013926", l6);

        // Crear Préstamos de prueba
        Prestamo p1 = new Prestamo(u1, l1, LocalDate.of(2025, 8, 1), LocalDate.of(2025, 8, 8));
        p1.getLibro().setDisponible(false);
        u1.librosPrestados.add(p1);

        Prestamo p2 = new Prestamo(u1, l2, LocalDate.of(2025, 8, 2), LocalDate.of(2025, 8, 9));
        p2.getLibro().setDisponible(false);
        u1.librosPrestados.add(p2);
        
        Prestamo p3 = new Prestamo(u3, l3, LocalDate.of(2025, 8, 5), LocalDate.of(2025, 8, 12));
        p3.getLibro().setDisponible(false);
        p3.setFechaVencimiento(LocalDate.of(2025, 8, 8)); // Vencido para prueba
        u3.librosPrestados.add(p3);

        Prestamo p4 = new Prestamo(u4, l5, LocalDate.of(2025, 8, 5), LocalDate.of(2025, 8, 12));
        p4.getLibro().setDisponible(false);
        p4.setFechaVencimiento(LocalDate.of(2025, 8, 8)); // Vencido para prueba
        u4.librosPrestados.add(p4);
        
        Prestamo p5 = new Prestamo(u5, l6, LocalDate.of(2025, 8, 5), LocalDate.of(2025, 8, 12));
        p5.getLibro().setDisponible(false);
        p5.setFechaVencimiento(LocalDate.of(2025, 8, 8)); // Vencido para prueba
        u5.librosPrestados.add(p5);
        
        Prestamo p6 = new Prestamo(u1, l4, LocalDate.of(2025, 8, 10), LocalDate.of(2025, 8, 17));
        p6.getLibro().setDisponible(false);
        u1.librosPrestados.add(p6);
        
        Prestamo p7 = new Prestamo(u2, l4, LocalDate.of(2025, 7, 10), LocalDate.of(2025, 7, 17));
        p7.setFechaDevolucion(LocalDate.of(2025, 7, 15));
        p7.getLibro().setDisponible(true);

        prestamos.addAll(Arrays.asList(p1, p2, p3, p4, p5, p6, p7));
    }
}