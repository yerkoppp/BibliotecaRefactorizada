package gestion;

/**
 * Clase utilitaria para validar RUTs chilenos.
 * Centraliza toda la lógica de validación de formato y dígito verificador.
 */
public class ValidadorRUT {
    
    /**
     * Valida si un RUT tiene el formato correcto y dígito verificador válido.
     * 
     * @param rut El RUT a validar (formato: 12345678-9 o 12345678-K)
     * @return true si el RUT es válido, false en caso contrario
     */
    public static boolean esRutValido(String rut) {
        if (rut == null || rut.trim().isEmpty()) {
            return false;
        }
        
        rut = rut.trim().toUpperCase();
        
        // Verificar formato básico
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
     * Normaliza un RUT quitando puntos y espacios, convirtiendo a mayúsculas.
     * 
     * @param rut El RUT a normalizar
     * @return El RUT normalizado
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
     * Calcula el dígito verificador de un RUT según el algoritmo chileno.
     * 
     * @param numero La parte numérica del RUT (sin guión ni dígito verificador)
     * @return El dígito verificador calculado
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
     * Formatea un RUT agregando puntos y guión si no los tiene.
     * 
     * @param rut El RUT a formatear
     * @return El RUT formateado (ej: 12.345.678-9)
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