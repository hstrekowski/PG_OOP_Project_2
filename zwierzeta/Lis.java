package zwierzeta;

import core.Kierunek;
import core.Organizm;
import core.Swiat;

import java.awt.Color;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Lis extends Zwierze {

    public Lis(int x, int y, Swiat swiat) {
        super(3, 7, x, y, swiat);
    }

    @Override
    public String nazwaGatunku() { return "Lis"; }

    @Override
    public char symbol() { return 'F'; }

    @Override
    public Color kolor() { return new Color(230, 130, 40); }

    @Override
    public void akcja() {
        List<Kierunek> ruchy = new java.util.ArrayList<>(Arrays.asList(Kierunek.ruchowe()));
        Random rng = swiat.getRng();
        Collections.shuffle(ruchy, rng);

        for (Kierunek k : ruchy) {
            int nx = x + k.getDx();
            int ny = y + k.getDy();
            if (!swiat.czyWBounds(nx, ny)) continue;

            Organizm target = swiat.getOrganizmAt(nx, ny);
            if (target != null && target.getSila() > sila) continue;

            ruszSie(nx, ny);
            return;
        }
    }

    @Override
    protected Organizm stworz(int x, int y) {
        return new Lis(x, y, swiat);
    }
}
