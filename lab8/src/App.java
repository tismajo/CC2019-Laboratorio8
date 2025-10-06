public class App {

    // --------------------------------------------------------
    // EJERCICIO 1
    // Complejidad: O(n^2 log n)
    // --------------------------------------------------------
    static void function1(int n) {
        int counter = 0;
        for (int i = n / 2; i <= n; i++) {
            for (int j = 1; j + n / 2 <= n; j++) {
                for (int k = 1; k <= n; k = k * 2) {
                    counter++;
                }
            }
        }
        // System.out.println("Counter = " + counter); // opcional
    }

    // --------------------------------------------------------
    // EJERCICIO 2
    // Complejidad: O(n)
    // --------------------------------------------------------
    static void function2(int n) {
        if (n <= 1) return;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                // En lugar de imprimir, hacemos una operación dummy
                // para evitar que el tiempo se distorsione por el I/O
                int x = i + j;
                break; // rompe el bucle interno inmediatamente
            }
        }
    }

    // --------------------------------------------------------
    // EJERCICIO 3
    // Complejidad: O(n^2)
    // --------------------------------------------------------
    static void function3(int n) {
        for (int i = 1; i <= n / 3; i++) {
            for (int j = 1; j <= n; j += 4) {
                int x = i + j; // operación dummy
            }
        }
    }

    // --------------------------------------------------------
    // MÉTODO PRINCIPAL
    // --------------------------------------------------------
    public static void main(String[] args) {
        int[] inputs = {1, 10, 100, 1000, 10000, 100000, 1000000};

        // --------------------- EJERCICIO 1 ---------------------
        System.out.printf("%n%-10s %-30s%n", "n", "Ejercicio 1: Tiempo (ms)");
        System.out.println("------------------------------------------------------");
        for (int n : inputs) {
            long start = System.nanoTime();
            function1(n);
            long end = System.nanoTime();
            double timeMs = (end - start) / 1_000_000.0;
            System.out.printf("%-10d %-30.5f%n", n, timeMs);
        }

        // --------------------- EJERCICIO 2 ---------------------
        System.out.printf("%n%-10s %-30s%n", "n", "Ejercicio 2: Tiempo (ms)");
        System.out.println("------------------------------------------------------");
        for (int n : inputs) {
            long start = System.nanoTime();
            function2(n);
            long end = System.nanoTime();
            double timeMs = (end - start) / 1_000_000.0;
            System.out.printf("%-10d %-30.5f%n", n, timeMs);
        }

        // --------------------- EJERCICIO 3 ---------------------
        System.out.printf("%n%-10s %-30s%n", "n", "Ejercicio 3: Tiempo (ms)");
        System.out.println("------------------------------------------------------");
        for (int n : inputs) {
            long start = System.nanoTime();
            function3(n);
            long end = System.nanoTime();
            double timeMs = (end - start) / 1_000_000.0;
            System.out.printf("%-10d %-30.5f%n", n, timeMs);
        }
    }
}
