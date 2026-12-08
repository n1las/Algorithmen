package Woche6;

import java.util.Scanner;

/**
 * Aufgabe 6.3: Berechnung des n-ten Glieds der Fibonacci-Folge mit einer Queue.
 *
 * Idee:
 * In der Queue liegen immer genau die letzten beiden Fibonacci-Zahlen: [f(i-2), f(i-1)].
 * In jedem Schritt:
 * 1. f(i-2) vorne aus der Queue nehmen (dequeue).
 * 2. f(i-1) vorne anschauen (peek), ohne es zu entfernen.
 * 3. Beide addieren und f(i) = f(i-2) + f(i-1) hinten anfügen (enqueue).
 * Danach enthält die Queue [f(i-1), f(i)].
 */
public class Aufgabe63_Fibonacci {

    /**
     * Berechnet f(n) mit f(1) = 1, f(2) = 1 und f(n) = f(n-1) + f(n-2) für n >= 3.
     */
    public static long fibonacci(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n muss >= 1 sein.");
        }
        if (n == 1 || n == 2) {
            return 1;
        }

        QueueArray<Long> queue = new QueueArray<>(4);
        queue.enqueue(1L); // f(1)
        queue.enqueue(1L); // f(2)

        for (int i = 3; i <= n; i++) {
            long vorletzte = queue.dequeue(); // f(i-2) entfernen
            long letzte = queue.peek();       // f(i-1) bleibt in der Queue
            queue.enqueue(vorletzte + letzte);
        }

        // Jetzt stehen [f(n-1), f(n)] in der Queue -> f(n-1) entfernen, f(n) zurückgeben
        queue.dequeue();
        return queue.dequeue();
    }

    private static void testeBeispiele() {
        System.out.println("=== Automatische Tests (Aufgabe 6.3) ===");
        for (int n = 1; n <= 10; n++) {
            System.out.printf("f(%2d) = %d%n", n, fibonacci(n));
        }
    }

    public static void main(String[] args) {
        testeBeispiele();

        System.out.println("\n=== Eigene Eingabe testen ===");
        System.out.print("Bitte n (>= 1) eingeben: ");
        try (Scanner scanner = new Scanner(System.in)) {
            if (scanner.hasNextInt()) {
                int n = scanner.nextInt();
                System.out.println("f(" + n + ") = " + fibonacci(n));
            }
        }
    }
}
