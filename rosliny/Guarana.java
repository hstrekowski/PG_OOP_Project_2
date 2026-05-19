package rosliny;

import core.Organizm;
import core.Swiat;
import core.WynikKolizji;

import java.awt.Color;

public class Guarana extends Roslina {

    public Guarana(int x, int y, Swiat swiat) {
        super(0, x, y, swiat);
    }

    @Override
    public String nazwaGatunku() { return "Guarana"; }

    @Override
    public char symbol() { return 'g'; }

    @Override
    public Color kolor() { return new Color(200, 50, 50); }

    @Override
    public WynikKolizji kolizja(Organizm atakujacy) {
        atakujacy.setSila(atakujacy.getSila() + 3);
        swiat.dodajLog(atakujacy.nazwaGatunku() + " zjadl guarane i zyskal +3 sily! (sila=" +
                atakujacy.getSila() + ")");
        return WynikKolizji.ATAKUJACY_WYGRYWA;
    }

    @Override
    protected Organizm stworz(int x, int y) {
        return new Guarana(x, y, swiat);
    }
}
