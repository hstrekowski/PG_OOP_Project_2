package gui;

import core.FabrykaOrganizmow;
import core.Kierunek;
import core.Organizm;
import core.Swiat;

import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JComponent;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.KeyStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PanelSwiata extends JPanel {

    private static final int ROZMIAR_KOMORKI = 28;
    private static final Color KOLOR_PUSTEGO = new Color(250, 250, 250);
    private static final Color KOLOR_SIATKI = new Color(200, 200, 200);

    private Swiat swiat;
    private final Runnable onZmianaStanu;

    public PanelSwiata(Swiat swiat, Runnable onZmianaStanu) {
        this.swiat = swiat;
        this.onZmianaStanu = onZmianaStanu;
        setBackground(Color.WHITE);
        odswiezRozmiar();
        zarejestrujKlawisze();
        zarejestrujMysz();
    }

    public void setSwiat(Swiat swiat) {
        this.swiat = swiat;
        odswiezRozmiar();
        revalidate();
        repaint();
    }

    public Swiat getSwiat() { return swiat; }

    private void odswiezRozmiar() {
        Dimension d = new Dimension(
                swiat.getSzerokosc() * ROZMIAR_KOMORKI + 1,
                swiat.getWysokosc() * ROZMIAR_KOMORKI + 1);
        setPreferredSize(d);
        setMinimumSize(d);
    }

    private void zarejestrujKlawisze() {
        InputMap im = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap am = getActionMap();

        im.put(KeyStroke.getKeyStroke("UP"), "gora");
        im.put(KeyStroke.getKeyStroke("DOWN"), "dol");
        im.put(KeyStroke.getKeyStroke("LEFT"), "lewo");
        im.put(KeyStroke.getKeyStroke("RIGHT"), "prawo");
        im.put(KeyStroke.getKeyStroke("SPACE"), "tura");
        im.put(KeyStroke.getKeyStroke("Q"), "umiejetnosc");

        am.put("gora", akcjaRuchu(Kierunek.GORA));
        am.put("dol", akcjaRuchu(Kierunek.DOL));
        am.put("lewo", akcjaRuchu(Kierunek.LEWO));
        am.put("prawo", akcjaRuchu(Kierunek.PRAWO));
        am.put("tura", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                swiat.setKierunekCzlowieka(Kierunek.BRAK);
                swiat.wykonajTure();
                onZmianaStanu.run();
            }
        });
        am.put("umiejetnosc", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                swiat.aktywujUmiejetnoscCzlowieka();
                onZmianaStanu.run();
            }
        });
    }

    private AbstractAction akcjaRuchu(final Kierunek k) {
        return new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                swiat.setKierunekCzlowieka(k);
                swiat.wykonajTure();
                onZmianaStanu.run();
            }
        };
    }

    private void zarejestrujMysz() {
        addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                int kx = e.getX() / ROZMIAR_KOMORKI;
                int ky = e.getY() / ROZMIAR_KOMORKI;
                if (!swiat.czyWBounds(kx, ky)) return;
                if (swiat.getOrganizmAt(kx, ky) != null) return;
                pokazMenuDodawania(e.getX(), e.getY(), kx, ky);
            }
        });
    }

    private void pokazMenuDodawania(int px, int py, final int kx, final int ky) {
        JPopupMenu menu = new JPopupMenu("Dodaj organizm");
        for (final String typ : FabrykaOrganizmow.WSZYSTKIE_GATUNKI) {
            if (typ.equals("Czlowiek")) continue;
            JMenuItem item = new JMenuItem(typ);
            item.addActionListener(ev -> {
                Organizm org = FabrykaOrganizmow.stworz(typ, kx, ky, swiat);
                swiat.dodajOrganizmNatychmiast(org);
                swiat.dodajLog("Dodano " + typ + " na (" + kx + "," + ky + ").");
                onZmianaStanu.run();
            });
            menu.add(item);
        }
        menu.show(this, px, py);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int w = swiat.getSzerokosc();
        int h = swiat.getWysokosc();

        for (int y = 0; y < h; ++y) {
            for (int x = 0; x < w; ++x) {
                int px = x * ROZMIAR_KOMORKI;
                int py = y * ROZMIAR_KOMORKI;
                Organizm org = swiat.getOrganizmAt(x, y);
                g2.setColor(org == null ? KOLOR_PUSTEGO : org.kolor());
                g2.fillRect(px, py, ROZMIAR_KOMORKI, ROZMIAR_KOMORKI);
                if (org != null) {
                    rysujSymbol(g2, org, px, py);
                }
            }
        }

        g2.setColor(KOLOR_SIATKI);
        for (int x = 0; x <= w; ++x) {
            g2.drawLine(x * ROZMIAR_KOMORKI, 0, x * ROZMIAR_KOMORKI, h * ROZMIAR_KOMORKI);
        }
        for (int y = 0; y <= h; ++y) {
            g2.drawLine(0, y * ROZMIAR_KOMORKI, w * ROZMIAR_KOMORKI, y * ROZMIAR_KOMORKI);
        }

        g2.dispose();
    }

    private void rysujSymbol(Graphics2D g2, Organizm org, int px, int py) {
        Color tlo = org.kolor();
        double jasnosc = (0.299 * tlo.getRed() + 0.587 * tlo.getGreen() + 0.114 * tlo.getBlue()) / 255.0;
        g2.setColor(jasnosc > 0.6 ? Color.BLACK : Color.WHITE);
        g2.setFont(new Font(Font.MONOSPACED, Font.BOLD, ROZMIAR_KOMORKI - 10));
        String s = String.valueOf(org.symbol());
        FontMetrics fm = g2.getFontMetrics();
        int sx = px + (ROZMIAR_KOMORKI - fm.stringWidth(s)) / 2;
        int sy = py + (ROZMIAR_KOMORKI - fm.getHeight()) / 2 + fm.getAscent();
        g2.drawString(s, sx, sy);
    }
}
