package oop.fussball;

import java.util.ArrayList;

public class Programm {

    static void main() {
        // Mannschaft 1
        Trainer trainer1 = new Trainer("Trainer 1", 20, 8);

        Torwart torwart1 = new Torwart("Torwart 1", 33, 7, 8, 5);

        ArrayList<Spieler> spieler1 = new ArrayList<>();
        spieler1.add(new Spieler("Spieler 1", 12, 4, 5, 1, 90));
        spieler1.add(new Spieler("Spieler 2", 45, 5, 7, 2, 0));
        spieler1.add(new Spieler("Spieler 3", 65, 6, 8, 3, 10));
        spieler1.add(new Spieler("Spieler 4", 123, 7, 6, 3, 22));
        spieler1.add(new Spieler("Spieler 5", 12, 8, 5, 4, 43));
        spieler1.add(new Spieler("Spieler 6", 21, 9, 2, 5, 25));
        spieler1.add(new Spieler("Spieler 7", 24, 1, 3, 6, 1));
        spieler1.add(new Spieler("Spieler 8", 34, 3, 1, 7, 29));
        spieler1.add(new Spieler("Spieler 9", 53, 4, 8, 8, 43));
        spieler1.add(new Spieler("Spieler 10", 83, 6, 2, 9, 12));

        Mannschaft mannschaft1 = new Mannschaft("Mannschaft 1", trainer1, torwart1, spieler1);

        // Mannschaft 2
        Trainer trainer2 = new Trainer("Trainer 2", 34, 10);

        Torwart torwart2 = new Torwart("Torwart 2", 12, 4, 1, 10);

        ArrayList<Spieler> spieler2 = new ArrayList<>();
        spieler2.add(new Spieler("Spieler 11", 45, 4, 5, 1, 90));
        spieler2.add(new Spieler("Spieler 12", 12, 5, 7, 2, 0));
        spieler2.add(new Spieler("Spieler 13", 67, 6, 8, 3, 10));
        spieler2.add(new Spieler("Spieler 14", 120, 8, 5, 7, 22));
        spieler2.add(new Spieler("Spieler 15", 45, 8, 6, 4, 43));
        spieler2.add(new Spieler("Spieler 16", 71, 4, 8, 5, 25));
        spieler2.add(new Spieler("Spieler 17", 28, 1, 9, 5, 1));
        spieler2.add(new Spieler("Spieler 18", 34, 3, 10, 7, 29));
        spieler2.add(new Spieler("Spieler 19", 53, 2, 2, 2, 43));
        spieler2.add(new Spieler("Spieler 20", 73, 1, 1, 2, 12));

        Mannschaft mannschaft2 = new Mannschaft("Mannschaft 2", trainer2, torwart2, spieler2);

        // Spiel
        Spiel spiel = new Spiel(mannschaft1, mannschaft2);

        // Gameplay
        Gameplay.spielen(spiel);

        // Ausgabe
        System.out.println(spiel);


    }

}
