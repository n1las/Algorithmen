# Aufgabe 5.2: Vorbereitung auf den Sparse-Vektor

> **Hinweis vom Blatt:** Diese Aufgabe ist eine reine Vorbereitung auf die Programmieraufgabe Nr. 1 (keine Abgabepflicht, aber wichtig zum Verstehen vor der Übungsstunde).

---

## 1. Was ist ein Sparse-Vektor?

Ein **Sparse-Vektor** (deutsch: *dünnbesetzter Vektor*) ist ein mathematischer Vektor mit sehr vielen Einträgen, bei dem **fast alle Werte `0` sind** und nur wenige Positionen einen Wert $\neq 0$ besitzen.

**Beispiel:**
Ein Vektor der Länge $1.000.000$, der nur an drei Stellen Werte hat:
- Index `4` $\rightarrow$ `3.5`
- Index `1200` $\rightarrow$ `-2.0`
- Index `999999` $\rightarrow$ `7.0`
- Alle anderen $999.997$ Einträge sind `0.0`.

---

## 2. Warum kein normales Array (`double[]`)?

1. **Speicherverschwendung:** Ein `double[1_000_000]` belegt ca. 8 MB Speicher, obwohl fast nur Nullen drinstehen.
2. **Unnötige Rechenzeit:** Wenn man zwei solcher Vektoren addiert oder das Skalarprodukt berechnet, rechnet eine normale Schleife fast nur `0 + 0` oder `0 * 0` (Laufzeit $\mathcal{O}(n)$ statt $\mathcal{O}(k)$, wobei $k$ nur die Anzahl der Nicht-Null-Werte ist).

---

## 3. Wie implementiert man einen Sparse-Vektor?

### Idee: Nur Werte $\neq 0$ speichern!
Statt jedes Element zu speichern, merkt man sich nur Paare aus **(Index, Wert)** für Einträge ungleich `0`.

In *Algorithmen und Datenstrukturen* wird dafür meistens eine **sortierte, einfach verkettete Liste** benutzt:
- Jeder Knoten (`Node`) enthält:
  - `int index` (Position im Vektor)
  - `double wert` (Wert $\neq 0$)
  - `Node next` (Zeiger auf das nächste Element mit größerem Index)
- Die Liste bleibt immer **aufsteigend nach `index` sortiert**.
- Wird ein Wert auf `0` gesetzt, wird der entsprechende Knoten aus der Liste **gelöscht** (damit keine Nullen gespeichert werden).
- Wird ein Index abgefragt (`get(index)`), der nicht in der Liste steht, gibt man einfach `0.0` zurück.

*(Alternativen in der Praxis wären `HashMap<Integer, Double>` oder `TreeMap<Integer, Double>`, aber in AuD übt man damit meist verkettete Listen.)*

---

## 4. Typische Operationen (und wie sie funktionieren)

| Methode | Was passiert? |
| :--- | :--- |
| `get(index)` | Liste durchlaufen, bis `node.index == index` (Wert zurückgeben) oder `node.index > index` (dann `0.0`). |
| `set(index, wert)` | Passende Stelle suchen. Wenn `wert == 0`: Knoten ggf. entfernen. Sonst: vorhandenen Knoten aktualisieren oder neuen Knoten sortiert einfügen. |
| `addiere(anderer)` | Beide sortierten Listen gleichzeitig mit zwei Zeigern (`p1`, `p2`) durchlaufen – ähnlich wie beim Merge-Schritt in MergeSort! |
| `skalarprodukt(anderer)` | Ebenfalls mit zwei Zeigern durchlaufen: Nur wenn `p1.index == p2.index`, wird `p1.wert * p2.wert` aufsummiert (denn `0 * x = 0`). |

Ein kleines, lauffähiges Beispiel dazu liegt in [SparseVektorBeispiel.java](SparseVektorBeispiel.java).

---

## 5. Gute Fragen für die Übungsstunde

1. **Welche Datenstruktur** sollen wir in Programmieraufgabe 1 verwenden (eigene verkettete Liste oder z. B. `ArrayList` / `TreeMap`)?
2. **Welche Dimension** hat der Vektor – gibt es eine feste Länge `n` im Konstruktor (mit `IndexOutOfBoundsException` bei ungültigem Index), oder ist die Länge dynamisch?
3. **Gleitkomma-Ungenauigkeit (`double`):** Reicht bei `wert == 0.0` der exakte Vergleich oder sollen wir mit einer kleinen Toleranz (z. B. `Math.abs(wert) < 1e-9`) prüfen?
4. **Welche Methoden** müssen exakt implementiert werden (z. B. `add`, `dot`, `norm`, `equals`, `toString`) und welche Methodensignaturen sind vorgegeben?
