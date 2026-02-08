package ups.edu.tarea_u4;

import java.util.*;

public class ProblemaOptimizado {

    public static void main(String[] args) {
        System.out.println("=== PROBLEMA DE OPTIMIZACION: TWO SUM ===");
        System.out.println("Enunciado: Encontrar par de numeros que sumen X.\n");
        
        int n = 80000; 
        int[] datos = new int[n];
        Random r = new Random();
        
        System.out.println("Generando " + n + " datos aleatorios...");
        for(int i=0; i<n; i++) {
            datos[i] = r.nextInt(100000); 
        }
        
        
        int objetivo = datos[n-2] + datos[n-1];
        
        System.out.println("Objetivo a encontrar: Dos numeros que sumen " + objetivo);

        // -+-+- SOLUCION 1: FUERZA BRUTA -+-+-
        long inicio = System.nanoTime();
        boolean res1 = solucionIneficiente(datos, objetivo);
        long fin = System.nanoTime();
        System.out.println("1. Solucion Generica (Bucles Anidados - O(n^2)):");
        System.out.println("   Tiempo: " + (fin - inicio) + " ns");
        System.out.println("   Resultado: " + res1);

        // -+-+- SOLUCION 2: OPTIMIZADA -+-+-
        inicio = System.nanoTime();
        boolean res2 = solucionOptimizada(datos, objetivo);
        fin = System.nanoTime();
        System.out.println("\n2. Solucion Optimizada (Uso de Hashing - O(n)):");
        System.out.println("   Tiempo: " + (fin - inicio) + " ns");
        System.out.println("   Resultado: " + res2);
    }

    public static boolean solucionIneficiente(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean solucionOptimizada(int[] arr, int target) {
        HashSet<Integer> vistos = new HashSet<>();
        for (int num : arr) {
            int complemento = target - num;
            if (vistos.contains(complemento)) {
                return true;
            }
            vistos.add(num);
        }
        return false;
    }
}