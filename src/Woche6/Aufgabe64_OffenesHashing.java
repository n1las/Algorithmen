package Woche6;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * Aufgabe 6.4: Offenes Hashing (Separate Chaining) für Strings.
 *
 * Idee:
 * - Die Hashtabelle hat 8 Plätze (Buckets).
 * - Jeder Eintrag (Bucket) ist eine Liste, damit bei einer Kollision
 *   mehrere Elemente am selben Index gespeichert werden können.
 * - Hashfunktion: f(s) = (AnzahlVokale(s) + AnzahlZeichen(s)) mod 8
 */
public class Aufgabe64_OffenesHashing {

    private static final int GROESSE = 8;
    private final List<List<String>> tabelle;

    public Aufgabe64_OffenesHashing() {
        tabelle = new ArrayList<>(GROESSE);
        for (int i = 0; i < GROESSE; i++) {
            tabelle.add(new LinkedList<>());
        }
    }

    /**
     * Zählt alle Vokale (a, e, i, o, u) unabhängig von Groß-/Kleinschreibung.
     */
    public static int anzahlVokale(String s) {
        int anzahl = 0;
        String klein = s.toLowerCase();
        for (int i = 0; i < klein.length(); i++) {
            char c = klein.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                anzahl++;
            }
        }
        return anzahl;
    }

    /**
     * Berechnet f(s) = (AnzahlVokale(s) + AnzahlZeichen(s)) mod 8.
     */
    public static int hash(String s) {
        int vokale = anzahlVokale(s);
        int zeichen = s.length();
        return (vokale + zeichen) % GROESSE;
    }

    /**
     * Fügt ein Element am berechneten Index in die passende Liste ein.
     */
    public void einfuegen(String element) {
        int index = hash(element);
        List<String> bucket = tabelle.get(index);
        boolean kollision = !bucket.isEmpty();
        bucket.add(element);

        System.out.printf("%-10s -> Vokale: %d, Zeichen: %d, Hash: %d%s%n",
                element, anzahlVokale(element), element.length(), index,
                kollision ? " (Kollision -> an Liste angehängt)" : "");
    }

    /**
     * Gibt die komplette Hashtabelle übersichtlich aus.
     */
    public void ausgeben() {
        System.out.println("\n=== Hashtabelle (Offenes Hashing) ===");
        for (int i = 0; i < GROESSE; i++) {
            List<String> bucket = tabelle.get(i);
            System.out.printf("Index %d: %s%n", i,
                    bucket.isEmpty() ? "(leer)" : String.join(" -> ", bucket));
        }
    }

    public static void main(String[] args) {
        // Test mit dem Beispiel vom Übungsblatt
        System.out.println("Beispiel Martha: f(Martha) = " + hash("Martha") + " (erwartet: 0)\n");

        String[] namen = {
            "Patrizia", "Sebastian", "Maike", "Lukas",
            "Nele", "Sarah", "Matthias", "Manuel"
        };

        Aufgabe64_OffenesHashing hashTabelle = new Aufgabe64_OffenesHashing();
        for (String name : namen) {
            hashTabelle.einfuegen(name);
        }

        hashTabelle.ausgeben();
    }
}
