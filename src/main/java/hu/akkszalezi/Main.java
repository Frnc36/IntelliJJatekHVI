package hu.akkszalezi;

public class Main {
    public static void main(String[] args) {
        Karakter[] kasztok = new Karakter[4];
        kasztok[0] = new Harcos("Kard", "Harcos");
        kasztok[1] = new Varazslo("Pálca", "Varázsló");
        kasztok[2] = new Ijasz("Íj", "Íjász");
        kasztok[3] = new Sarkany("Fogatlan", "Tűz");
        for (Karakter kaszt : kasztok) {
            kaszt.bemutatkozik();
            kaszt.tamad();
        }
    }//main
}//class