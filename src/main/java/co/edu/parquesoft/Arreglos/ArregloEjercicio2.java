package co.edu.parquesoft.Arreglos;

import java.util.Scanner;

public class ArregloEjercicio2 {

    static void main() {

        Scanner sc = new Scanner(System.in);

        IO.print("Ingrese el tamaño del arreglo (N): ");
        int n = sc.nextInt();

        if (n <= 0) {
            IO.println("El tamaño debe ser mayor a 0.");
        } else {
            int[] numeros = new int[n];
            int suma = 0;
            int max = Integer.MIN_VALUE;
            int min = Integer.MAX_VALUE;

            for (int i = 0; i < numeros.length; i++) {
                IO.print("Ingrese el número " + (i + 1) + ": ");
                numeros[i] = sc.nextInt();
                suma += numeros[i];
                if (numeros[i] > max) max = numeros[i];
                if (numeros[i] < min) min = numeros[i];
            }

            IO.println("Suma: " + suma);
            IO.println("Promedio: " + ((double) suma / n));
            IO.println("Máximo: " + max);
            IO.println("Mínimo: " + min);

            IO.print("[");
            for (int i = 0; i < numeros.length; i++) {
                IO.print(numeros[i] + (i < numeros.length - 1 ? ", " : ""));
            }
            IO.println("]");
        }
        sc.close();
    }
}
