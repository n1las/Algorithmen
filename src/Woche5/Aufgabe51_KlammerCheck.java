package Woche5;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

/**
 * Aufgabe 5.1: Klammern mit einem Stack überprüfen.
 *
 * Idee:
 * Wir gehen den String Zeichen für Zeichen von links nach rechts durch.
 * - Bei einer öffnenden Klammer '(', '[', '{' legen wir sie auf den Stack (push).
 * - Bei einer schließenden Klammer ')', ']', '}' schauen wir nach, ob oben auf
 *   dem Stack die genau passende öffnende Klammer liegt (pop).
 *   -> Warum? Nach dem LIFO-Prinzip (Last-In, First-Out) muss die zuletzt
 *      geöffnete Klammer immer als Erstes wieder geschlossen werden.
 * - Alle anderen Zeichen (z. B. Buchstaben oder Zahlen) ignorieren wir einfach.
 * - Am Ende muss der Stack komplett leer sein, sonst wurde mindestens eine
 *   Klammer nicht wieder geschlossen.
 */
public class Aufgabe51_KlammerCheck {

    /**
     * Prüft, ob alle Klammern (), [] und {} im übergebenen Text korrekt
     * geöffnet und wieder geschlossen wurden.
     */
    public static boolean istGueltig(String text) {
        if (text == null) {
            return false;
        }

        // ArrayDeque ist in Java die moderne Alternative zur alten Stack-Klasse
        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < text.length(); i++) {
            char zeichen = text.charAt(i);

            if (istOeffnendeKlammer(zeichen)) {
                // Öffnende Klammer merken -> oben auf den Stack legen
                stack.push(zeichen);
            } else if (istSchliessendeKlammer(zeichen)) {
                // Wenn der Stack leer ist, gibt es keine passende öffnende Klammer
                if (stack.isEmpty()) {
                    return false;
                }

                // Oberste öffnende Klammer vom Stack nehmen und vergleichen
                char obersteKlammer = stack.pop();
                if (!passtZusammen(obersteKlammer, zeichen)) {
                    return false;
                }
            }
            // Andere Zeichen (z. B. 'x', 'a', 'b') interessieren uns nicht
        }

        // Nur wenn keine offenen Klammern mehr übrig sind, ist der String gültig
        return stack.isEmpty();
    }

    private static boolean istOeffnendeKlammer(char c) {
        return c == '(' || c == '[' || c == '{';
    }

    private static boolean istSchliessendeKlammer(char c) {
        return c == ')' || c == ']' || c == '}';
    }

    private static boolean passtZusammen(char offen, char zu) {
        return (offen == '(' && zu == ')')
            || (offen == '[' && zu == ']')
            || (offen == '{' && zu == '}');
    }

    /**
     * Führt die Beispiele vom Übungsblatt und ein paar Sonderfälle als Test aus.
     */
    private static void testeBeispiele() {
        String[] testStrings = {
            "{x[(a)b]}",   // gültig (Beispiel vom Blatt)
            "{a(b)x[d]",   // ungültig (Beispiel vom Blatt: '{' bleibt offen)
            "",            // gültig (keine offenen Klammern)
            "hallo welt",  // gültig (gar keine Klammern)
            ")(",          // ungültig (schließende Klammer zuerst)
            "{[}]",        // ungültig (falsche Reihenfolge beim Schließen)
            "((()))",      // gültig (mehrfach verschachtelt)
            "([{}])"       // gültig
        };

        System.out.println("=== Automatische Tests ===");
        for (String s : testStrings) {
            boolean ergebnis = istGueltig(s);
            System.out.printf("%-15s -> %s%n", "\"" + s + "\"", ergebnis ? "GÜLTIG" : "UNGÜLTIG");
        }
    }

    public static void main(String[] args) {
        testeBeispiele();

        System.out.println("\n=== Eigene Eingabe testen ===");
        System.out.print("Bitte einen String eingeben: ");

        try (Scanner scanner = new Scanner(System.in)) {
            if (scanner.hasNextLine()) {
                String eingabe = scanner.nextLine();
                boolean gueltig = istGueltig(eingabe);
                System.out.println("Ergebnis: " + (gueltig ? "GÜLTIG" : "UNGÜLTIG"));
            }
        }
    }
}
