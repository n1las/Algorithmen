package Woche6;

import java.util.Scanner;

/**
 * Aufgabe 6.2: Kleinste positive Zahl aus 0en und 9en, die ein Vielfaches von N ist.
 *
 * Idee (analog zum Generieren von Binärzahlen mit einer Queue):
 * - Wir starten mit "9" in der QueueArray.
 * - In jedem Schritt holen wir die vorderste Zahl aus der Queue.
 * - Ist sie durch N teilbar, haben wir die kleinste Lösung gefunden (da die Queue
 *   die Zahlen der Größe nach in Breitensuche durchläuft: 9, 90, 99, 900, 909, ...).
 * - Andernfalls hängen wir "0" und "9" an und fügen beide wieder hinten an.
 * - Merksatz: Hatten wir denselben Rest modulo N schon einmal, brauchen wir
 *   diesen Zweig nicht weiterzuverfolgen (sonst würden wir nur größere Zahlen
 *   mit denselben Resten erzeugen).
 */
public class Aufgabe62_NullenUndNeunen {

    /**
     * Findet die kleinste positive Zahl (nur Ziffern '0' und '9'), die durch n teilbar ist.
     */
    public static String kleinstesVielfaches(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("N muss eine positive ganze Zahl (> 0) sein.");
        }

        QueueArray<String> queue = new QueueArray<>();
        boolean[] restGesehen = new boolean[n];

        queue.enqueue("9");

        while (!queue.isEmpty()) {
            String aktuell = queue.dequeue();
            int rest = berechneRest(aktuell, n);

            if (rest == 0) {
                return aktuell;
            }

            // Nur weiterverfolgen, wenn dieser Rest noch nicht vorgekommen ist
            if (!restGesehen[rest]) {
                restGesehen[rest] = true;
                queue.enqueue(aktuell + "0");
                queue.enqueue(aktuell + "9");
            }
        }

        return ""; // Wird für N > 0 mathematisch nie erreicht
    }

    /**
     * Berechnet (zahl mod n) ziffernweise, damit auch sehr lange Zahlen (ohne long-Überlauf) funktionieren.
     */
    private static int berechneRest(String zahl, int n) {
        int rest = 0;
        for (int i = 0; i < zahl.length(); i++) {
            int ziffer = zahl.charAt(i) - '0';
            rest = (rest * 10 + ziffer) % n;
        }
        return rest;
    }

    private static void testeBeispiele() {
        System.out.println("=== Automatische Tests (Aufgabe 6.2) ===");
        int[] testWerte = {1, 2, 5, 7, 9, 13, 23};
        for (int n : testWerte) {
            System.out.printf("N = %-3d -> %s%n", n, kleinstesVielfaches(n));
        }
    }

    public static void main(String[] args) {
        testeBeispiele();

        System.out.println("\n=== Eigene Eingabe testen ===");
        System.out.print("Bitte eine positive ganze Zahl N eingeben: ");
        try (Scanner scanner = new Scanner(System.in)) {
            if (scanner.hasNextInt()) {
                int n = scanner.nextInt();
                System.out.println("Kleinstes Vielfaches aus 0 und 9: " + kleinstesVielfaches(n));
            }
        }
    }
}
