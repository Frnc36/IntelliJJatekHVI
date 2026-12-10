package hu.akkszalezi;

public class Varazslo extends JatekosKarakter implements VarazslasraKepes {

    public Varazslo(String nev, String fegyverNem, int eletPont, int sebzesPont) {
        super(nev, fegyverNem, eletPont, sebzesPont);
    }

    @Override
    public void bemutatkozik() {
        System.out.println("Szia nevem " + getNev());
    }

    @Override
    public void tamad() {
        System.out.println("\tFegyverem: " + getFegyverNem() + "\n");
    }

}
