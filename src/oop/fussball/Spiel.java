package oop.fussball;

public class Spiel {
    private final Mannschaft heimMannschaft;
    private final Mannschaft gastMannschaft;
    private final StringBuilder spielverlauf;

    public Spiel(Mannschaft heimMannschaft, Mannschaft gastMannschaft) {
        this.heimMannschaft = heimMannschaft;
        this.gastMannschaft = gastMannschaft;
        this.spielverlauf = new StringBuilder();
    }

    @Override
    public String toString() {
        return
                "Spiel:\n" +
                "\nHeim Mannschaft: \n" + heimMannschaft +
                "Gast Mannschaft: \n" + gastMannschaft +
                "Spielverlauf: " + spielverlauf
        ;
    }

}
