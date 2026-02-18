import exceptions.InvalidDNIException;
import exceptions.InvalidRootException;

import java.util.InputMismatchException;
import java.util.Scanner;

import static utils.Utils.calcularEdad;
import static utils.Utils.validarContrasenya;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int anyo = sc.nextInt();
        try {
            calcularEdad(anyo);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            sc.nextLine();
        }
        String contrasenya = sc.nextLine();
        try {
            validarContrasenya(contrasenya);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void ejercicio1() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un número");
        try {
            int n1 = sc.nextInt();
            System.out.println("Introduce otro número");
            int n2 = sc.nextInt();
            int res = n1 / n2;
            System.out.println(res);
        } catch (InputMismatchException e) {
            System.out.println("Debes introducir un número entero");
        } catch (ArithmeticException e) {
            System.out.println("No se puede dividir entre 0");
        }
    }

    public static void ejercicio2() {
        int[] numeros = {5, 3, 8};
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Introduce un índice");
            int indice = sc.nextInt();
            System.out.println(numeros[indice]);
        } catch (InputMismatchException e) {
            System.out.println("Debes introducir un número entero");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("El índice está fuera de rango");
        }
    }

    public static void ejercicio3() {
        Scanner sc = new Scanner(System.in);
        boolean valido = false;
        while (!valido) {
            System.out.println("Introduce un número");
            try {
                int n = sc.nextInt();
                System.out.println("OK");
                valido = true;
            } catch (InputMismatchException e) {
                System.out.println("Error, no es un número");
                sc.nextLine();
            }
        }
    }
}