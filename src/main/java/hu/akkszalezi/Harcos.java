package hu.akkszalezi;

public class Harcos extends JatekosKarakter {
    public Harcos(String fegyverNem, String nev) {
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
        return false;
    }


}
