package november_10.p1;

import java.util.concurrent.ThreadLocalRandom;

public class Main {
    public static void main(String[] args) {
        // Zahl von 1 (inklusive) bis 101 (exklusive) -> 1 bis 100
        int wuerfelzahl = ThreadLocalRandom.current().nextInt(1, 7);
        System.out.println("Du hast eine " + wuerfelzahl + " gewürfelt und hast damit...");

        if (wuerfelzahl == 1 || wuerfelzahl == 4) {
            System.out.println("gewonnen :)");
        } else if(wuerfelzahl == 2) {
            System.out.println("verloren haha");
        } else {
            System.out.println("unentschieden :/");
        }
    }
}
