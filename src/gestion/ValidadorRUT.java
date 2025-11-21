/**
 * @author Yerko Osorio
 * @version 1.5
 */
package gestion;

/**
 * Clase utilitaria para validar RUTs (Rol Único Tributario) chilenos.
 * Provee métodos estáticos para verificar la validez del formato y del dígito
 * verificador, así como para normalizar y formatear la presentación del RUT.
 * Esta clase no necesita ser instanciada.
 *
 */
public class ValidadorRUT {
    
	/**
     * Valida si un RUT (Rol Único Tributario) tiene el formato correcto (7 u 8 dígitos
     * más guión y dígito verificador) y si su dígito verificador es válido según el
     * algoritmo chileno (Módulo 11).
     * @param rut El RUT a validar (ejemplo de formato: "12345678-9" o "12345678-K").
     * @return {@code true} si el RUT es válido, {@code false} en caso contrario.
     */
    public static boolean esRutValido(String rut) {
        if (rut == null || rut.trim().isEmpty()) {
            return false;
        }
        
        rut = rut.trim().toUpperCase();
        
        // Verificar formato básico (7 u 8 dígitos seguidos de guión y un dígito o 'K')
        if (!rut.matches("^\\d{7,8}-[\\dK]$")) {
            return false;
        }
        
        // Separar número y dígito verificador
        String[] partes = rut.split("-");
        String numero = partes[0];
        String digitoVerificador = partes[1];
        
        // Calcular dígito verificador
        return calcularDigitoVerificador(numero).equals(digitoVerificador);
    }
    
    /**
     * Normaliza un RUT eliminando puntos y espacios en blanco, y convirtiéndolo a mayúsculas.
     * Este proceso es crucial para estandarizar el RUT antes de su validación o uso.
     * @param rut El RUT a normalizar (puede incluir puntos, guiones y espacios).
     * @return El RUT normalizado (ej. "12345678-K"), o {@code null} si el RUT de entrada era {@code null}.
     */
    public static String normalizarRut(String rut) {
        if (rut == null) {
            return null;
        }
        return rut.trim()
                 .replace(".", "")
                 .replace(" ", "")
                 .toUpperCase();
    }
    
    /**
     * Calcula el dígito verificador (DV) correspondiente a la parte numérica de un RUT,
     * utilizando el algoritmo chileno (Módulo 11).
     * @param numero La parte numérica del RUT (solo dígitos, sin guión ni DV).
     * @return El dígito verificador calculado como una cadena ("0" a "9" o "K").
     */
    private static String calcularDigitoVerificador(String numero) {
        int suma = 0;
        int multiplicador = 2;
        
        // Recorrer el número de derecha a izquierda
        for (int i = numero.length() - 1; i >= 0; i--) {
            suma += Character.getNumericValue(numero.charAt(i)) * multiplicador;
            multiplicador++;
            if (multiplicador > 7) {
                multiplicador = 2;
            }
        }
        
        int resto = suma % 11;
        int digitoCalculado = 11 - resto;
        
        if (digitoCalculado == 11) {
            return "0";
        } else if (digitoCalculado == 10) {
            return "K";
        } else {
            return String.valueOf(digitoCalculado);
        }
    }
    
    /**
     * Formatea un RUT válido agregando puntos como separadores de miles y el guión
     * antes del dígito verificador, según el formato estándar chileno.
     * @param rut El RUT a formatear (debe ser un RUT con formato simple o normalizado).
     * @return El RUT formateado (ej: "12.345.678-9"). Si el RUT de entrada no es válido, se devuelve sin cambios.
     */
    public static String formatearRut(String rut) {
        if (!esRutValido(rut)) {
            return rut; // Devolver sin cambios si no es válido
        }
        
        rut = normalizarRut(rut);
        String[] partes = rut.split("-");
        String numero = partes[0];
        String dv = partes[1];
        
        // Agregar puntos cada 3 dígitos de derecha a izquierda
        StringBuilder numeroFormateado = new StringBuilder();
        for (int i = numero.length() - 1, contador = 0; i >= 0; i--, contador++) {
            if (contador > 0 && contador % 3 == 0) {
                numeroFormateado.insert(0, ".");
            }
            numeroFormateado.insert(0, numero.charAt(i));
        }
        
        return numeroFormateado.toString() + "-" + dv;
    }
}