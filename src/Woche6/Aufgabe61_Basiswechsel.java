package Woche6;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

/**
 * Aufgabe 6.1: Basiswechsel einer Zahl n in eine Basis b (2 <= b <= 10).
 *
 * Idee:
 * Wir teilen n wiederholt durch b und merken uns den Rest r = n % b.
 * Der neue Wert von n ist der ganzzahlige Quotient q = n / b.
 * Da die Reste in umgekehrter Reihenfolge ausgegeben werden müssen,
 * legen wir sie auf einen Stack (LIFO) und holen sie am Ende wieder herunter.
 */
public class Aufgabe61_Basiswechsel {

    /**
     * Wandelt eine nicht-negative ganze Zahl n in die Darstellung zur Basis b um.
     */
    public static String zuBasis(int n, int b) {
        if (n < 0) {
            throw new IllegalArgumentException("n muss >= 0 sein.");
        }
        if (b < 2 || b > 10) {
            throw new IllegalArgumentException("Die Basis b muss zwischen 2 und 10 liegen.");
        }
        if (n == 0) {
            return "0";
        }

        // Stack speichert die Reste, damit wir sie rückwärts ausgeben können
        Deque<Integer> reste = new ArrayDeque<>();

        while (n > 0) {
            int quotient = n / b;
            int rest = n % b;
            reste.push(rest);
            n = quotient;
        }

        StringBuilder ergebnis = new StringBuilder();
        while (!reste.isEmpty()) {
            ergebnis.append(reste.pop());
        }
        return ergebnis.toString();
    }

    private static void testeBeispiele() {
        System.out.println("=== Automatische Tests (Aufgabe 6.1) ===");
        System.out.println("1073 zur Basis 5  -> " + zuBasis(1073, 5) + " (erwartet: 13243)");
        System.out.println("42 zur Basis 2    -> " + zuBasis(42, 2) + " (erwartet: 101010)");
        System.out.println("255 zur Basis 8   -> " + zuBasis(255, 8) + " (erwartet: 377)");
        System.out.println("0 zur Basis 2     -> " + zuBasis(0, 2) + " (erwartet: 0)");
    }

    public static void main(String[] args) {
        testeBeispiele();

        System.out.println("\n=== Eigene Eingabe testen ===");
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Bitte Zahl n (>= 0) eingeben: ");
            if (!scanner.hasNextInt()) {
                return;
            }
            int n = scanner.nextInt();

            System.out.print("Bitte Basis b (2 bis 10) eingeben: ");
            if (!scanner.hasNextInt()) {
                return;
            }
            int b = scanner.nextInt();

            System.out.println(n + " zur Basis " + b + " = " + zuBasis(n, b));
        }
    }
}
