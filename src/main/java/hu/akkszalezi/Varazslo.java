package hu.akkszalezi;

public class Varazslo extends JatekosKarakter implements VarazslasraKepes {
    public Varazslo(String fegyverNem, String nev) {
        super(fegyverNem, nev);
    }

    @Override
    public void bemutatkozik() {
        System.out.println("Szia nevem " + getNev());
    }

    @Override
    public void tamad() {
        System.out.println("\tFegyverem: " + getFegyverNem() + "\n");
    }

    @Override
    public boolean varazslas() {
        return true;
    }
}
