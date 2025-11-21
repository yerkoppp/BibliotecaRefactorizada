/**
 * @author Yerko Osorio
 * @version 1.5
 */
package gestion;

import java.util.Scanner;

/**
 * Clase utilitaria encargada de generar el contenido de texto de todos los menús
 * de la aplicación y de capturar la entrada del usuario de manera validada.
 *
 * <p>El diseño se adhiere al principio de que solo la clase principal (main)
 * debe manejar la impresión por consola, mientras que esta clase solo
 * retorna cadenas (Strings) con el formato del menú.</p>
 *
 */
public class Menu {
    
	/**
     * Objeto Scanner para la lectura de la entrada del usuario desde la consola.
     */
    private Scanner sc;
    
    /**
     * Constructor de la clase Menu.
     * Recibe y almacena el objeto Scanner compartido por la aplicación.
     *
     * @param sc El objeto Scanner para manejar la entrada de datos.
     */
    public Menu(Scanner sc) {
        this.sc = sc;
    }
    
    /**
     * Método para capturar una opción numérica ingresada por el usuario,
     * realizando una validación básica para asegurar que sea un entero.
     * El bucle consume entradas no válidas hasta que se introduce un número.
     *
     * @return El número entero de la opción seleccionada.
     */
    public int capturarOpcion() {
        while (!sc.hasNextInt()) {
            sc.next(); // Consume entrada inválida
        }
        int opcionSeleccionada = sc.nextInt();
        sc.nextLine(); // Consume el resto de la línea
        return opcionSeleccionada;
    }
    
    /**
     * Solicita una línea de texto completa al usuario.
     *
     * @param mensaje Se incluye como parámetro, aunque la clase no imprime,
     * para mantener la consistencia con una posible evolución.
     * @return La línea de texto ingresada por el usuario.
     */
    public String solicitarTexto(String mensaje) {
        return sc.nextLine();
    }
    
    /**
     * Genera el menú principal del sistema de gestión de bibliotecas.
     *
     * @return Una cadena de texto formateada que representa el menú principal.
     */
    public String generarMenuPrincipal() {
        StringBuilder menu = new StringBuilder();
        int numeroOpcion = 1;
        menu.append("\n").append("*".repeat(17)).append(" Menú Principal ").append("*".repeat(17)).append("\n");
        menu.append(String.format("(%d) Sucursales.\n", numeroOpcion++));
        menu.append(String.format("(%d) Libros.\n", numeroOpcion++));
        menu.append(String.format("(%d) Préstamos.\n", numeroOpcion++));
        menu.append(String.format("(%d) Usuarios.\n", numeroOpcion++));
        menu.append(String.format("(%d) Reportes.\n", numeroOpcion++));
        menu.append(String.format("(%d) Salir.\n", numeroOpcion++));
        menu.append("\nIngrese el número de la opción seleccionada:");
        return menu.toString();
    }
    
    /**
     * Genera el submenú de gestión de sucursales.
     *
     * @return Una cadena de texto formateada que representa las opciones de sucursal.
     */
    public String generarSubmenuSucursales() {
        StringBuilder menu = new StringBuilder();
        int numeroOpcion = 0;
        
        menu.append("\n").append("-".repeat(20)).append(" Sucursales ").append("-".repeat(20)).append("\n");
        menu.append(String.format("(%d) <-- Volver al menú principal.\n", numeroOpcion++));
        menu.append(String.format("(%d) Crear nueva sucursal.\n", numeroOpcion++));
        menu.append(String.format("(%d) Eliminar sucursal.\n", numeroOpcion++));
        menu.append(String.format("(%d) Mostrar todas las sucursales.\n", numeroOpcion++));
        menu.append(String.format("(%d) Mostrar libros de una sucursal.\n", numeroOpcion++));
        menu.append("\nIngrese el número de la opción seleccionada:");
        return menu.toString();
    }
    
    /**
     * Genera el submenú de gestión de libros y opciones de búsqueda.
     *
     * @return Una cadena de texto formateada que representa las opciones de libros.
     */
    public String generarSubmenuLibros() {
        StringBuilder menu = new StringBuilder();
        int numeroOpcion = 0;
        
        menu.append("\n").append("-".repeat(22)).append(" Libros ").append("-".repeat(22)).append("\n");
        menu.append(String.format("(%d) <-- Volver al menú principal.\n", numeroOpcion++));
        menu.append(String.format("(%d) Mostrar todos los libros.\n", numeroOpcion++));
        menu.append(String.format("(%d) Mostrar sólo los disponibles.\n", numeroOpcion++));
        menu.append(String.format("(%d) Transferir libro de sucursal.\n", numeroOpcion++));
        menu.append("Buscar libros por: ").append("-".repeat(22)).append("\n");
        menu.append(String.format("(%d) Título.\n", numeroOpcion++));
        menu.append(String.format("(%d) Autor.\n", numeroOpcion++));
        menu.append(String.format("(%d) Año.\n", numeroOpcion++));
        menu.append(String.format("(%d) ISBN.\n", numeroOpcion++));
        menu.append(String.format("(%d) Género.\n", numeroOpcion++));
        menu.append(String.format("(%d) Sucursal.\n", numeroOpcion++));
        menu.append("\nIngrese el número de la opción seleccionada:");
        return menu.toString();
    }
    
