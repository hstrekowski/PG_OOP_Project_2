package rosliny;

import core.Organizm;
import core.Swiat;

import java.awt.Color;

public class Trawa extends Roslina {

    public Trawa(int x, int y, Swiat swiat) {
        super(0, x, y, swiat);
    }

    @Override
    public String nazwaGatunku() { return "Trawa"; }

    @Override
    public char symbol() { return 't'; }

    @Override
    public Color kolor() { return new Color(120, 200, 90); }

    @Override
    protected Organizm stworz(int x, int y) {
        return new Trawa(x, y, swiat);
    }
}
