package zwierzeta;

import core.Kierunek;
import core.Organizm;
import core.Pozycja;
import core.Swiat;
import core.WynikKolizji;

import java.util.List;
import java.util.Random;

public abstract class Zwierze extends Organizm {

    protected Zwierze(int sila, int inicjatywa, int x, int y, Swiat swiat) {
        super(sila, inicjatywa, x, y, swiat);
    }

    @Override
    public boolean jestZwierze() { return true; }

    @Override
    public void akcja() {
        Kierunek[] ruchy = Kierunek.ruchowe();
        Kierunek k = ruchy[swiat.getRng().nextInt(ruchy.length)];
        int nx = x + k.getDx();
        int ny = y + k.getDy();
        ruszSie(nx, ny);
    }

    @Override
    public WynikKolizji kolizja(Organizm atakujacy) {
        if (atakujacy.nazwaGatunku().equals(nazwaGatunku())) {
            reprodukuj(atakujacy);
            return WynikKolizji.ODPARTY;
        }
        if (atakujacy.getSila() >= sila) {
            swiat.dodajLog(atakujacy.nazwaGatunku() + " pokonal " + nazwaGatunku() + "!");
            return WynikKolizji.ATAKUJACY_WYGRYWA;
        }
        swiat.dodajLog(nazwaGatunku() + " odparl atak " + atakujacy.nazwaGatunku() + "!");
        return WynikKolizji.OBRONCA_WYGRYWA;
    }

    protected void ruszSie(int nx, int ny) {
        if (!swiat.czyWBounds(nx, ny)) return;
        Organizm target = swiat.getOrganizmAt(nx, ny);
        if (target == null) {
            swiat.przesunOrganizm(this, nx, ny);
        } else {
            WynikKolizji wynik = target.kolizja(this);
            swiat.rozwiazKolizje(wynik, this, target, nx, ny);
        }
    }

    protected void reprodukuj(Organizm partner) {
        List<Pozycja> wolne = swiat.getWolneSasiadujacePola(x, y);
        if (wolne.isEmpty()) {
            wolne = swiat.getWolneSasiadujacePola(partner.getX(), partner.getY());
        }
        if (wolne.isEmpty()) return;

        Random rng = swiat.getRng();
        Pozycja p = wolne.get(rng.nextInt(wolne.size()));
        swiat.dodajOrganizm(stworz(p.getX(), p.getY()));
        swiat.dodajLog("Nowy " + nazwaGatunku() + " urodzil sie na " + p + "!");
    }

    protected abstract Organizm stworz(int x, int y);
}
