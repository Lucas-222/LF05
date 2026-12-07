package oop.fussball;

import java.util.ArrayList;

public class Mannschaft {
    private String name;
    private Trainer trainer;
    private Torwart torwart;
    private ArrayList<Spieler> spielerListe;

    public Mannschaft(String name, Trainer trainer, Torwart torwart, ArrayList<Spieler> spielerListe) {
        this.name = name;
        this.trainer = trainer;
        this.torwart = torwart;
        this.spielerListe = spielerListe;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    public Torwart getTorwart() {
        return torwart;
    }

    public void setTorwart(Torwart torwart) {
        this.torwart = torwart;
    }

    public ArrayList<Spieler> getSpielerListe() {
        return spielerListe;
    }

    public void setSpielerListe(ArrayList<Spieler> spielerListe) {
        this.spielerListe = spielerListe;
    }

    public int getMotivation() {
        int gesamtMotivation = 0;

        for (Spieler spieler : spielerListe) {
            gesamtMotivation += spieler.getMotivation();
        }

        return gesamtMotivation + torwart.getMotivation();
    }

    public int getStaerke() {
        int gesamtStaerke = 0;

        for (Spieler spieler : spielerListe) {
            gesamtStaerke += spieler.getStaerke();
        }

        return gesamtStaerke + torwart.getStaerke();
    }

    private String getFormattedPlayers() {
        StringBuilder s = new StringBuilder();

        for (Spieler spieler : spielerListe) {
            s.append(spieler).append("\n\n");
        }

        return s.toString();
    }

    @Override
    public String toString() {
        return
                "Trainer:\n" + getTrainer() + "\n" +
                "\nTorwart:\n"+ getTorwart() + "\n" +
                "\nSpieler:\n" + getFormattedPlayers() + "\n"
        ;
    }
}