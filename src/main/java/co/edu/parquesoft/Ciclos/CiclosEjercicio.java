package co.edu.parquesoft.Ciclos;

import java.util.Scanner;

public class CiclosEjercicio {

    static void main(){


        Scanner sc = new Scanner(System.in);
        IO.println("Ingrese el numero de la tabla  de multiplicar: ");
        int tabla = sc.nextInt();

        IO.println("Ingrese el numero hasta el que quiere multiplicar la tabla anterios: ");
        int numero = sc.nextInt();

        int resultado = 0;
        for (int i = 1; i <= numero; i++) {
            resultado = tabla * i;
            IO.println(tabla + " * " + i + " = " + resultado);

        }
    }
}
