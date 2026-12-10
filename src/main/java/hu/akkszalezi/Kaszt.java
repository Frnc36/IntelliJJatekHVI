package hu.akkszalezi;

public abstract class Kaszt implements Karakter {
    private String nev;
    private String fegyverNem;

    public Kaszt(String fegyverNem, String nev) {
        this.fegyverNem = fegyverNem;
        this.nev = nev;
    }

    public String getNev() {
        return nev;
    }

    public String getFegyverNem() {
        return fegyverNem;
    }

    @Override
    public abstract void bemutatkozik();

    @Override
    public abstract void tamad();
}
