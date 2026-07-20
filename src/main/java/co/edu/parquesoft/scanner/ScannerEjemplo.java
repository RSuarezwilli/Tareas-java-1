package co.edu.parquesoft.scanner;

import java.util.Scanner;

public class
ScannerEjemplo {

    static void main (){

        Scanner sc = new Scanner(System.in);
        IO.println("Ingrese El Primer Numero: ");
        double primerNumero = sc.nextDouble();

        IO.println("Ingrese El segundo Numero: ");
        double segundoNumero = sc.nextDouble();

        double resta = primerNumero - segundoNumero;

        IO.println("Suma: " + (primerNumero + segundoNumero));
        IO.println("Resta: " + resta);

        }
    }
