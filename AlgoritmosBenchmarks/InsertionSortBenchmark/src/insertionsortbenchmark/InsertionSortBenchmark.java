
package insertionsortbenchmark;

import java.util.Random;

public class InsertionSortBenchmark {

    // Metodo de ordenamiento por insercion
    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

// Metodo para generar un arreglo aleatorio
    public static int[] generarArreglo(int tam) {
        Random rand = new Random();
        int[] arr = new int[tam];
        for (int i = 0; i < tam; i++) {
            arr[i] = rand.nextInt(1000000);
        }
        return arr;
    }

// Metodo para calcular el tiempo promedio
    public static long tiempoPromedio(int tam, int repeticiones) {
        long total = 0;
        for (int i = 0; i < repeticiones; i++) {
            int[] arr = generarArreglo(tam);
            long inicio = System.nanoTime();
            insertionSort(arr);
            long fin = System.nanoTime();
            total += (fin - inicio);
        }
        return total / repeticiones;
    }

    public static void main(String[] args) {
        int[] tamanos = {100, 1000, 10000, 100000, 500000, 1000000};
        int repeticiones = 10;

        System.out.println("ESTUDIO DE RENDIMIENTO - METODO INSERCION\n");
        System.out.println("Tamaño\t\tTiempo promedio (ns)");

        for (int t : tamanos) {
            long promedio = tiempoPromedio(t, repeticiones);
            System.out.println(t + "\t\t" + promedio);
        }
    }
}
