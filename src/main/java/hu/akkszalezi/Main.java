package hu.akkszalezi;

public class Main {
    public static void main(String[] args) {
        Kaszt[] kasztok = new Kaszt[3];
        kasztok[0] = new Harcos("Kard", "Harcos");
        kasztok[1] = new Varazslo("Pálca", "Varázsló");
        kasztok[2] = new Ijasz("Íj", "Íjász");
        for (Kaszt kaszt : kasztok) {
            kaszt.bemutatkozik();
            kaszt.tamad();
        }
    }//main
}//class