package Woche6;

import java.util.NoSuchElementException;

/**
 * Einfache Array-basierte Warteschlange (Queue) als Ringpuffer (FIFO: First-In, First-Out).
 *
 * Funktionsweise:
 * - head zeigt auf das vorderste Element (das als Nächstes entnommen wird).
 * - tail zeigt auf die nächste freie Position am Ende.
 * - Modulo-Rechnung (% daten.length) sorgt dafür, dass die Indizes am Ende des Arrays
 *   wieder vorne bei 0 weitermachen ("Ringpuffer").
 * - Falls das Array voll ist, wird es automatisch verdoppelt.
 */
public class QueueArray<T> {

    private static final int STANDARD_KAPAZITAET = 16;

    private Object[] daten;
    private int head;
    private int tail;
    private int anzahl;

    public QueueArray() {
        this(STANDARD_KAPAZITAET);
    }

    public QueueArray(int kapazitaet) {
        if (kapazitaet <= 0) {
            throw new IllegalArgumentException("Kapazität muss größer als 0 sein.");
        }
        this.daten = new Object[kapazitaet]; // object damit man beliebigen Datentyp speichern kann
        this.head = 0;
        this.tail = 0;
        this.anzahl = 0;
    }

    /**
     * Fügt ein Element hinten an die Warteschlange an.
     */
    public void enqueue(T element) {
        if (anzahl == daten.length) {
            vergroessere();
        }
        daten[tail] = element;
        tail = (tail + 1) % daten.length;
        anzahl++;
    }

    /**
     * Entfernt das vorderste Element aus der Warteschlange und gibt es zurück.
     */
    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Die Warteschlange ist leer.");
        }
        T element = (T) daten[head];
        daten[head] = null; // Speicher freigeben
        head = (head + 1) % daten.length;
        anzahl--;
        return element;
    }

    /**
     * Gibt das vorderste Element zurück, ohne es zu entfernen.
     */
    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Die Warteschlange ist leer.");
        }
        return (T) daten[head];
    }

    public boolean isEmpty() {
        return anzahl == 0;
    }

    public int size() {
        return anzahl;
    }

    /**
     * Verdoppelt die Kapazität des Arrays und kopiert die Elemente in richtiger Reihenfolge.
     */
    private void vergroessere() {
        Object[] neuesArray = new Object[daten.length * 2];
        for (int i = 0; i < anzahl; i++) {
            neuesArray[i] = daten[(head + i) % daten.length];
        }
        daten = neuesArray;
        head = 0;
        tail = anzahl;
    }
}
