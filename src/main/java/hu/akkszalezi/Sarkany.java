package hu.akkszalezi;

public class Sarkany implements Karakter, VarazslasraKepes {

    private String nev;
    private String kepesseg;

    public Sarkany(String nev, String kepesseg) {
        this.nev = nev;
        this.kepesseg = kepesseg;
    }

    public String getKepesseg() {
        return kepesseg;
    }

    public String getNev() {
        return nev;
    }

    @Override
    public void bemutatkozik() {
        System.out.println("Sárkány neve:" + getNev());
    }

    @Override
    public void tamad() {
        System.out.println("\tKépessége: " + getKepesseg());
    }

    @Override
    public boolean varazslas() {
        return true;
    }
}
