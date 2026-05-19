package core;

import zwierzeta.Czlowiek;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class Swiat {

    private final int szerokosc;
    private final int wysokosc;
    private int tura;
    private final List<Organizm> organizmy;
    private final List<Organizm> doDodania;
    private final Organizm[][] siatka;
    private final List<String> dziennik;
    private Czlowiek czlowiek;
    private final Random rng;

    public Swiat(int szerokosc, int wysokosc) {
        this.szerokosc = szerokosc;
        this.wysokosc = wysokosc;
        this.tura = 0;
        this.organizmy = new ArrayList<>();
        this.doDodania = new ArrayList<>();
        this.siatka = new Organizm[wysokosc][szerokosc];
        this.dziennik = new ArrayList<>();
        this.czlowiek = null;
        this.rng = new Random();
    }

    public int getSzerokosc() { return szerokosc; }
    public int getWysokosc() { return wysokosc; }
    public int getTura() { return tura; }
    public List<Organizm> getOrganizmy() { return Collections.unmodifiableList(organizmy); }
    public List<String> getDziennik() { return Collections.unmodifiableList(dziennik); }
    public Czlowiek getCzlowiek() { return czlowiek; }
    public Random getRng() { return rng; }

    public boolean czyWBounds(int x, int y) {
        return x >= 0 && x < szerokosc && y >= 0 && y < wysokosc;
    }

    public Organizm getOrganizmAt(int x, int y) {
        if (!czyWBounds(x, y)) return null;
        return siatka[y][x];
    }

    public List<Pozycja> getSasiadujacePola(int x, int y) {
        List<Pozycja> wynik = new ArrayList<>();
        for (Kierunek k : Kierunek.ruchowe()) {
            int nx = x + k.getDx();
            int ny = y + k.getDy();
            if (czyWBounds(nx, ny)) wynik.add(new Pozycja(nx, ny));
        }
        return wynik;
    }

    public List<Pozycja> getWolneSasiadujacePola(int x, int y) {
        List<Pozycja> wynik = new ArrayList<>();
        for (Pozycja p : getSasiadujacePola(x, y)) {
            if (siatka[p.getY()][p.getX()] == null) wynik.add(p);
        }
        return wynik;
    }

    public void dodajLog(String wiadomosc) {
        dziennik.add(wiadomosc);
    }

    public void przesunOrganizm(Organizm org, int nx, int ny) {
        if (!czyWBounds(nx, ny)) return;
        siatka[org.getY()][org.getX()] = null;
        org.setX(nx);
        org.setY(ny);
        siatka[ny][nx] = org;
    }

    public void usunOrganizm(Organizm org) {
        if (!org.jestZywy()) return;
        org.setZywy(false);
        if (siatka[org.getY()][org.getX()] == org) {
            siatka[org.getY()][org.getX()] = null;
        }
    }

    public void dodajOrganizm(Organizm org) {
        int nx = org.getX();
        int ny = org.getY();
        if (!czyWBounds(nx, ny)) return;
        if (siatka[ny][nx] != null) return;
        siatka[ny][nx] = org;
        doDodania.add(org);
    }

    public void dodajOrganizmNatychmiast(Organizm org) {
        int nx = org.getX();
        int ny = org.getY();
        if (!czyWBounds(nx, ny)) return;
        if (siatka[ny][nx] != null) return;
        siatka[ny][nx] = org;
        organizmy.add(org);
        if (org instanceof Czlowiek) czlowiek = (Czlowiek) org;
    }

    public void rozwiazKolizje(WynikKolizji wynik, Organizm atak, Organizm obr, int nx, int ny) {
        switch (wynik) {
            case ATAKUJACY_WYGRYWA:
                usunOrganizm(obr);
                przesunOrganizm(atak, nx, ny);
                break;
            case OBRONCA_WYGRYWA:
                usunOrganizm(atak);
                break;
            case ODPARTY:
                break;
            case OBOJE_GINA:
                usunOrganizm(atak);
                usunOrganizm(obr);
                break;
            case UCIECZKA:
                przesunOrganizm(atak, nx, ny);
                break;
        }
    }

    public void wykonajTure() {
        dziennik.clear();

        List<Organizm> kolejnosc = new ArrayList<>();
        for (Organizm o : organizmy) {
            if (o.jestZywy()) kolejnosc.add(o);
        }
        kolejnosc.sort(Comparator
                .comparingInt(Organizm::getInicjatywa).reversed()
                .thenComparing(Comparator.comparingInt(Organizm::getWiek).reversed()));

        for (Organizm o : kolejnosc) {
            if (o.jestZywy()) o.akcja();
        }

        for (Organizm o : organizmy) {
            if (o.jestZywy()) o.inkrementujWiek();
        }

        organizmy.addAll(doDodania);
        doDodania.clear();
        organizmy.removeIf(o -> !o.jestZywy());
        ++tura;
    }

    public void setKierunekCzlowieka(Kierunek k) {
        if (czlowiek != null) czlowiek.setKierunek(k);
    }

    public void aktywujUmiejetnoscCzlowieka() {
        if (czlowiek != null) czlowiek.aktywujUmiejetnosc();
    }

    public String stanUmiejetnosciCzlowieka() {
        if (czlowiek != null) return czlowiek.stanUmiejetnosci();
        return "brak gracza";
    }

    public Pozycja losowePuste() {
        int x;
        int y;
        do {
            x = rng.nextInt(szerokosc);
            y = rng.nextInt(wysokosc);
        } while (siatka[y][x] != null);
        return new Pozycja(x, y);
    }

    public void wyczysc() {
        organizmy.clear();
        doDodania.clear();
        for (int y = 0; y < wysokosc; ++y) {
            for (int x = 0; x < szerokosc; ++x) siatka[y][x] = null;
        }
        dziennik.clear();
        tura = 0;
        czlowiek = null;
    }

    public void setTura(int tura) { this.tura = tura; }

    public void inicjalizuj() {
        wyczysc();

        dodajLosowo("Czlowiek", 1);
        dodajLosowo("Wilk", 3);
        dodajLosowo("Owca", 3);
        dodajLosowo("Lis", 3);
        dodajLosowo("Zolw", 3);
        dodajLosowo("Antylopa", 3);
        dodajLosowo("Trawa", 4);
        dodajLosowo("Mlecz", 3);
        dodajLosowo("Guarana", 3);
        dodajLosowo("WilczeJagody", 3);
        dodajLosowo("BarszczSosnowskiego", 2);
    }

    private void dodajLosowo(String typ, int ile) {
        for (int i = 0; i < ile; ++i) {
            Pozycja p = losowePuste();
            Organizm org = FabrykaOrganizmow.stworz(typ, p.getX(), p.getY(), this);
            dodajOrganizmNatychmiast(org);
        }
    }
}
