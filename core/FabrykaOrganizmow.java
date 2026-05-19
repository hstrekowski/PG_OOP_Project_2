package core;

import rosliny.BarszczSosnowskiego;
import rosliny.Guarana;
import rosliny.Mlecz;
import rosliny.Trawa;
import rosliny.WilczeJagody;
import zwierzeta.Antylopa;
import zwierzeta.Czlowiek;
import zwierzeta.Lis;
import zwierzeta.Owca;
import zwierzeta.Wilk;
import zwierzeta.Zolw;

import java.util.Arrays;
import java.util.List;

public final class FabrykaOrganizmow {

    public static final List<String> WSZYSTKIE_GATUNKI = Arrays.asList(
            "Wilk", "Owca", "Lis", "Zolw", "Antylopa", "Czlowiek",
            "Trawa", "Mlecz", "Guarana", "WilczeJagody", "BarszczSosnowskiego"
    );

    private FabrykaOrganizmow() {}

    public static Organizm stworz(String typ, int x, int y, Swiat swiat) {
        switch (typ) {
            case "Wilk":                return new Wilk(x, y, swiat);
            case "Owca":                return new Owca(x, y, swiat);
            case "Lis":                 return new Lis(x, y, swiat);
            case "Zolw":                return new Zolw(x, y, swiat);
            case "Antylopa":            return new Antylopa(x, y, swiat);
            case "Czlowiek":            return new Czlowiek(x, y, swiat);
            case "Trawa":               return new Trawa(x, y, swiat);
            case "Mlecz":               return new Mlecz(x, y, swiat);
            case "Guarana":             return new Guarana(x, y, swiat);
            case "WilczeJagody":        return new WilczeJagody(x, y, swiat);
            case "BarszczSosnowskiego": return new BarszczSosnowskiego(x, y, swiat);
            default: throw new IllegalArgumentException("Nieznany gatunek: " + typ);
        }
    }
}
