package zwierzeta;

import core.Organizm;
import core.Swiat;

import java.awt.Color;

public class Wilk extends Zwierze {

    public Wilk(int x, int y, Swiat swiat) {
        super(9, 5, x, y, swiat);
    }

    @Override
    public String nazwaGatunku() { return "Wilk"; }

    @Override
    public char symbol() { return 'W'; }

    @Override
    public Color kolor() { return new Color(60, 60, 60); }

    @Override
    protected Organizm stworz(int x, int y) {
        return new Wilk(x, y, swiat);
    }
}
