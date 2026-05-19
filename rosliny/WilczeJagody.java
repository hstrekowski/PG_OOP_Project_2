package rosliny;

import core.Organizm;
import core.Swiat;
import core.WynikKolizji;

import java.awt.Color;

public class WilczeJagody extends Roslina {

    public WilczeJagody(int x, int y, Swiat swiat) {
        super(99, x, y, swiat);
    }

    @Override
    public String nazwaGatunku() { return "WilczeJagody"; }

    @Override
    public char symbol() { return 'w'; }

    @Override
    public Color kolor() { return new Color(110, 50, 140); }

    @Override
    public WynikKolizji kolizja(Organizm atakujacy) {
        swiat.dodajLog(atakujacy.nazwaGatunku() + " zjadl wilcze jagody i padl martwy!");
        return WynikKolizji.OBOJE_GINA;
    }

    @Override
    protected Organizm stworz(int x, int y) {
        return new WilczeJagody(x, y, swiat);
    }
}
