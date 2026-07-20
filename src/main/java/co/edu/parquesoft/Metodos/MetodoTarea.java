package co.edu.parquesoft.Metodos;

public class MetodoTarea {

    static int sumarArray(int[] a) {
        int suma = 0;
        for (int i = 0; i < a.length; i++) {
            suma += a[i];
        }
        return suma;
    }

    static double promedioArray(int[] a) {
        return (double) sumarArray(a) / a.length;
    }

    static int maximoArray(int[] a) {
        int max = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] > max) {
                max = a[i];
            }
        }
        return max;
    }

     static void main() {
        // Array fijo requerido por la tarea
        int[] arreglo = {7, 9, 5, 8, 6};

        int suma = sumarArray(arreglo);
        double promedio = promedioArray(arreglo);
        int max = maximoArray(arreglo);

        // Resultados en consola
        IO.println("Suma del array: " + suma);
        IO.println("Promedio del array: " + promedio);
        IO.println("Valor máximo del array: " + max);
    }
}