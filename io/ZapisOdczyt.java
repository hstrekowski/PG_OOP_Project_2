package io;

import core.FabrykaOrganizmow;
import core.Organizm;
import core.Swiat;
import zwierzeta.Czlowiek;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public final class ZapisOdczyt {

    private static final String SEKCJA_META = "[META]";
    private static final String SEKCJA_ORG = "[ORGANIZMY]";

    private ZapisOdczyt() {}

    public static void zapisz(Swiat swiat, String sciezka) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(sciezka))) {
            pw.println(SEKCJA_META);
            pw.println("tura=" + swiat.getTura());
            pw.println("szerokosc=" + swiat.getSzerokosc());
            pw.println("wysokosc=" + swiat.getWysokosc());
            pw.println();
            pw.println(SEKCJA_ORG);
            for (Organizm o : swiat.getOrganizmy()) {
                if (o.jestZywy()) pw.println(o.serializuj());
            }
        }
    }

    public static Swiat wczytaj(String sciezka) throws IOException {
        int tura = 0;
        int szer = 20;
        int wys = 20;

        try (BufferedReader br = new BufferedReader(new FileReader(sciezka))) {
            String linia;
            String sekcja = "";

            while ((linia = br.readLine()) != null && !linia.equals(SEKCJA_ORG)) {
                linia = linia.trim();
                if (linia.isEmpty()) continue;
                if (linia.equals(SEKCJA_META)) { sekcja = SEKCJA_META; continue; }
                if (sekcja.equals(SEKCJA_META)) {
                    String[] kv = linia.split("=", 2);
                    if (kv.length != 2) continue;
                    switch (kv[0]) {
                        case "tura":      tura = Integer.parseInt(kv[1]); break;
                        case "szerokosc": szer = Integer.parseInt(kv[1]); break;
                        case "wysokosc":  wys  = Integer.parseInt(kv[1]); break;
                        default: break;
                    }
                }
            }

            Swiat swiat = new Swiat(szer, wys);
            swiat.setTura(tura);

            while ((linia = br.readLine()) != null) {
                linia = linia.trim();
                if (linia.isEmpty()) continue;
                wczytajLinieOrganizmu(linia, swiat);
            }
            return swiat;
        }
    }

    private static void wczytajLinieOrganizmu(String linia, Swiat swiat) {
        String[] czesci = linia.split(";");
        if (czesci.length < 4) return;
        String typ = czesci[0];
        int x = Integer.parseInt(czesci[1]);
        int y = Integer.parseInt(czesci[2]);
        int wiek = Integer.parseInt(czesci[3]);

        Organizm org = FabrykaOrganizmow.stworz(typ, x, y, swiat);
        org.setWiek(wiek);

        if (org instanceof Czlowiek) {
            Czlowiek c = (Czlowiek) org;
            int umTury = 0;
            int cool = 0;
            int silaB = Czlowiek.SILA_PODSTAWOWA;
            for (int i = 4; i < czesci.length; ++i) {
                String[] kv = czesci[i].split("=", 2);
                if (kv.length != 2) continue;
                int v = Integer.parseInt(kv[1]);
                switch (kv[0]) {
                    case "umiejetnoscTury": umTury = v; break;
                    case "cooldown":        cool = v; break;
                    case "silaBazowa":      silaB = v; break;
                    default: break;
                }
            }
            c.przywrocStan(silaB, umTury, cool);
        }

        swiat.dodajOrganizmNatychmiast(org);
    }
}
