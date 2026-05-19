package core;

import java.awt.Color;

public abstract class Organizm {

    protected int sila;
    protected final int inicjatywa;
    protected int x;
    protected int y;
    protected int wiek;
    protected boolean zywy;
    protected final Swiat swiat;

    protected Organizm(int sila, int inicjatywa, int x, int y, Swiat swiat) {
        this.sila = sila;
        this.inicjatywa = inicjatywa;
        this.x = x;
        this.y = y;
        this.wiek = 0;
        this.zywy = true;
        this.swiat = swiat;
    }

    public abstract void akcja();
    public abstract WynikKolizji kolizja(Organizm atakujacy);
    public abstract String nazwaGatunku();
    public abstract char symbol();
    public abstract Color kolor();

    public boolean jestZwierze() { return false; }
    public boolean jestRoslina() { return false; }

    public int getSila() { return sila; }
    public void setSila(int sila) { this.sila = sila; }
    public int getInicjatywa() { return inicjatywa; }
    public int getX() { return x; }
    public void setX(int x) { this.x = x; }
    public int getY() { return y; }
    public void setY(int y) { this.y = y; }
    public int getWiek() { return wiek; }
    public void inkrementujWiek() { ++wiek; }
    public void setWiek(int wiek) { this.wiek = wiek; }
    public boolean jestZywy() { return zywy; }
    public void setZywy(boolean zywy) { this.zywy = zywy; }
    public Swiat getSwiat() { return swiat; }

    public String serializuj() {
        return nazwaGatunku() + ";" + x + ";" + y + ";" + wiek;
    }
}
