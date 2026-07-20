package co.edu.parquesoft.Condicionales;

import java.util.Scanner;

public class CondicionalesEjercicio {

    static void main() {

        Scanner sc = new Scanner(System.in);
        IO.println("Ingrese su Nota: (0-100) ");

        int nota = sc.nextInt();

        if (nota < 0 || nota > 100) {
            IO.println("Nota no Valida: ");
        } else if (nota >= 90) {
            IO.println("HONOR");
        } else if (nota >= 60) {
            IO.println("APROBADO");
        } else if (nota >= 30) {
            IO.println("RECUPERE");
        } else {
            IO.println("REPROBADO");


        }
    }
}
