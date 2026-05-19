package zwierzeta;

import core.Organizm;
import core.Swiat;

import java.awt.Color;

public class Owca extends Zwierze {

    public Owca(int x, int y, Swiat swiat) {
        super(4, 4, x, y, swiat);
    }

    @Override
    public String nazwaGatunku() { return "Owca"; }

    @Override
    public char symbol() { return 'O'; }

    @Override
    public Color kolor() { return new Color(245, 245, 245); }

    @Override
    protected Organizm stworz(int x, int y) {
        return new Owca(x, y, swiat);
    }
}
