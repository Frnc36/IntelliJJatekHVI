package hu.akkszalezi;

public class Main {
    public static void main(String[] args) {
        Karakter[] karakterek = new Karakter[4];
        karakterek[0] = new Harcos("Harcos", "Kard",100, 15);
        karakterek[1] = new Varazslo("Varázsló", "Pálca", 60, 35);
        karakterek[2] = new Ijasz("Íjász", "Íj", 70, 25);
        karakterek[3] = new Sarkany("Fogatlan", "Tűz");
        for (Karakter karakter : karakterek) {
            karakter.bemutatkozik();
            karakter.tamad();
            if (karakter instanceof VarazslasraKepes){
                System.out.print(" --- ");
                if (karakter instanceof JatekosKarakter jk){
                    System.out.print(jk.getNev());
                }else if (karakter instanceof Sarkany){
                    Sarkany s = (Sarkany) karakter;
                    System.out.print(s.getNev());

                }
                System.out.print(" tud varázsolni!");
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