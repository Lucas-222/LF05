package oop.fussball;

public class Programm {

    static void main() {
        Trainer trainer = new Trainer("Trainer", 30, 7);
        Spieler spieler = new Spieler("Spieler", 18, 8, 7, 6, 120);

        System.out.println(trainer);
        System.out.println(spieler);

    }

}
