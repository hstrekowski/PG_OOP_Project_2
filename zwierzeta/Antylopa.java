package zwierzeta;

import core.Kierunek;
import core.Organizm;
import core.Pozycja;
import core.Swiat;
import core.WynikKolizji;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Antylopa extends Zwierze {

    public Antylopa(int x, int y, Swiat swiat) {
        super(4, 4, x, y, swiat);
    }

    @Override
    public String nazwaGatunku() { return "Antylopa"; }

    @Override
    public char symbol() { return 'A'; }

    @Override
    public Color kolor() { return new Color(160, 100, 60); }

    @Override
    public void akcja() {
        Kierunek[] ruchy = Kierunek.ruchowe();
        Kierunek k = ruchy[swiat.getRng().nextInt(ruchy.length)];
        int nx = x + 2 * k.getDx();
        int ny = y + 2 * k.getDy();
        if (!swiat.czyWBounds(nx, ny)) {
            nx = x + k.getDx();
            ny = y + k.getDy();
        }
        ruszSie(nx, ny);
    }

    @Override
    public WynikKolizji kolizja(Organizm atakujacy) {
        if (atakujacy.nazwaGatunku().equals(nazwaGatunku())) {
            return super.kolizja(atakujacy);
        }
        Random rng = swiat.getRng();
        if (rng.nextInt(2) == 0) {
            List<Pozycja> wolne = new ArrayList<>(swiat.getWolneSasiadujacePola(x, y));
            wolne.removeIf(p -> p.getX() == atakujacy.getX() && p.getY() == atakujacy.getY());
            if (!wolne.isEmpty()) {
                Pozycja p = wolne.get(rng.nextInt(wolne.size()));
                swiat.przesunOrganizm(this, p.getX(), p.getY());
                swiat.dodajLog("Antylopa uciekla przed " + atakujacy.nazwaGatunku() + "!");
                return WynikKolizji.UCIECZKA;
            }
        }
        return super.kolizja(atakujacy);
    }

    @Override
    protected Organizm stworz(int x, int y) {
        return new Antylopa(x, y, swiat);
    }
}
