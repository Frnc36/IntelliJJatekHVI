package hu.akkszalezi;

public class Main {
    public static void main(String[] args) {
        Karakter[] karakterek = new Karakter[4];
        karakterek[0] = new Harcos("Kard", "Harcos");
        karakterek[1] = new Varazslo("Pálca", "Varázsló");
        karakterek[2] = new Ijasz("Íj", "Íjász");
        karakterek[3] = new Sarkany("Fogatlan", "Tűz");
        for (Karakter karakter : karakterek) {
            karakter.bemutatkozik();
            karakter.tamad();
            if (karakter instanceof VarazslasraKepes){
                System.out.println("---");
                if (karakter instanceof  JatekosKarakter){
                    JatekosKarakter jk = (JatekosKarakter) karakter;
                    System.out.println(((JatekosKarakter)jk).getNev() +" tud varászolni!");

                }
            }
        }
        /*
        System.out.println("Ki tud varázsolni?");
        for (Karakter karakter : karakterek) {
            if (karakter.varazslas()){
                System.out.println(((JatekosKarakter)karakter).getNev() +" tud varászolni!");
            }
        }
        for (Karakter karakter : karakterek) {
            if (karakter instanceof Varazslo) {
                System.out.println(((Varazslo) karakter).getNev() + " tud varászolni");
            }
        }
        */
    }//main
}//class