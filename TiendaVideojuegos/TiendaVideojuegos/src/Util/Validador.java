/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
/**
 *
 * @author Santiago
 */
public class Validador {
 
    // Patrón para email: (ej. "usuario@dominio.com")
    private static final Pattern EMAIL_PATTERN = 
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$");

    // Patrón para nombres: (Solo letras y espacios)
    private static final Pattern NOMBRE_PATTERN = 
            Pattern.compile("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$");
    
    // Patrón para teléfono: (Solo números, 7-10 dígitos)
    private static final Pattern TELEFONO_PATTERN = 
            Pattern.compile("^\\d{7,10}$");
    
    // Patrón para números (precio/stock): (No negativos, puede tener decimales)
    private static final Pattern NUMERO_POSITIVO_PATTERN = 
            Pattern.compile("^\\d*(\\.\\d+)?$");
    
    
    // --- MÉTODOS PÚBLICOS ---

    public static boolean esEmailValido(String email) {
        if (email == null) return false;
        Matcher matcher = EMAIL_PATTERN.matcher(email);
        return matcher.matches();
    }

    public static boolean esNombreValido(String nombre) {
        if (nombre == null) return false;
        Matcher matcher = NOMBRE_PATTERN.matcher(nombre);
        return matcher.matches();
    }

    public static boolean esTelefonoValido(String telefono) {
        if (telefono == null) return false;
        Matcher matcher = TELEFONO_PATTERN.matcher(telefono);
        return matcher.matches();
    }
    
    public static boolean esNumeroPositivo(String numero) {
        if (numero == null || numero.isEmpty()) return false;
        Matcher matcher = NUMERO_POSITIVO_PATTERN.matcher(numero);
        return matcher.matches();
    }
    
}
