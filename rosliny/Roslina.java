package rosliny;

import core.Organizm;
import core.Pozycja;
import core.Swiat;
import core.WynikKolizji;

import java.util.List;
import java.util.Random;

public abstract class Roslina extends Organizm {

    private static final int SZANSA_SIEWU_PROCENT = 10;

    protected Roslina(int sila, int x, int y, Swiat swiat) {
        super(sila, 0, x, y, swiat);
    }

    @Override
    public boolean jestRoslina() { return true; }

    @Override
    public void akcja() {
        Random rng = swiat.getRng();
        for (int i = 0; i < liczbaProbSiewu(); ++i) {
            if (rng.nextInt(100) < SZANSA_SIEWU_PROCENT) {
                List<Pozycja> wolne = swiat.getWolneSasiadujacePola(x, y);
                if (!wolne.isEmpty()) {
                    Pozycja p = wolne.get(rng.nextInt(wolne.size()));
                    swiat.dodajOrganizm(stworz(p.getX(), p.getY()));
                    swiat.dodajLog(nazwaGatunku() + " rozsial nasiona na " + p + ".");
                }
            }
        }
    }

    @Override
    public WynikKolizji kolizja(Organizm atakujacy) {
        swiat.dodajLog(atakujacy.nazwaGatunku() + " zjadl " + nazwaGatunku() + ".");
        return WynikKolizji.ATAKUJACY_WYGRYWA;
    }

    protected int liczbaProbSiewu() { return 1; }

    protected abstract Organizm stworz(int x, int y);
}
