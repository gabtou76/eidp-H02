package H05.h3;

public class Main {

    /*
Eigene Lösung, nicht aus den Unterlagen.

* Zeile 1 & 2 (`double x = 0;` und `switch (x) {`): `double` ist im `switch`-Ausdruck unzulässig (nur ganzzahlige Typen, `char`, `String` und `enum` sind erlaubt). Korrektur: `int x = 0;` in Zeile 1 (Typanpassung auf einen zulässigen Ganzzahltyp).


* Zeile 12 (`case <7:`): Ein `case`-Label erfordert einen konstanten Ausdruck, keinen relationalen Vergleichsausdruck. Korrektur: `case 7:` (ersetzt `<7` durch eine konstante Ganzzahl).


* Zeile 14 (`case 2:`): Der Wert `2` ist bereits in Zeile 3 als `case`-Label vorhanden; doppelte `case`-Konstanten sind unzulässig. Korrektur: `case 8:` (eindeutiger konstanter Wert).


* Begründung für `UNIKOELN`: In Zeile 9 steht `break;`, wodurch der Fall-through nach `case 5:` (`"I"`) beendet wird und die nachfolgenden Ausgaben (`"K"`, `"0E"`, `"L"`, `"N"`) nicht mehr durchfallen können.


* Anpassung des Codes für `UNIKOELN`: `break;` in Zeile 9 entfernen und nach Zeile 17 (`System.out.println("N");`) ein `break;` einfügen (damit ab `case 2:` durch alle Ausgaben bis `"N"` gefallen wird).


* Passender Wert für `x`: `x = 2` (Einstieg bei `case 2:` mit Ausgabe `"U"` und Fall-through bis `"N"`).
    */
}
