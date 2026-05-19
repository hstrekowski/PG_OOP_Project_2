package rosliny;

import core.Organizm;
import core.Pozycja;
import core.Swiat;
import core.WynikKolizji;

import java.awt.Color;

public class BarszczSosnowskiego extends Roslina {

    public BarszczSosnowskiego(int x, int y, Swiat swiat) {
        super(10, x, y, swiat);
    }

    @Override
    public String nazwaGatunku() { return "BarszczSosnowskiego"; }

    @Override
    public char symbol() { return 'B'; }

    @Override
    public Color kolor() { return new Color(150, 200, 80); }

    @Override
    public void akcja() {
        for (Pozycja p : swiat.getSasiadujacePola(x, y)) {
            Organizm org = swiat.getOrganizmAt(p.getX(), p.getY());
            if (org != null && org.jestZywy() && org.jestZwierze()) {
                swiat.dodajLog("Barszcz Sosnowskiego zabija " + org.nazwaGatunku() + " na " + p + "!");
                swiat.usunOrganizm(org);
            }
        }
        super.akcja();
    }

    @Override
    public WynikKolizji kolizja(Organizm atakujacy) {
        swiat.dodajLog(atakujacy.nazwaGatunku() + " probowalo zjesc barszcz i padlo!");
        return WynikKolizji.OBRONCA_WYGRYWA;
    }

    @Override
    protected Organizm stworz(int x, int y) {
        return new BarszczSosnowskiego(x, y, swiat);
    }
}
