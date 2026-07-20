package co.edu.parquesoft.Metodos;

import java.util.Scanner;

public class MetodosEjemplo {

    //Metodo de sumar
    public static double sumar(double a, double b){
        return a + b;
    }

    //Metodo de Restar

    static  double restar(double a, double b){
        return (a - b);
    }

    //Metodo Multiplicar
    static double multiplicar(double a, double b){
        return ( a * b);
    }

    // Metodo Dividir
     static double dividir( double a, double b){
        return a/b;
     }


    static void main() {
        Scanner sc = new Scanner(System.in);

        IO.println("Ingrese elprimer numero: ");
        double a = sc.nextDouble();
        IO.println("Ingrese el segundo numero: ");
        double b = sc.nextDouble();



        IO.println("la suma es: " + sumar(a,b));
        IO.println("la resta es: " + restar(a,b));
        IO.println("La multiplicacion es: " + multiplicar(a,b));
        IO.println("La Divicion es: " + dividir(a,b));

    }
}
