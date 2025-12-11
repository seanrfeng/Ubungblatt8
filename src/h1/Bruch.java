package h1;

public class Bruch {
    public int zaehler;
    public int nenner;

    public Bruch(int zaehler, int nenner) {
        this.zaehler = zaehler;
        this.nenner = nenner;
    }

    // private ggT nach Vorgabe (Euklidischer Algorithmus)
    private int ggT(int x, int y) {
        // Behandlung von negativen Argumenten: ggT positiv zurückgeben
        x = Math.abs(x);
        y = Math.abs(y);
        if (x == 0 && y == 0) return 0; // theoretisch undefiniert, hier 0
        if (y == 0) return x;
        while (y != 0) {
            int r = x % y;
            x = y;
            y = r;
        }
        return Math.abs(x);
    }

    // kürzt den Bruch (speichert Ergebnis in zaehler/nenner)
    public void shorten() {
        if (this.nenner == 0) {
            // kein Kürzen möglich, Nenner 0 belassen (siehe Aufgabenstellung keine Extra-Regel)
            return;
        }
        int g = ggT(this.zaehler, this.nenner);
        if (g == 0) return; // nichts zu tun
        this.zaehler = this.zaehler / g;
        this.nenner = this.nenner / g;
        // Optional: Vorzeichen nur im Zähler (üblich), falls erwünscht:
        if (this.nenner < 0) {
            this.zaehler = -this.zaehler;
            this.nenner = -this.nenner;
        }
    }

    // prüft, ob zwei Brüche denselben Wert repräsentieren
    public boolean hasSameValueAs(Bruch b) {
        // Kreuzmultiplizieren: a1/b1 == a2/b2  <=>  a1*b2 == a2*b1
        // Achtung Overflow wird hier nicht behandelt extra (Aufgabe verlangt einfache Implementierung).
        return (long)this.zaehler * (long)b.nenner == (long)b.zaehler * (long)this.nenner;
    }

    @Override
    public String toString() {
        return zaehler + "/" + nenner;
    }
}
