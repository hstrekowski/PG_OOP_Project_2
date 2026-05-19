package zwierzeta;

import core.Kierunek;
import core.Organizm;
import core.Swiat;

import java.awt.Color;

public class Czlowiek extends Zwierze {

    public static final int SILA_PODSTAWOWA = 5;
    public static final int INICJATYWA = 4;
    public static final int CZAS_DZIALANIA = 5;
    public static final int CZAS_COOLDOWNU = 5;

    private Kierunek kierunek;
    private int umiejetnoscTury;
    private int cooldownTury;
    private int silaBazowa;

    public Czlowiek(int x, int y, Swiat swiat) {
        super(SILA_PODSTAWOWA, INICJATYWA, x, y, swiat);
        this.kierunek = Kierunek.BRAK;
        this.umiejetnoscTury = 0;
        this.cooldownTury = 0;
        this.silaBazowa = SILA_PODSTAWOWA;
    }

    @Override
    public String nazwaGatunku() { return "Czlowiek"; }

    @Override
    public char symbol() { return '@'; }

    @Override
    public Color kolor() { return new Color(20, 20, 20); }

    @Override
    public void setSila(int s) {
        int przyrost = s - sila;
        silaBazowa += przyrost;
        sila = s;
    }

    public void setKierunek(Kierunek k) { this.kierunek = k; }
    public Kierunek getKierunek() { return kierunek; }

    public int getUmiejetnoscTury() { return umiejetnoscTury; }
    public int getCooldownTury() { return cooldownTury; }
    public int getSilaBazowa() { return silaBazowa; }

    public void przywrocStan(int silaBazowa, int umiejetnoscTury, int cooldownTury) {
        this.silaBazowa = silaBazowa;
        this.umiejetnoscTury = umiejetnoscTury;
        this.cooldownTury = cooldownTury;
        this.sila = umiejetnoscTury > 0 ? silaBazowa + umiejetnoscTury : silaBazowa;
    }

    private void aktualizujUmiejetnosc() {
        if (umiejetnoscTury > 0) {
            sila = silaBazowa + umiejetnoscTury;
            --umiejetnoscTury;
            if (umiejetnoscTury == 0) {
                cooldownTury = CZAS_COOLDOWNU;
                swiat.dodajLog("Magiczny Eliksir wygasl! Cooldown: " + CZAS_COOLDOWNU + " tur.");
            }
        } else {
            sila = silaBazowa;
            if (cooldownTury > 0) --cooldownTury;
        }
    }

    @Override
    public void akcja() {
        aktualizujUmiejetnosc();

        if (kierunek == Kierunek.BRAK) return;

        int nx = x + kierunek.getDx();
        int ny = y + kierunek.getDy();
        kierunek = Kierunek.BRAK;
        ruszSie(nx, ny);
    }

    public void aktywujUmiejetnosc() {
        if (umiejetnoscTury > 0) {
            swiat.dodajLog("Umiejetnosc juz aktywna!");
            return;
        }
        if (cooldownTury > 0) {
            swiat.dodajLog("Umiejetnosc na cooldownie! Pozostalo: " + cooldownTury + " tur.");
            return;
        }
        umiejetnoscTury = CZAS_DZIALANIA;
        sila = silaBazowa + umiejetnoscTury;
        swiat.dodajLog("Magiczny Eliksir aktywowany! Sila: " + sila);
    }

    public String stanUmiejetnosci() {
        if (umiejetnoscTury > 0) {
            return "Eliksir aktywny (" + umiejetnoscTury + " tur, sila:" + sila + ")";
        }
        if (cooldownTury > 0) {
            return "Cooldown: " + cooldownTury + " tur";
        }
        return "Gotowa [Q]";
    }

    @Override
    public String serializuj() {
        return super.serializuj() + ";umiejetnoscTury=" + umiejetnoscTury
                + ";cooldown=" + cooldownTury
                + ";silaBazowa=" + silaBazowa;
    }

    @Override
    protected Organizm stworz(int x, int y) {
        return null;
    }

    @Override
    protected void reprodukuj(Organizm partner) {
    }
}
