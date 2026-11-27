package Woche5;

/**
 * Aufgabe 5.2 (Anschauungsbeispiel): Einfacher Sparse-Vektor mit einfach verketteter Liste.
 *
 * Grundidee:
 * Es werden nur Einträge gespeichert, deren Wert != 0.0 ist.
 * Die Knoten sind aufsteigend nach ihrem Index sortiert.
 */
public class SparseVektorBeispiel {

    // Ein Knoten speichert ein (Index, Wert)-Paar und zeigt auf den nächsten Knoten
    private static class Node {
        int index;
        double wert;
        Node next;

        Node(int index, double wert, Node next) {
            this.index = index;
            this.wert = wert;
            this.next = next;
        }
    }

    private final int laenge;
    private Node head; // Anfang der sortierten verketteten Liste

    public SparseVektorBeispiel(int laenge) {
        if (laenge < 0) {
            throw new IllegalArgumentException("Länge darf nicht negativ sein.");
        }
        this.laenge = laenge;
        this.head = null;
    }

    private void pruefeIndex(int index) {
        if (index < 0 || index >= laenge) {
            throw new IndexOutOfBoundsException("Index " + index + " liegt außerhalb [0, " + (laenge - 1) + "]");
        }
    }

    /**
     * Gibt den Wert an der Stelle index zurück (0.0, falls kein Knoten existiert).
     */
    public double get(int index) {
        pruefeIndex(index);

        Node current = head;
        while (current != null && current.index <= index) {
            if (current.index == index) {
                return current.wert;
            }
            current = current.next;
        }
        return 0.0;
    }

    /**
     * Setzt den Wert an der Stelle index.
     * Ist wert == 0.0, wird ein eventuell vorhandener Knoten entfernt.
     */
    public void set(int index, double wert) {
        pruefeIndex(index);

        Node prev = null;
        Node current = head;

        // Passende Stelle in der nach Index sortierten Liste suchen
        while (current != null && current.index < index) {
            prev = current;
            current = current.next;
        }

        // Fall 1: Index existiert bereits in der Liste
        if (current != null && current.index == index) {
            if (wert == 0.0) {
                // Knoten löschen, da Nullen nicht gespeichert werden
                if (prev == null) {
                    head = current.next;
                } else {
                    prev.next = current.next;
                }
            } else {
                current.wert = wert;
            }
            return;
        }

        // Fall 2: Index existiert noch nicht -> nur einfügen, wenn wert != 0.0
        if (wert != 0.0) {
            Node neuerKnoten = new Node(index, wert, current);
            if (prev == null) {
                head = neuerKnoten;
            } else {
                prev.next = neuerKnoten;
            }
        }
    }

    /**
     * Addiert zwei gleich lange Sparse-Vektoren in O(k1 + k2) Zeit
     * (wie beim Merge-Schritt aus MergeSort mit zwei Zeigern).
     */
    public SparseVektorBeispiel addiere(SparseVektorBeispiel anderer) {
        if (this.laenge != anderer.laenge) {
            throw new IllegalArgumentException("Vektoren müssen die gleiche Länge haben!");
        }

        SparseVektorBeispiel ergebnis = new SparseVektorBeispiel(this.laenge);
        Node p1 = this.head;
        Node p2 = anderer.head;

        // Hilfszeiger auf das Ende der Ergebnisliste für schnelles Anhängen in O(1)
        Node tail = null;

        while (p1 != null || p2 != null) {
            int neuerIndex;
            double neuerWert;

            if (p2 == null || (p1 != null && p1.index < p2.index)) {
                neuerIndex = p1.index;
                neuerWert = p1.wert;
                p1 = p1.next;
            } else if (p1 == null || p2.index < p1.index) {
                neuerIndex = p2.index;
                neuerWert = p2.wert;
                p2 = p2.next;
            } else {
                // Beide Vektoren haben an derselben Stelle einen Eintrag
                neuerIndex = p1.index;
                neuerWert = p1.wert + p2.wert;
                p1 = p1.next;
                p2 = p2.next;
            }

            if (neuerWert != 0.0) {
                Node neuerKnoten = new Node(neuerIndex, neuerWert, null);
                if (ergebnis.head == null) {
                    ergebnis.head = neuerKnoten;
                } else {
                    tail.next = neuerKnoten;
                }
                tail = neuerKnoten;
            }
        }

        return ergebnis;
    }

    /**
     * Berechnet das Skalarprodukt (Dot Product) zweier gleich langer Sparse-Vektoren.
     * Da x * 0 = 0 gilt, zählen nur Indizes, die in BEIDEN Listen vorkommen.
     */
    public double skalarprodukt(SparseVektorBeispiel anderer) {
        if (this.laenge != anderer.laenge) {
            throw new IllegalArgumentException("Vektoren müssen die gleiche Länge haben!");
        }

        double summe = 0.0;
        Node p1 = this.head;
        Node p2 = anderer.head;

        while (p1 != null && p2 != null) {
            if (p1.index < p2.index) {
                p1 = p1.next;
            } else if (p2.index < p1.index) {
                p2 = p2.next;
            } else {
                summe += p1.wert * p2.wert;
                p1 = p1.next;
                p2 = p2.next;
            }
        }

        return summe;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node current = head;
        while (current != null) {
            sb.append(current.index).append(":").append(current.wert);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        sb.append("] (Länge ").append(laenge).append(")");
        return sb.toString();
    }

    public static void main(String[] args) {
        SparseVektorBeispiel v1 = new SparseVektorBeispiel(1_000_000);
        v1.set(4, 3.5);
        v1.set(1200, -2.0);
        v1.set(999_999, 7.0);

        SparseVektorBeispiel v2 = new SparseVektorBeispiel(1_000_000);
        v2.set(4, 2.0);
        v2.set(1200, 2.0); // Hebt -2.0 in der Summe auf -> wird nicht gespeichert!
        v2.set(500_000, 5.0);

        System.out.println("v1 = " + v1);
        System.out.println("v2 = " + v2);
        System.out.println("v1 + v2 = " + v1.addiere(v2));
        System.out.println("v1 * v2 (Skalarprodukt) = " + v1.skalarprodukt(v2));
        System.out.println("v1.get(10) = " + v1.get(10));
        System.out.println("v1.get(4)  = " + v1.get(4));
    }
}
