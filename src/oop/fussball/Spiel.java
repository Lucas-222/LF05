package oop.fussball;

public class Spiel {
    private Mannschaft heimMannschaft;
    private Mannschaft gastMannschaft;
    private StringBuilder spielverlauf;

    public Spiel(Mannschaft heimMannschaft, Mannschaft gastMannschaft, StringBuilder spielverlauf) {
        this.heimMannschaft = heimMannschaft;
        this.gastMannschaft = gastMannschaft;
        this.spielverlauf = spielverlauf;
    }

    public Mannschaft getHeimMannschaft() {
        return heimMannschaft;
    }

    public Mannschaft getGastMannschaft() {
        return gastMannschaft;
    }

    public StringBuilder getSpielverlauf() {
        return spielverlauf;
    }

    @Override
    public String toString() {
        return
                "Spiel:\n" +
                "\nHeim Mannschaft: \n" + getHeimMannschaft() +
                "Gast Mannschaft: \n" + getGastMannschaft() +
                "Spielverlauf: " + getSpielverlauf()
        ;
    }

}
