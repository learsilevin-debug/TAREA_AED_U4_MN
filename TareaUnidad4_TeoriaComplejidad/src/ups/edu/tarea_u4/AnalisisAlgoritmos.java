package ups.edu.tarea_u4;

import java.util.*;

public class AnalisisAlgoritmos {

    public static void main(String[] args) {
    	System.out.println("=== TAREA UNIDAD 4: TEORIA DE LA COMPLEJIDAD ===");
        
        // 1. GENERACION DE LA MATRIZ 1000x1000 (
        int filas = 1000;
        int cols = 1000;
        int[][] matriz = new int[filas][cols]; 
        Random rand = new Random();
        
        System.out.println("1. Matriz generada de " + filas + "x" + cols + "");
        // Llenamos la matriz con numeros positivos y negativos
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < cols; j++) {
                matriz[i][j] = rand.nextInt(100001) - 50000; 
            }
        }
        System.out.println("-> Matriz creada en memoria.\n");

        // Aplanamos la matriz a un arreglo lineal para poder ordenar y buscar
        int totalElementos = filas * cols;
        int[] datosLineales = new int[totalElementos];
        int k = 0;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < cols; j++) {
                datosLineales[k++] = matriz[i][j];
            }
        }

        // --- PARTE A: BUSQUEDAS (Numero x y -x) ---
        // Elegimos un numero 'x' que seguro existe
        int x = datosLineales[rand.nextInt(totalElementos)];
        int xNegativo = -x; 
        
        System.out.println("-+-+- PRUEBAS DE BUSQUEDA -+-+-");
        System.out.println("Buscando x = " + x + " y su opuesto -x = " + xNegativo);

        // 1. Busqueda Secuencial (x y -x)
        long inicio = System.nanoTime();
        busquedaSecuencial(datosLineales, x);
        busquedaSecuencial(datosLineales, xNegativo);
        long fin = System.nanoTime();
        System.out.println("a) Busqueda Secuencial : " + (fin - inicio) + " ns");

        // Ordenamos para las siguientes busquedas
        int[] datosOrdenados = datosLineales.clone();
        Arrays.sort(datosOrdenados); 

        // 2. Busqueda Binaria (x y -x)
        inicio = System.nanoTime();
        busquedaBinaria(datosOrdenados, x);
        busquedaBinaria(datosOrdenados, xNegativo);
        fin = System.nanoTime();
        System.out.println("b) Busqueda Binaria :    " + (fin - inicio) + " ns");
        
        // 3. Busqueda Interpolacion (x y -x)
        inicio = System.nanoTime();
        busquedaInterpolacion(datosOrdenados, x);
        busquedaInterpolacion(datosOrdenados, xNegativo);
        fin = System.nanoTime();
        System.out.println("c) Busqueda Interpolacion : " + (fin - inicio) + " ns");


        // --- PARTE B: ORDENAMIENTOS ---
        System.out.println("\n-+-+- PRUEBAS DE ORDENAMIENTO -+-+-");
        
        // Muestra PEQUENA (10,000 datos) para algoritmos lentos
        int tamanoMuestra = 10000; 
        int[] muestraPequena = Arrays.copyOf(datosLineales, tamanoMuestra);
        int[] muestraGrande = datosLineales.clone(); 
        
        System.out.println(">> Algoritmos Lentos (O(n^2)) - Muestra de " + tamanoMuestra + " elementos:");

        // 1. Bubble Sort
        int[] copiaBubble = muestraPequena.clone();
        inicio = System.nanoTime();
        bubbleSort(copiaBubble);
        fin = System.nanoTime();
        System.out.println("- Bubble Sort:    " + (fin - inicio) + " ns");

        // 2. Insertion Sort
        int[] copiaInsertion = muestraPequena.clone();
        inicio = System.nanoTime();
        insertionSort(copiaInsertion);
        fin = System.nanoTime();
        System.out.println("- Insertion Sort: " + (fin - inicio) + " ns");

        System.out.println("\n>> Algoritmos Rapidos - Matriz completa (" + totalElementos + " elementos):");
        
        // 3. Shell Sort
        int[] copiaShell = muestraGrande.clone();
        inicio = System.nanoTime();
        shellSort(copiaShell);
        fin = System.nanoTime();
        System.out.println("- Shell Sort:     " + (fin - inicio) + " ns");

        // 4. Merge Sort
        int[] copiaMerge = muestraGrande.clone();
        inicio = System.nanoTime();
        mergeSort(copiaMerge, copiaMerge.length);
        fin = System.nanoTime();
        System.out.println("- Merge Sort:     " + (fin - inicio) + " ns");
        
        // 5. Counting Sort
        int[] copiaCounting = muestraGrande.clone();
        inicio = System.nanoTime();
        countingSort(copiaCounting);
        fin = System.nanoTime();
        System.out.println("- Counting Sort:  " + (fin - inicio) + " ns");

        // 6. Radix Sort
        int[] copiaRadix = muestraGrande.clone();
        inicio = System.nanoTime();
        radixSort(copiaRadix);
        fin = System.nanoTime();
        System.out.println("- Radix Sort:     " + (fin - inicio) + " ns");
    }

    // --- METODOS DE BUSQUEDA ---
    public static int busquedaSecuencial(int[] arr, int x) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) return i;
        }
        return -1;
    }

    public static int busquedaBinaria(int[] arr, int x) {
        int inicio = 0, fin = arr.length - 1;
        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;
            if (arr[medio] == x) return medio;
            if (arr[medio] < x) inicio = medio + 1;
            else fin = medio - 1;
        }
        return -1;
    }
    
    public static int busquedaInterpolacion(int[] arr, int x) {
        int lo = 0, hi = (arr.length - 1);
        while (lo <= hi && x >= arr[lo] && x <= arr[hi]) {
            if (lo == hi) {
                if (arr[lo] == x) return lo;
                return -1;
            }
            long numerador = (long)(x - arr[lo]) * (hi - lo);
            int pos = lo + (int)(numerador / (arr[hi] - arr[lo]));
            if (arr[pos] == x) return pos;
            if (arr[pos] < x) lo = pos + 1;
            else hi = pos - 1;
        }
        return -1;
    }

    // --- METODOS DE ORDENAMIENTO ---
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; ++i) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
    }

    public static void shellSort(int[] arr) {
        int n = arr.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i += 1) {
                int temp = arr[i];
                int j;
                for (j = i; j >= gap && arr[j - gap] > temp; j -= gap)
                    arr[j] = arr[j - gap];
                arr[j] = temp;
            }
        }
    }

    public static void mergeSort(int[] a, int n) {
        if (n < 2) return;
        int mid = n / 2;
        int[] l = new int[mid];
        int[] r = new int[n - mid];
        System.arraycopy(a, 0, l, 0, mid);
        System.arraycopy(a, mid, r, 0, n - mid);
        mergeSort(l, mid);
        mergeSort(r, n - mid);
        merge(a, l, r, mid, n - mid);
    }
    public static void merge(int[] a, int[] l, int[] r, int left, int right) {
        int i = 0, j = 0, k = 0;
        while (i < left && j < right) {
            if (l[i] <= r[j]) a[k++] = l[i++];
            else a[k++] = r[j++];
        }
        while (i < left) a[k++] = l[i++];
        while (j < right) a[k++] = r[j++];
    }

    public static void countingSort(int[] arr) {
        int max = Arrays.stream(arr).max().getAsInt();
        int min = Arrays.stream(arr).min().getAsInt();
        int range = max - min + 1;
        int count[] = new int[range];
        int output[] = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            count[arr[i] - min]++; 
        }
        for (int i = 1; i < count.length; i++) {
            count[i] += count[i - 1];
        }
        for (int i = arr.length - 1; i >= 0; i--) {
            output[count[arr[i] - min] - 1] = arr[i];
            count[arr[i] - min]--;
        }
        System.arraycopy(output, 0, arr, 0, arr.length);
    }
    
    public static void radixSort(int[] arr) {
        int min = Arrays.stream(arr).min().getAsInt();
        if (min < 0) {
             for(int i=0; i<arr.length; i++) arr[i] -= min;
        }
        int max = Arrays.stream(arr).max().getAsInt();
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countSortRadix(arr, exp);
        }
        if (min < 0) {
             for(int i=0; i<arr.length; i++) arr[i] += min;
        }
    }

    public static void countSortRadix(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];
        Arrays.fill(count, 0);
        for (int i = 0; i < n; i++) count[(arr[i] / exp) % 10]++;
        for (int i = 1; i < 10; i++) count[i] += count[i - 1];
        for (int i = n - 1; i >= 0; i--) {
            output[count[(arr[i] / exp) % 10] - 1] = arr[i];
            count[(arr[i] / exp) % 10]--;
        }
        System.arraycopy(output, 0, arr, 0, n);
    }
}