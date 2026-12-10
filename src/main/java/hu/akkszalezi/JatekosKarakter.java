package hu.akkszalezi;

public abstract class JatekosKarakter implements Karakter {
    private String nev;
    private String fegyverNem;

    public JatekosKarakter(String fegyverNem, String nev) {
        this.fegyverNem = fegyverNem;
        this.nev = nev;
    }

    public String getNev() {
        return nev;
    }

    public String getFegyverNem() {
        return fegyverNem;
    }

}
