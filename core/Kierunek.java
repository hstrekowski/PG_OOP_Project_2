package core;

public enum Kierunek {
    GORA(0, -1),
    DOL(0, 1),
    LEWO(-1, 0),
    PRAWO(1, 0),
    BRAK(0, 0);

    private final int dx;
    private final int dy;

    Kierunek(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    public int getDx() { return dx; }
    public int getDy() { return dy; }

    public static Kierunek[] ruchowe() {
        return new Kierunek[] { GORA, DOL, LEWO, PRAWO };
    }
}
