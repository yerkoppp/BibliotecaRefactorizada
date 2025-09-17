package gestion;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class GestorUsuario {
    private ArrayList<Sucursal> sucursales;
    private HashMap<String, Usuario> usuariosPorRUT;
    private Scanner sc; // Se pasa el Scanner como un atributo para las solicitudes

    public GestorUsuario(ArrayList<Sucursal> sucursales) {
        this.sucursales = sucursales;
        this.usuariosPorRUT = new HashMap<>();
        this.sc = new Scanner(System.in); // O se pasa desde el main para no crear múltiples instancias
    }

    public String registrarUsuario() {
        // La lógica de solicitar datos debe estar aquí, o en una clase auxiliar `Consola`
        // para no romper la regla de que solo SistemaBiblioteca imprime
        // Para este ejemplo, lo dejaremos aquí
        
        String nombre = solicitarString("Ingrese el nombre del usuario:");
        String rut = solicitarRUTValido("Ingrese el RUT del usuario");
        // ...
        
        StringBuilder sb = new StringBuilder();
        sb.append("Usuario registrado exitosamente: ").append(nuevoUsuario.toString());
        return sb.toString();
    }

    public String eliminarUsuario(String rutUsuario) {
        StringBuilder sb = new StringBuilder();
        // Lógica de eliminación
        // ...
        return sb.toString();
    }

    // Métodos auxiliares...
    private String solicitarString(String mensaje) {
        System.out.println(mensaje);
        return sc.nextLine();
    }
    // ...
}