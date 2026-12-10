package Woche6;

/**
 * Aufgabe 6.5: Geschlossenes Hashing (Offene Adressierung) mit
 * linearem und quadratischem Sondieren.
 *
 * Hashfunktion: f(x) = (x / 100) mod 10 (Tabellengröße N = 10).
 */
public class Aufgabe65_GeschlossenesHashing {

    private static final int N = 10;

    /**
     * Berechnet den Startindex: floor(x / 100) mod 10.
     */
    public static int hash(int x) {
        return (x / 100) % N;
    }

    /**
     * Fügt alle Schlüssel mit linearem Sondieren ein: h_i(x) = (h(x) + i) mod N.
     */
    public static void testeLinearesSondieren(int[] schluessel) {
        System.out.println("=== Lineares Sondieren: h_i(x) = (h(x) + i) mod 10 ===");
        Integer[] tabelle = new Integer[N];

        for (int x : schluessel) {
            int start = hash(x);
            boolean eingefuegt = false;

            for (int i = 0; i < N; i++) {
                int index = (start + i) % N;
                if (tabelle[index] == null) {
                    tabelle[index] = x;
                    System.out.printf("Schlüssel %-4d (h=%d) -> Index %d (nach %d Sondierungsschritt(en))%n",
                            x, start, index, i);
                    eingefuegt = true;
                    break;
                }
            }

            if (!eingefuegt) {
                System.out.println("Schlüssel " + x + " konnte nicht eingefügt werden (Tabelle voll).");
            }
        }

        ausgeben(tabelle);
    }

    /**
     * Fügt alle Schlüssel mit quadratischem Sondieren ein: h_i(x) = (h(x) + i^2) mod N.
     *
     * Hinweis zu Primzahlen:
     * Zwei Schritte a und b kollidieren, wenn (b - a)(b + a) durch N teilbar ist.
     * - Ist N = p eine Primzahl, lässt sie sich nicht in zwei kleinere Faktoren zerlegen:
     *   Die ersten (p + 1) / 2 Schritte treffen garantiert verschiedene Plätze -> bei
     *   Füllgrad <= 50 % wird sicher ein freier Platz gefunden.
     * - Ist N keine Primzahl, kann N sich auf (b - a) und (b + a) aufteilen, sodass früh
     *   Wiederholungen entstehen (hier mit N = 10 und 80 % Füllgrad bleibt 1920 stecken).
     * - Für 100 % Abdeckung bräuchte man abwechselnd +/- i^2 und eine Primzahl p = 4k + 3.
     */
    public static void testeQuadratischesSondieren(int[] schluessel) {
        System.out.println("\n=== Quadratisches Sondieren: h_i(x) = (h(x) + i^2) mod 10 ===");
        Integer[] tabelle = new Integer[N]; // Integer damit wir nach null checken können

        for (int x : schluessel) {
            int start = hash(x);
            boolean eingefuegt = false;

            // Nach spätestens N Schritten wiederholen sich die Reste (i^2 mod N)
            for (int i = 0; i < N; i++) {
                int index = (start + i * i) % N;
                if (tabelle[index] == null) {
                    tabelle[index] = x;
                    System.out.printf("Schlüssel %-4d (h=%d) -> Index %d (nach %d Sondierungsschritt(en))%n",
                            x, start, index, i);
                    eingefuegt = true;
                    break;
                }
            }

            if (!eingefuegt) {
                System.out.printf("FEHLER: Schlüssel %d (h=%d) konnte NICHT eingefügt werden!%n", x, start);
                System.out.println("Grund: (9 + i^2) mod 10 besucht nur {9, 0, 3, 8, 5, 4} -> Endloszyklus, obwohl Plätze frei sind!");
            }
        }

        ausgeben(tabelle);
    }

    private static void ausgeben(Integer[] tabelle) {
        System.out.println("\nErgebnis-Tabelle:");
        for (int i = 0; i < N; i++) {
            System.out.printf("Index %d: %s%n", i, tabelle[i] == null ? "(leer)" : tabelle[i]);
        }
    }

    public static void main(String[] args) {
        int[] schluessel = {1001, 1542, 429, 1320, 17, 900, 417, 2302, 1920};

        testeLinearesSondieren(schluessel);
        testeQuadratischesSondieren(schluessel);
    }
}
