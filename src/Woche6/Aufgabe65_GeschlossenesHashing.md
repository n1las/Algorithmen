# Aufgabe 6.5: Geschlossenes Hashing

## Aufgabenstellung
Gegebene Schlüssel in Einfügereihenfolge:
`1001, 1542, 429, 1320, 17, 900, 417, 2302, 1920`

Hashfunktion:
$$f(x) = \lfloor x / 100 \rfloor \bmod 10 \quad (\text{Tabellengröße } N = 10)$$

Die Schlüssel sollen per **geschlossenem Hashing** (offene Adressierung) einmal mit **linearem Sondieren** und einmal mit **quadratischem Sondieren** eingefügt werden.

---

## 1. Initiale Hashwerte $h(x) = f(x)$

| Nr. | Schlüssel $x$ | $\lfloor x / 100 \rfloor$ | $h(x) = \lfloor x / 100 \rfloor \bmod 10$ |
| :-: | :-: | :-: | :-: |
| 1 | `1001` | 10 | **0** |
| 2 | `1542` | 15 | **5** |
| 3 | `429` | 4 | **4** |
| 4 | `1320` | 13 | **3** |
| 5 | `17` | 0 | **0** |
| 6 | `900` | 9 | **9** |
| 7 | `417` | 4 | **4** |
| 8 | `2302` | 23 | **3** |
| 9 | `1920` | 19 | **9** |

---

## 2. Lineares Sondieren

Sondierungsfolge: $h_i(x) = (h(x) + i) \bmod 10$ für $i = 0, 1, 2, \dots$

### Schritt-für-Schritt-Einfügen
1. `1001`: $h_0 = 0$ (frei) $\rightarrow$ Index **0**
2. `1542`: $h_0 = 5$ (frei) $\rightarrow$ Index **5**
3. `429`: $h_0 = 4$ (frei) $\rightarrow$ Index **4**
4. `1320`: $h_0 = 3$ (frei) $\rightarrow$ Index **3**
5. `17`: $h_0 = 0$ (belegt), $h_1 = 1$ (frei) $\rightarrow$ Index **1**
6. `900`: $h_0 = 9$ (frei) $\rightarrow$ Index **9**
7. `417`: $h_0 = 4$ (belegt), $h_1 = 5$ (belegt), $h_2 = 6$ (frei) $\rightarrow$ Index **6**
8. `2302`: $h_0 = 3$ (belegt), $h_1 = 4$ (belegt), $h_2 = 5$ (belegt), $h_3 = 6$ (belegt), $h_4 = 7$ (frei) $\rightarrow$ Index **7**
9. `1920`: $h_0 = 9$ (belegt), $h_1 = 0$ (belegt), $h_2 = 1$ (belegt), $h_3 = 2$ (frei) $\rightarrow$ Index **2**

### Ergebnis (Lineares Sondieren)

| Index | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 |
| :--- | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: |
| **Wert** | `1001` | `17` | `1920` | `1320` | `429` | `1542` | `417` | `2302` | *(leer)* | `900` |

Alle 9 Schlüssel konnten erfolgreich eingefügt werden. Man erkennt allerdings bereits **primäre Häufung (Primary Clustering)**: große zusammenhängende Blöcke belegter Felder (`9–7`), wodurch später lange Sondierungswege entstehen.

---

## 3. Quadratisches Sondieren

Sondierungsfolge: $h_i(x) = (h(x) + i^2) \bmod 10$ für $i = 0, 1, 2, \dots$

