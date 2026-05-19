package zwierzeta;

import core.Organizm;
import core.Swiat;
import core.WynikKolizji;

import java.awt.Color;

public class Zolw extends Zwierze {

    public Zolw(int x, int y, Swiat swiat) {
        super(2, 1, x, y, swiat);
    }

    @Override
    public String nazwaGatunku() { return "Zolw"; }

    @Override
    public char symbol() { return 'Z'; }

    @Override
    public Color kolor() { return new Color(40, 110, 50); }

    @Override
    public void akcja() {
        if (swiat.getRng().nextInt(4) == 0) {
            super.akcja();
        }
    }

    @Override
    public WynikKolizji kolizja(Organizm atakujacy) {
        if (atakujacy.nazwaGatunku().equals(nazwaGatunku())) {
            return super.kolizja(atakujacy);
        }
        if (atakujacy.getSila() < 5) {
            swiat.dodajLog("Zolw odparl atak " + atakujacy.nazwaGatunku() + "! Napastnik sie wycofal.");
            return WynikKolizji.ODPARTY;
        }
        return super.kolizja(atakujacy);
    }

    @Override
    protected Organizm stworz(int x, int y) {
        return new Zolw(x, y, swiat);
    }
}
