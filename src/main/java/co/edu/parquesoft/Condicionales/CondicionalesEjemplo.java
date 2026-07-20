package co.edu.parquesoft.Condicionales;

import java.util.Scanner;

public class CondicionalesEjemplo {

    static void main(){

        Scanner sc = new Scanner(System.in);
        IO.println("Ingrese SU Nota: (0-100): ");

        int nota = sc.nextInt();

        if(nota >=90){
            IO.println("HONOR");
        }else if(nota >=60){
            IO.println("APROBADO");
        }else{
            IO.println("REPROBADO");
        }
    }
}
