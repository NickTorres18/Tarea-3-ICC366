
import java.util.Arrays;
import java.util.Random;
public class MergeSortAnalyzer {

    public static void mergeSort(int[] arr) {
        int n = arr.length;
        //Si el arreglo tiene 1 o ningun elemento, ya está ordenado.
        if (n < 2) {
            return;
        }

        //DIVIDIR
        int mid = n / 2;
        int[] left = Arrays.copyOfRange(arr, 0, mid);
        int[] right = Arrays.copyOfRange(arr, mid, n);

        //CONQUISTAR (Llamadas Recursivas)
        mergeSort(left);
        mergeSort(right);

        //COMBINAR (FUSIONAR)
        merge(arr, left, right);
    }


    private static void merge(int[] arr, int[] left, int[] right) {
        int i = 0, j = 0, k = 0;
        int lenL = left.length;
        int lenR = right.length;

        // Bucle principal: compara elementos de left y right y los coloca en arr.
        while (i < lenL && j < lenR) {
            if (left[i] <= right[j]) { // Mantiene la estabilidad al elegir 'left' en caso de igualdad.
                arr[k++] = left[i++];
            } else {
                arr[k++] = right[j++];
            }
        }

        // Copia los elementos restantes (si los hay) de left.
        while (i < lenL) {
            arr[k++] = left[i++];
        }

        // Copia los elementos restantes (si los hay) de right.
        while (j < lenR) {
            arr[k++] = right[j++];
        }
    }


    public static int[] generateRandomArray(int size) {
        Random rand = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(size * 10); // Números aleatorios entre 0 y size*10
        }
        return arr;
    }


    public static void main(String[] args) {
        // Tamaños de listas solicitados.
        int[] sizes = {100, 1000, 10000, 100000};

        System.out.println("--- Medición de Tiempos de Ejecución de Merge Sort ---");
        System.out.println("Tamaño (N)\tTiempo (ms)");
        System.out.println("----------------------------------------");

        for (int size : sizes) {
            // 1. Generar la lista aleatoria
            int[] originalArray = generateRandomArray(size);

            // Crear una copia para ordenar, manteniendo el original para futuras pruebas si fuera necesario.
            int[] arrayToSort = Arrays.copyOf(originalArray, size);

            // 2. Medir el tiempo de ejecución
            long startTime = System.nanoTime(); // Inicia la medición

            // Ejecutar la función Merge Sort
            mergeSort(arrayToSort);

            long endTime = System.nanoTime(); // Termina la medición

            // 3. Calcular tiempo y presentar resultados
            // Se usa el tiempo en nanosegundos y se convierte a milisegundos.
            double durationMs = (endTime - startTime) / 1_000_000.0;

            System.out.printf("%d\t\t%.4f%n", size, durationMs);
        }
    }
}
