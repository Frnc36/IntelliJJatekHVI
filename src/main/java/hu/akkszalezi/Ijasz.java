package hu.akkszalezi;

public class Ijasz extends JatekosKarakter {

    public Ijasz(String nev, String fegyverNem, int eletPont, int sebzesPont) {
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
