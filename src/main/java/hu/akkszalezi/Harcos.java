package hu.akkszalezi;

public class Harcos extends JatekosKarakter {
    public Harcos(String nev, String fegyverNem, int eletPont, int sebzesPont) {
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

    @Override
    public void sebzodik() {

    }


}
