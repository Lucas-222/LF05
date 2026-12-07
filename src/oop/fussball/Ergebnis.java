package oop.fussball;

public class Ergebnis {
    private int toreHeimMannschaft;
    private int toreGasteMannschaft;

    public int getToreHeimMannschaft() {
        return toreHeimMannschaft;
    }

    public int getToreGastMannschaft() {
        return toreGasteMannschaft;
    }

    public void addToreHeimMannschaft() {
        toreHeimMannschaft += 1;
    }

    public void addToreGastMannschaft() {
        toreGasteMannschaft += 1;
    }

    @Override
    public String toString() {
        return
                "\nErgebnis:\n" +
                "Tore heim Mannschaft: " + getToreHeimMannschaft() +
                "\nTore gast Mannschaft: " + getToreGastMannschaft()
        ;
    }

}