package co.edu.parquesoft.Arreglos;

import java.util.Scanner;

public class ArreglosEjercicio {

         static void main() {
        Scanner sc = new Scanner(System.in);
        double[] notas = new double[5];
        double suma = 0;
        double max = 0;

        // 1. Pedir notas y calcular suma
        for (int i = 0; i < notas.length; i++) {
            IO.print("Ingresa la Nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
            suma += notas[i];
        }

        // 4. Usar for-each para buscar la nota más alta
        for (double nota : notas) {
            // 3. Comparar con if dentro del bucle
            if (nota > max) {
                max = nota;
            }
        }

        // Imprimir resultados
        IO.println("La nota mas alta es: " + max);
        IO.println("Promedio: " + (suma / notas.length));

        sc.close();
    }
}