package rosliny;

import core.Organizm;
import core.Swiat;

import java.awt.Color;

public class Mlecz extends Roslina {

    public Mlecz(int x, int y, Swiat swiat) {
        super(0, x, y, swiat);
    }

    @Override
    public String nazwaGatunku() { return "Mlecz"; }

    @Override
    public char symbol() { return 'm'; }

    @Override
    public Color kolor() { return new Color(245, 220, 60); }

    @Override
    protected int liczbaProbSiewu() { return 3; }

    @Override
    protected Organizm stworz(int x, int y) {
        return new Mlecz(x, y, swiat);
    }
}
