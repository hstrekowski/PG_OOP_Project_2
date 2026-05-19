package gui;

import core.Kierunek;
import core.Swiat;
import io.ZapisOdczyt;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.WindowConstants;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.io.File;
import java.io.IOException;

public class GlowneOkno extends JFrame {

    private static final String AUTOR = "Hubert Strekowski";
    private static final String INDEKS = "208381";
    private static final String TYTUL = "Wirtualny Swiat - " + AUTOR + " (" + INDEKS + ")";

    private Swiat swiat;
    private PanelSwiata panelSwiata;
    private JLabel etykietaInfo;
    private JLabel etykietaUmiejetnosci;
    private JTextArea polkoDziennika;
    private final JFileChooser plikChooser;

    public GlowneOkno() {
        super(TYTUL);
        this.swiat = new Swiat(20, 20);
        this.swiat.inicjalizuj();
        this.plikChooser = new JFileChooser(new File("."));

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        zbudujLayout();
        odswiezUI();
        pack();
        setLocationRelativeTo(null);
    }

    private void zbudujLayout() {
        setLayout(new BorderLayout(8, 8));

        // GORA: info o autorze + tura + status umiejetnosci
        JPanel gora = new JPanel();
        gora.setLayout(new BoxLayout(gora, BoxLayout.Y_AXIS));
        gora.setBorder(BorderFactory.createEmptyBorder(8, 12, 4, 12));

        JLabel etAutor = new JLabel("Autor: " + AUTOR + "  |  Nr indeksu: " + INDEKS);
        etAutor.setFont(etAutor.getFont().deriveFont(Font.BOLD, 14f));

        etykietaInfo = new JLabel(" ");
        etykietaUmiejetnosci = new JLabel(" ");

        gora.add(etAutor);
        gora.add(Box.createVerticalStrut(4));
        gora.add(etykietaInfo);
        gora.add(etykietaUmiejetnosci);

        add(gora, BorderLayout.NORTH);

        // CENTRUM: panel swiata
        panelSwiata = new PanelSwiata(swiat, this::odswiezUI);
        panelSwiata.setFocusable(true);
        JPanel centrum = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        centrum.add(panelSwiata);
        add(centrum, BorderLayout.CENTER);

        // PRAWO: dziennik
        polkoDziennika = new JTextArea(20, 28);
        polkoDziennika.setEditable(false);
        polkoDziennika.setLineWrap(true);
        polkoDziennika.setWrapStyleWord(true);
        polkoDziennika.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(polkoDziennika);
        scroll.setBorder(BorderFactory.createTitledBorder("Dziennik zdarzen"));
        scroll.setPreferredSize(new Dimension(320, 0));
        add(scroll, BorderLayout.EAST);

        // DOL: przyciski
        JPanel dol = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        JButton btnTura = new JButton("Nowa tura (Spacja)");
        JButton btnUm = new JButton("Aktywuj umiejetnosc (Q)");
        JButton btnZapisz = new JButton("Zapisz");
        JButton btnWczytaj = new JButton("Wczytaj");
        JButton btnNowa = new JButton("Nowa gra");

        btnTura.addActionListener(e -> {
            swiat.setKierunekCzlowieka(Kierunek.BRAK);
            swiat.wykonajTure();
            odswiezUI();
        });
        btnUm.addActionListener(e -> { swiat.aktywujUmiejetnoscCzlowieka(); odswiezUI(); });
        btnZapisz.addActionListener(e -> akcjaZapisz());
        btnWczytaj.addActionListener(e -> akcjaWczytaj());
        btnNowa.addActionListener(e -> nowaGra());

        dol.add(btnTura);
        dol.add(btnUm);
        dol.add(btnZapisz);
        dol.add(btnWczytaj);
        dol.add(btnNowa);
        add(dol, BorderLayout.SOUTH);
    }

    private void odswiezUI() {
        etykietaInfo.setText("Tura: " + swiat.getTura()
                + "  |  Organizmow: " + swiat.getOrganizmy().size());
        etykietaUmiejetnosci.setText("Magiczny Eliksir: " + swiat.stanUmiejetnosciCzlowieka());
        etykietaUmiejetnosci.setForeground(kolorStatusu());

        StringBuilder sb = new StringBuilder();
        for (String s : swiat.getDziennik()) sb.append("- ").append(s).append('\n');
        if (swiat.getDziennik().isEmpty()) sb.append("(brak zdarzen w tej turze)");
        polkoDziennika.setText(sb.toString());
        polkoDziennika.setCaretPosition(0);

        panelSwiata.repaint();
    }

    private Color kolorStatusu() {
        if (swiat.getCzlowiek() == null) return Color.GRAY;
        if (swiat.getCzlowiek().getUmiejetnoscTury() > 0) return new Color(180, 60, 60);
        if (swiat.getCzlowiek().getCooldownTury() > 0) return new Color(120, 120, 60);
        return new Color(40, 120, 40);
    }

    private void nowaGra() {
        swiat = new Swiat(20, 20);
        swiat.inicjalizuj();
        panelSwiata.setSwiat(swiat);
        odswiezUI();
    }

    private void akcjaZapisz() {
        if (plikChooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;
        File f = plikChooser.getSelectedFile();
        try {
            ZapisOdczyt.zapisz(swiat, f.getAbsolutePath());
            swiat.dodajLog("Zapisano stan do: " + f.getName());
            odswiezUI();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Blad zapisu: " + ex.getMessage(),
                    "Blad", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void akcjaWczytaj() {
        if (plikChooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;
        File f = plikChooser.getSelectedFile();
        try {
            Swiat nowy = ZapisOdczyt.wczytaj(f.getAbsolutePath());
            this.swiat = nowy;
            panelSwiata.setSwiat(nowy);
            swiat.dodajLog("Wczytano stan z: " + f.getName());
            pack();
            odswiezUI();
        } catch (IOException | RuntimeException ex) {
            JOptionPane.showMessageDialog(this, "Blad odczytu: " + ex.getMessage(),
                    "Blad", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void uruchom() {
        javax.swing.SwingUtilities.invokeLater(() -> {
            GlowneOkno okno = new GlowneOkno();
            okno.setVisible(true);
            okno.panelSwiata.requestFocusInWindow();
        });
    }
}
