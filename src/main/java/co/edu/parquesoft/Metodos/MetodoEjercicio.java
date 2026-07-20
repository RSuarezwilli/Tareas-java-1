package co.edu.parquesoft.Metodos;

import java.util.Scanner;

public class MetodoEjercicio {

    public static double sumar(double a, double b) {
        return a + b;
    }

    static double restar(double a, double b) {
        return a - b;
    }

    static double multiplicar(double a, double b) {
        return a * b;
    }

    static double dividir(double a, double b) {
        if (b == 0) {
            IO.println("Error: División por cero.");
            return 0;
        }
        return a / b;
    }

    public static boolean esPar(int n) {
        return n % 2 == 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        IO.println("Ingrese el primer numero: ");
        double a = sc.nextDouble();

        IO.println("Ingrese el segundo numero: ");
        double b = sc.nextDouble();

        IO.println("La suma es: " + sumar(a, b));
        IO.println("La resta es: " + restar(a, b));
        IO.println("La multiplicacion es: " + multiplicar(a, b));
        IO.println("La division es: " + dividir(a, b));

        int numeroEntero = (int) a;
        if (esPar(numeroEntero)) {
            IO.println("El número " + numeroEntero + " es par.");
        } else {
            IO.println("El número " + numeroEntero + " es impar.");
        }

        sc.close();
    }
}
