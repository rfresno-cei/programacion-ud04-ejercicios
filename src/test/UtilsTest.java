package test;

import exceptions.InvalidDNIException;
import exceptions.InvalidRootException;
import org.junit.jupiter.api.Test;
import utils.Utils;

import static org.junit.jupiter.api.Assertions.*;

class UtilsTest {

    @Test
    void calcularEdad() throws IllegalArgumentException {
        int edad = Utils.calcularEdad(2010);
        assertEquals(16, edad);
    }

    @Test
    void calcularEdad2() throws IllegalArgumentException {
        int edad = Utils.calcularEdad(2000);
        assertEquals(26, edad);
    }

    @Test
    void calcularEdadError() {
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            Utils.calcularEdad(2027);
        });
        assertEquals("Edad no válida", e.getMessage());
    }

    @Test
    void validarContrasenya() throws Exception {
        boolean valida = Utils.validarContrasenya("12345678910");
        assertTrue(valida);
    }

    @Test
    void validarContrasenya2() throws Exception {
        boolean valida = Utils.validarContrasenya("alskdhcjuwkakjshdkajs");
        assertTrue(valida);
    }

    @Test
    void validarContrasenyaError() {
        Exception e = assertThrows(Exception.class, () -> {
            Utils.validarContrasenya("123");
        });
        assertEquals("Contraseña no válida", e.getMessage());
    }

    @Test
    void validarDNI() throws InvalidDNIException {
        boolean valido = Utils.validarDNI(49820193, "P");
        assertTrue(valido);
    }

    @Test
    void validarDNI2() throws InvalidDNIException {
        boolean valido = Utils.validarDNI(19380164, "L");
        assertTrue(valido);
    }

    @Test
    void validarDNIError() {
        Exception e = assertThrows(InvalidDNIException.class, () -> {
            Utils.validarDNI(19380164, "X");
        });
        assertEquals("DNI no válido", e.getMessage());
    }

    @Test
    void raizCuadrada() throws InvalidRootException {
        double res = Utils.raizCuadrada(144);
        assertEquals(12, res);
    }

    @Test
    void raizCuadrada2() throws InvalidRootException {
        double res = Utils.raizCuadrada(9);
        assertEquals(3, res);
    }

    @Test
    void raizCuadradaError() {
        Exception e = assertThrows(InvalidRootException.class, () -> {
            Utils.raizCuadrada(-100);
        });
        assertEquals("Número negativo", e.getMessage());
    }
}