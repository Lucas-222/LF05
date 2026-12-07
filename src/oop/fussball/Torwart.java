package oop.fussball;

public class Torwart extends Spieler {

    private int reaktion;

    public Torwart(String name, int alter, int staerke, int motivation, int reaktion) {
        super(name, alter, staerke, 0, motivation, 0);
        this.reaktion = reaktion;
    }

    public int getReaktion() {
        return reaktion;
    }

    public void setReaktion(int reaktion) {
        this.reaktion = reaktion;
    }

    @Override
    public String toString() {
        return
                "Name: " + getName() +
                "\nAlter: " + getAlter() +
                "\nStärke (1-10): " + getStaerke() +
                "\nMotivation (1-10): " + getMotivation() +
                "\nReaktion (1-10): " + reaktion
        ;
    }

}