    /**
     * Genera el submenú de gestión de préstamos, incluyendo prestar, devolver,
     * extender y consultar historiales.
     *
     * @return Una cadena de texto formateada que representa las opciones de préstamos.
     */
    public String generarSubmenuPrestamos() {
        StringBuilder menu = new StringBuilder();
        int numeroOpcion = 0;
        
        menu.append("\n").append("-".repeat(22)).append(" Préstamos ").append("-".repeat(22)).append("\n");
        menu.append(String.format("(%d) <-- Volver al menú principal.\n", numeroOpcion++));
        menu.append(String.format("(%d) Prestar libro.\n", numeroOpcion++));
        menu.append(String.format("(%d) Devolver libro.\n", numeroOpcion++));
        menu.append(String.format("(%d) Extender fecha de devolución.\n", numeroOpcion++));
        menu.append(String.format("(%d) Mostrar préstamos activos del usuario.\n", numeroOpcion++));
        menu.append(String.format("(%d) Mostrar historial de préstamos del usuario.\n", numeroOpcion++));
        menu.append(String.format("(%d) Buscar libros disponibles por título.\n", numeroOpcion++));
        menu.append("\nIngrese el número de la opción seleccionada:");
        return menu.toString();
    }
    
    /**
     * Genera el submenú de gestión de usuarios, incluyendo registro, edición y afiliación.
     *
     * @return Una cadena de texto formateada que representa las opciones de usuarios.
     */
    public String generarSubmenuUsuarios() {
        StringBuilder menu = new StringBuilder();
        int numeroOpcion = 0;
        
        menu.append("\n").append("-".repeat(22)).append(" Usuarios ").append("-".repeat(22)).append("\n");
        menu.append(String.format("(%d) <-- Volver al menú principal.\n", numeroOpcion++));
        menu.append(String.format("(%d) Registrar Usuario.\n", numeroOpcion++));
        menu.append(String.format("(%d) Editar Usuario.\n", numeroOpcion++));
        menu.append(String.format("(%d) Cambiar Sucursal de Usuario.\n", numeroOpcion++));
        menu.append(String.format("(%d) Eliminar Usuario.\n", numeroOpcion++));
        menu.append(String.format("(%d) Mostrar datos de Usuario.\n", numeroOpcion++));
        menu.append("\nIngrese el número de la opción seleccionada:");
        return menu.toString();
    }
    
    /**
     * Genera el submenú con las opciones específicas para la edición de datos de un usuario.
     *
     * @return Una cadena de texto formateada que representa las opciones de edición.
     */
    public String generarSubmenuEditarUsuario() {
        StringBuilder menu = new StringBuilder();
        int numeroOpcion = 0;
        
        menu.append("\n").append("-".repeat(22)).append(" Editar Usuario ").append("-".repeat(22)).append("\n");
        menu.append(String.format("(%d) <-- Salir.\n", numeroOpcion++));
        menu.append(String.format("(%d) Editar nombre Usuario.\n", numeroOpcion++));
        menu.append(String.format("(%d) Editar RUT.\n", numeroOpcion++));
        menu.append(String.format("(%d) Editar correo.\n", numeroOpcion++));
        menu.append("\nIngrese el número de la opción seleccionada:");
        return menu.toString();
    }
    
    /**
     * Genera el submenú para acceder a los diferentes reportes estadísticos del sistema.
     *
     * @return Una cadena de texto formateada que representa las opciones de reportes.
     */
    public String generarSubmenuReportes() {
        StringBuilder menu = new StringBuilder();
        int numeroOpcion = 0;
        
        menu.append("\n").append("-".repeat(22)).append(" Reportes ").append("-".repeat(22)).append("\n");
        menu.append(String.format("(%d) <-- Volver al menú principal.\n", numeroOpcion++));
        menu.append(String.format("(%d) Libros más prestados por sucursal.\n", numeroOpcion++));
        menu.append(String.format("(%d) Usuarios con más préstamos activos.\n", numeroOpcion++));
        menu.append(String.format("(%d) Préstamos vencidos.\n", numeroOpcion++));
        menu.append(String.format("(%d) Estadísticas generales del sistema.\n", numeroOpcion++));
        menu.append("\nIngrese el número de la opción seleccionada:");
        return menu.toString();
    }
    
    /**
     * Genera el mensaje de error estándar para entradas numéricas inválidas.
     *
     * @return El mensaje de error.
     */
    public String generarMensajeErrorEntrada() {
        return "Entrada inválida. Por favor, ingrese un número.";
    }
    
    /**
     * Genera el mensaje de bienvenida al iniciar el sistema.
     *
     * @return Una cadena de texto formateada con el mensaje de bienvenida.
     */
    public String generarMensajeBienvenida() {
        StringBuilder mensaje = new StringBuilder();
        mensaje.append("=".repeat(60)).append("\n");
        mensaje.append("     ¡BIENVENIDO AL SISTEMA DE GESTIÓN DE BIBLIOTECAS!").append("\n");
        mensaje.append("=".repeat(60)).append("\n");
        mensaje.append("Este sistema le permite gestionar sucursales, libros, usuarios,").append("\n");
        mensaje.append("préstamos y generar reportes de manera integrada.").append("\n");
        mensaje.append("=".repeat(60));
        return mensaje.toString();
    }
    
    /**
     * Genera el mensaje de despedida al finalizar la ejecución del programa.
     *
     * @return Una cadena de texto formateada con el mensaje de despedida.
     */
    public String generarMensajeDespedida() {
        StringBuilder mensaje = new StringBuilder();
        mensaje.append("\n").append("=".repeat(50)).append("\n");
        mensaje.append("    ¡GRACIAS POR USAR EL SISTEMA DE BIBLIOTECAS!").append("\n");
        mensaje.append("         Que tenga un excelente día.").append("\n");
        mensaje.append("=".repeat(50));
        return mensaje.toString();
    }
}