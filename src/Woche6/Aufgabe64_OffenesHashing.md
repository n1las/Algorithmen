# Aufgabe 6.4: Offenes Hashing

## Aufgabenstellung
Gegeben ist die Hashfunktion für Strings:
$$f(s) = (\text{AnzahlVokale}(s) + \text{AnzahlZeichen}(s)) \bmod 8$$

Beispiel: $f(\text{Martha}) = (2 + 6) \bmod 8 = 8 \bmod 8 = 0$.

Die Elemente sollen in gegebener Reihenfolge mittels **offenem Hashing** (Verkettung / *Separate Chaining*) in eine Hashtabelle der Größe $8$ eingefügt werden:
`Patrizia, Sebastian, Maike, Lukas, Nele, Sarah, Matthias, Manuel`

---

## 1. Berechnung der Hashwerte

| Nr. | Element $s$ | Vokale (`a, e, i, o, u`) | Anzahl Vokale | Anzahl Zeichen | Rechnung | Hashwert $f(s)$ |
| :-: | :--- | :--- | :-: | :-: | :--- | :-: |
| 1 | `Patrizia` | a, i, i, a | 4 | 8 | $(4 + 8) \bmod 8 = 12 \bmod 8$ | **4** |
| 2 | `Sebastian` | e, a, i, a | 4 | 9 | $(4 + 9) \bmod 8 = 13 \bmod 8$ | **5** |
| 3 | `Maike` | a, i, e | 3 | 5 | $(3 + 5) \bmod 8 = 8 \bmod 8$ | **0** |
| 4 | `Lukas` | u, a | 2 | 5 | $(2 + 5) \bmod 8 = 7 \bmod 8$ | **7** |
| 5 | `Nele` | e, e | 2 | 4 | $(2 + 4) \bmod 8 = 6 \bmod 8$ | **6** |
| 6 | `Sarah` | a, a | 2 | 5 | $(2 + 5) \bmod 8 = 7 \bmod 8$ | **7** |
| 7 | `Matthias` | a, i, a | 3 | 8 | $(3 + 8) \bmod 8 = 11 \bmod 8$ | **3** |
| 8 | `Manuel` | a, u, e | 3 | 6 | $(3 + 6) \bmod 8 = 9 \bmod 8$ | **1** |

---

## 2. Hashtabelle nach dem Einfügen (Offenes Hashing)

Beim **offenen Hashing** speichert jeder Tabelleneintrag eine verkettete Liste (Bucket). Bei einer Kollision (hier bei Index `7`: zuerst `Lukas`, dann `Sarah`) wird das neue Element einfach in die Liste an diesem Index eingefügt.

| Index | Inhalt (verkettete Liste) |
| :-: | :--- |
| **0** | `Maike` |
| **1** | `Manuel` |
| **2** | *(leer)* |
| **3** | `Matthias` |
| **4** | `Patrizia` |
| **5** | `Sebastian` |
| **6** | `Nele` |
| **7** | `Lukas` $\rightarrow$ `Sarah` |
