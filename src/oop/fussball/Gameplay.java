package oop.fussball;

import helper.Service;

public class Gameplay {
    private static final int spielzeit = 90;
    private static final int maxNachspielzeit = 10;
    private static final int maxZeitZurAktion = 10;

    private static int ermittleMannschaftswert(Mannschaft mannschaft) {
        return mannschaft.getMotivation() * mannschaft.getStaerke() * mannschaft.getTrainer().getErfahrung();
    }

    private static boolean erzieltTor(Spieler schuetze, Torwart torwart) {
        return schuetze.getStaerke() + Service.getRandomInt(-2, 2) > torwart.getReaktion() + Service.getRandomInt(-2, 2);
    }

    private static Spieler getRandomSpieler(Mannschaft mannschaft) {
        return mannschaft.getSpielerListe().get(Service.getRandomInt(0, mannschaft.getSpielerListe().size()));
    }

    public static void spielen(Spiel spiel) {
        int spieldauer = spielzeit + Service.getRandomInt(0, maxNachspielzeit);
        int spielminute = Service.getRandomInt(0, maxZeitZurAktion);

        int mannschaftWertHeim = ermittleMannschaftswert(spiel.getHeimMannschaft());
        int mannschaftWertGast = ermittleMannschaftswert(spiel.getGastMannschaft());

        while (spielminute < spieldauer) {
            int rand = Service.getRandomInt(0, mannschaftWertHeim + mannschaftWertGast);
            Mannschaft angreifendeMannschaft = rand > mannschaftWertHeim ? spiel.getGastMannschaft() : spiel.getHeimMannschaft();
            Mannschaft verteidigendeMannschaft = angreifendeMannschaft == spiel.getHeimMannschaft() ? spiel.getGastMannschaft() : spiel.getHeimMannschaft();
            Spieler angreifenderSpieler = getRandomSpieler(angreifendeMannschaft);

            if (erzieltTor(angreifenderSpieler, verteidigendeMannschaft.getTorwart())) {
                angreifenderSpieler.addTor();
                spiel.addTor(angreifendeMannschaft, angreifenderSpieler, spielminute);
            }

            spielminute += Service.getRandomInt(0, maxZeitZurAktion);

        }
    }

}
