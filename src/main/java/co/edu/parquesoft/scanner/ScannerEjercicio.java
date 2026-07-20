package co.edu.parquesoft.scanner;

import java.util.Scanner;

public class ScannerEjercicio {

    static void main (){

        Scanner sc = new Scanner(System.in);
        IO.println("Ingrese el primer Numero: ");
        double primerNumero = sc.nextDouble();

        IO.println("Ingrese el segundo Numero: ");
        double segundoNumero = sc.nextDouble();

        double suma = primerNumero + segundoNumero;
        double resta = primerNumero - segundoNumero;
        double multiplicacion = primerNumero * segundoNumero;
        double divicion = primerNumero / segundoNumero;
        double modulo = primerNumero % segundoNumero;


        IO.println("Suma: " + suma);
        IO.println("Resta: " +resta);
        IO.println("Multiplicacion: " + multiplicacion);
        IO.println("Divicion: " + divicion);
        IO.println("Modulo: " + modulo);
    }
}
