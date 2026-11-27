package Woche2;

import Woche1.RandomArray;
import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class SortBenchmark {

    public static void main(String[] args) {
        InsertionSort sorter = new InsertionSort();

        // 1. Insertion Sort: Best-Case, Worst-Case und Average-Case
        int[] groessen = {10, 100, 1000, 5000, 10000};
        long[] zeitenBest = new long[groessen.length];
        long[] zeitenWorst = new long[groessen.length];
        long[] zeitenAvg = new long[groessen.length];

        for (int i = 0; i < groessen.length; i++) {
            int n = groessen[i];
            int[] bestCase = erstelleBestCase(n);
            int[] worstCase = erstelleWorstCase(n);
            int[] avgCase = RandomArray.erstelleZufaelligesArray(n);

            long startBest = System.nanoTime();
            sorter.insertionSort(bestCase);
            zeitenBest[i] = System.nanoTime() - startBest;

            long startWorst = System.nanoTime();
            sorter.insertionSort(worstCase);
            zeitenWorst[i] = System.nanoTime() - startWorst;

            long startAvg = System.nanoTime();
            sorter.insertionSort(avgCase);
            zeitenAvg[i] = System.nanoTime() - startAvg;
        }

        // 2. Aufgabe 2.4: Benchmark bis 5000 in 10er-Schritten
        int anzahlSchritte = 5000 / 10;
        int[] nWerte = new int[anzahlSchritte];
        long[] zeitenInsertion = new long[anzahlSchritte];
        long[] zeitenSelection = new long[anzahlSchritte];
        long[] zeitenBubble = new long[anzahlSchritte];

        int index = 0;
        for (int n = 10; n <= 5000; n += 10) {
            int[] arrInsertion = RandomArray.erstelleZufaelligesArray(n);
            int[] arrSelection = RandomArray.erstelleZufaelligesArray(n);
            int[] arrBubble = RandomArray.erstelleZufaelligesArray(n);

            long startIns = System.nanoTime();
            sorter.insertionSort(arrInsertion);
            zeitenInsertion[index] = System.nanoTime() - startIns;

            long startSel = System.nanoTime();
            selectionSort(arrSelection);
            zeitenSelection[index] = System.nanoTime() - startSel;

            long startBub = System.nanoTime();
            bubbleSort(arrBubble);
            zeitenBubble[index] = System.nanoTime() - startBub;

            nWerte[index] = n;
            index++;
        }

        // Graphen in einem Fenster anzeigen
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Sortieralgorithmen Benchmark");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1000, 650);
            frame.setLocationRelativeTo(null);

            JTabbedPane tabs = new JTabbedPane();

            // Tab 1: Aufgabe 2.4 (Insertion vs. Selection vs. Bubble Sort)
            tabs.addTab("Aufgabe 2.4: Vergleich (10 bis 5000)", new GraphPanel(
                    "Laufzeitvergleich: Insertion Sort, Selection Sort & Bubble Sort",
                    nWerte,
                    new long[][]{zeitenInsertion, zeitenSelection, zeitenBubble},
                    new String[]{"Insertion Sort", "Selection Sort", "Bubble Sort"},
                    new Color[]{new Color(46, 139, 87), new Color(30, 144, 255), new Color(220, 20, 60)}
            ));

            // Tab 2: Insertion Sort (Best-, Worst- und Average-Case)
            tabs.addTab("Insertion Sort: Best / Worst / Average", new GraphPanel(
                    "Insertion Sort: Best-Case, Worst-Case & Average-Case",
                    groessen,
                    new long[][]{zeitenBest, zeitenAvg, zeitenWorst},
                    new String[]{"Best-Case", "Average-Case", "Worst-Case"},
                    new Color[]{new Color(46, 139, 87), new Color(255, 140, 0), new Color(220, 20, 60)}
            ));

            frame.add(tabs);
            frame.setVisible(true);
        });
    }

    // Best-Case: Array ist schon sortiert
    public static int[] erstelleBestCase(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = i;
        }
        return arr;
    }

    // Worst-Case: Array ist rückwärts sortiert
    public static int[] erstelleWorstCase(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = n - i;
        }
        return arr;
    }

    // Average-Case: Zufälliges Array mit zufälliger Länge
    public static int[] erstelleAverageCase() {
        Random rand = new Random();
        int laenge = rand.nextInt(5000) + 1;
        return RandomArray.erstelleZufaelligesArray(laenge);
    }

    public static void selectionSort(int[] arr) {
        int temp;
        for (int i = 0; i < arr.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[min] > arr[j]) {
                    min = j;
                }
            }
            temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
    }

    public static void bubbleSort(int[] arr) {
        int temp;
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Panel zum Zeichnen des Laufzeit-Graphen
    static class GraphPanel extends JPanel {
        private final String titel;
        private final int[] xWerte;
        private final long[][] yWerteReihen;
        private final String[] namen;
        private final Color[] farben;

        public GraphPanel(String titel, int[] xWerte, long[][] yWerteReihen, String[] namen, Color[] farben) {
            this.titel = titel;
            this.xWerte = xWerte;
            this.yWerteReihen = yWerteReihen;
            this.namen = namen;
            this.farben = farben;
            setBackground(Color.WHITE);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int breite = getWidth();
            int hoehe = getHeight();
            int randLinks = 90;
            int randRechts = 40;
            int randOben = 60;
            int randUnten = 60;

            int plotBreite = breite - randLinks - randRechts;
            int plotHoehe = hoehe - randOben - randUnten;

            // Maximalwerte für die Skalierung bestimmen
            int maxX = xWerte[xWerte.length - 1];
            long maxY = 1;
            for (long[] reihe : yWerteReihen) {
                for (long wert : reihe) {
                    if (wert > maxY) {
                        maxY = wert;
                    }
                }
            }

            // Titel zeichnen
            g2.setColor(Color.BLACK);
            g2.setFont(new Font("SansSerif", Font.BOLD, 16));
            FontMetrics fmTitel = g2.getFontMetrics();
            g2.drawString(titel, (breite - fmTitel.stringWidth(titel)) / 2, 30);

            // Gitterlinien und Achsenbeschriftung (Y-Achse in ms)
            g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
            int ySchritte = 5;
            for (int i = 0; i <= ySchritte; i++) {
                int y = randOben + plotHoehe - (i * plotHoehe / ySchritte);
                g2.setColor(new Color(230, 230, 230));
                g2.drawLine(randLinks, y, randLinks + plotBreite, y);

                g2.setColor(Color.DARK_GRAY);
                double zeitMs = (maxY * (double) i / ySchritte) / 1_000_000.0;
                String label = String.format("%.2f ms", zeitMs);
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(label, randLinks - fm.stringWidth(label) - 10, y + 5);
            }

            // Gitterlinien und Achsenbeschriftung (X-Achse: Array-Größe n)
            int xSchritte = 5;
            for (int i = 0; i <= xSchritte; i++) {
                int x = randLinks + (i * plotBreite / xSchritte);
                g2.setColor(new Color(230, 230, 230));
                g2.drawLine(x, randOben, x, randOben + plotHoehe);

                g2.setColor(Color.DARK_GRAY);
                int nWert = maxX * i / xSchritte;
                String label = String.valueOf(nWert);
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(label, x - fm.stringWidth(label) / 2, randOben + plotHoehe + 20);
            }

            // Achsen zeichnen
            g2.setColor(Color.BLACK);
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawLine(randLinks, randOben, randLinks, randOben + plotHoehe);
            g2.drawLine(randLinks, randOben + plotHoehe, randLinks + plotBreite, randOben + plotHoehe);

            // Achsentitel
            g2.setFont(new Font("SansSerif", Font.BOLD, 12));
            g2.drawString("Array-Größe (n)", randLinks + plotBreite / 2 - 45, hoehe - 15);
            g2.drawString("Zeit (ms)", 15, randOben - 15);

            // Datenreihen als Linien zeichnen
            g2.setStroke(new BasicStroke(2.0f));
            for (int r = 0; r < yWerteReihen.length; r++) {
                g2.setColor(farben[r]);
                long[] reihe = yWerteReihen[r];

                for (int i = 0; i < xWerte.length - 1; i++) {
                    int x1 = randLinks + (int) ((double) xWerte[i] / maxX * plotBreite);
                    int y1 = randOben + plotHoehe - (int) ((double) reihe[i] / maxY * plotHoehe);
                    int x2 = randLinks + (int) ((double) xWerte[i + 1] / maxX * plotBreite);
                    int y2 = randOben + plotHoehe - (int) ((double) reihe[i + 1] / maxY * plotHoehe);

                    g2.drawLine(x1, y1, x2, y2);
                    if (xWerte.length <= 10) {
                        g2.fillOval(x1 - 4, y1 - 4, 8, 8);
                        if (i == xWerte.length - 2) {
                            g2.fillOval(x2 - 4, y2 - 4, 8, 8);
                        }
                    }
                }
            }

            // Legende oben links im Diagramm
            int legendeX = randLinks + 20;
            int legendeY = randOben + 20;
            g2.setColor(new Color(255, 255, 255, 220));
            g2.fillRect(legendeX - 10, legendeY - 15, 160, yWerteReihen.length * 25 + 10);
            g2.setColor(Color.LIGHT_GRAY);
            g2.setStroke(new BasicStroke(1.0f));
            g2.drawRect(legendeX - 10, legendeY - 15, 160, yWerteReihen.length * 25 + 10);

            g2.setFont(new Font("SansSerif", Font.BOLD, 12));
            for (int r = 0; r < namen.length; r++) {
                int yPos = legendeY + r * 25;
                g2.setColor(farben[r]);
                g2.setStroke(new BasicStroke(3.0f));
                g2.drawLine(legendeX, yPos, legendeX + 25, yPos);
                g2.setColor(Color.BLACK);
                g2.drawString(namen[r], legendeX + 35, yPos + 4);
            }
        }
    }
}
