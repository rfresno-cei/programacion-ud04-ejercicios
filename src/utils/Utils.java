package utils;

import exceptions.InvalidDNIException;
import exceptions.InvalidRootException;

public class Utils {
    public static int calcularEdad(int anyoNacimiento) throws IllegalArgumentException {
        int anyoActual = 2026;
        int edad = anyoActual - anyoNacimiento;
        if (edad < 0 || edad > 150) {
            throw new IllegalArgumentException("Edad no válida");
        }
        return edad;
    }

    public static boolean validarContrasenya(String contrasenya) throws Exception {
        if (contrasenya.length() < 10) {
            throw new Exception("Contraseña no válida");
        }
        return true;
    }

    public static boolean validarDNI(int numero, String letra) throws InvalidDNIException {
        String[] letras = {"T","R","W","A","G","M","Y","F","P","D","X","B","N","J","Z","S","Q","V","H","L","C","K","E"};
        int resto = numero % letras.length;
        String l = letras[resto];
        if (!l.equals(letra)) {
            throw new InvalidDNIException("DNI no válido");
        } else {
            return true;
        }
    }

    public static double raizCuadrada(double numero) throws InvalidRootException {
        if (numero < 0) {
            throw new InvalidRootException("Número negativo");
        }
        return Math.sqrt(numero);
    }
}
