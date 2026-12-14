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

    public Mannschaft getHeimMannschaft() {
        return heimMannschaft;
    }

    public Mannschaft getGastMannschaft() {
        return gastMannschaft;
    }

    public StringBuilder getSpielverlauf() {
        return spielverlauf;
    }

    public void addTor(Mannschaft mannschaft, Spieler spieler, int minute) {
        spielverlauf.append(spieler.getName())
                .append(" von der Mannschaft: ")
                .append(mannschaft.getName())
                .append(" hat in der ")
                .append(minute)
                .append(" ein Tor erzielt\n");
    }

    @Override
    public String toString() {
        return
                "Spiel:\n" +
                "\nHeim Mannschaft:\n" + heimMannschaft +
                "Gast Mannschaft:\n" + gastMannschaft +
                "Spielverlauf:\n" + spielverlauf
        ;
    }

}
