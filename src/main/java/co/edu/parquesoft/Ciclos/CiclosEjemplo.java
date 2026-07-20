package co.edu.parquesoft.Ciclos;

import java.util.Scanner;

public class CiclosEjemplo {

    static void main(){

        //Pedir un numero N, SUMAR TODOS LOS NUMEROS DEL 1 A N

        Scanner sc = new Scanner(System.in);
        IO.println("Ingrese el numero: ");
        int n = sc.nextInt();

        int suma = 0;

        for ( int i = 1; i <= n ; i++){
            suma = suma + 1;
        }
        IO.println("Total: " + suma);



    }
}