### Schritt-für-Schritt-Einfügen
1. `1001`: $h_0 = 0$ (frei) $\rightarrow$ Index **0**
2. `1542`: $h_0 = 5$ (frei) $\rightarrow$ Index **5**
3. `429`: $h_0 = 4$ (frei) $\rightarrow$ Index **4**
4. `1320`: $h_0 = 3$ (frei) $\rightarrow$ Index **3**
5. `17`: $h_0 = 0$ (belegt), $h_1 = (0 + 1^2) \bmod 10 = 1$ (frei) $\rightarrow$ Index **1**
6. `900`: $h_0 = 9$ (frei) $\rightarrow$ Index **9**
7. `417`: $h_0 = 4$ (belegt), $h_1 = (4 + 1) \bmod 10 = 5$ (belegt), $h_2 = (4 + 4) \bmod 10 = 8$ (frei) $\rightarrow$ Index **8**
8. `2302`: $h_0 = 3$ (belegt), $h_1 = (3 + 1) \bmod 10 = 4$ (belegt), $h_2 = (3 + 4) \bmod 10 = 7$ (frei) $\rightarrow$ Index **7**
9. `1920`: $h_0 = 9$ (belegt). Sondierung für $h(1920) = 9$:
   - $i = 0: (9 + 0) \bmod 10 = 9$ *(belegt durch 900)*
   - $i = 1: (9 + 1) \bmod 10 = 0$ *(belegt durch 1001)*
   - $i = 2: (9 + 4) \bmod 10 = 3$ *(belegt durch 1320)*
   - $i = 3: (9 + 9) \bmod 10 = 8$ *(belegt durch 417)*
   - $i = 4: (9 + 16) \bmod 10 = 5$ *(belegt durch 1542)*
   - $i = 5: (9 + 25) \bmod 10 = 4$ *(belegt durch 429)*
   - $i = 6: (9 + 36) \bmod 10 = 5$ *(Wiederholung!)*
   - $i = 7: (9 + 49) \bmod 10 = 8$ *(Wiederholung!)*
   - ...

### Ergebnis (Quadratisches Sondieren, vor `1920`)

| Index | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 |
| :--- | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: |
| **Wert** | `1001` | `17` | *(leer)* | `1320` | `429` | `1542` | *(leer)* | `2302` | `417` | `900` |

---

## 4. Was passiert beim quadratischen Sondieren?

**Der letzte Schlüssel `1920` kann nicht eingefügt werden – obwohl in der Tabelle noch zwei Plätze frei sind (Index `2` und Index `6`)!**

### Warum passiert das?
1. Die Quadratzahlen modulo $10$ können nur die Werte $\{0, 1, 4, 5, 6, 9\}$ annehmen:
   - $0^2 \equiv 0$, $1^2 \equiv 1$, $2^2 \equiv 4$, $3^2 \equiv 9$, $4^2 \equiv 6$, $5^2 \equiv 5 \pmod{10}$ (danach wiederholt es sich symmetrisch).
2. Addiert man diese Werte zu $h(1920) = 9$, erreicht die Sondierung **nur** die Indizes $\{9, 0, 3, 8, 5, 4\}$.
3. Alle diese 6 Plätze sind bereits belegt, während die freien Indizes `2` und `6` **niemals besucht** werden – die Sondierung läuft in einen Endloszyklus.
4. **Lernpunkt (Warum Primzahlen?):**
   - Zwei Schritte $a$ und $b$ landen auf demselben Platz, wenn $b^2 - a^2 = (b - a)(b + a)$ durch $N$ teilbar ist.
   - Ist $N = p$ eine **Primzahl**, lässt sie sich nicht in zwei kleinere Faktoren zerlegen. Für $0 \le a < b \le \frac{p-1}{2}$ sind $(b-a)$ und $(b+a)$ kleiner als $p$, sodass es keine frühen Wiederholungen gibt: Es werden garantiert $\frac{p+1}{2}$ verschiedene Plätze (über die Hälfte der Tabelle) besucht. Solange der Füllgrad **$\le 50\,\%$** bleibt, findet man daher sicher einen freien Platz.
   - Bei **zusammengesetzten Zahlen** kann sich $N$ auf die beiden Faktoren aufteilen (z. B. bei $N = 8$: $(3-1)(3+1) = 2 \cdot 4 = 8$), wodurch deutlich weniger als die Hälfte der Tabelle erreicht wird.
   - Möchte man **100 % der Plätze** erreichen, sondiert man abwechselnd mit $\pm i^2$ (`+0, +1, -1, +4, -4, ...`) bei einer Primzahl der Form $4k + 3$ (z. B. $7, 11, 19$). Hier ist $N = 10$ keine Primzahl und die Tabelle zudem zu $80\,\%$ gefüllt.
