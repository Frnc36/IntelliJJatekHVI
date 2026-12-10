package hu.akkszalezi;

public abstract class JatekosKarakter implements Karakter {
    private String nev;
    private String fegyverNem;
    private int eletPont;
    private int sebzesPont;

    public JatekosKarakter(String nev, String fegyverNem, int eletPont, int sebzesPont) {
        this.nev = nev;
        this.fegyverNem = fegyverNem;
        this.eletPont = eletPont;
        this.sebzesPont = sebzesPont;
    }

    public String getNev() {
        return nev;
    }

    public String getFegyverNem() {
        return fegyverNem;
    }

    public int getEletPont() {
        return eletPont;
    }

    public int getSebzesPont() {
        return sebzesPont;
    }

    @Override
    public boolean elMeg() {
        return getEletPont() > 0;
    }

    @Override
    public void tamad(Karakter ellenseg) {
        System.out.println(nev + "támadja: "+ ellenseg.get);
        ellenseg.sebzodik(sebzesPont);
    }

    @Override
    public void sebzodik(int mennyiseg) {
        this.eletPont -= mennyiseg;
        //if (this.eletPont < 0) this.eletPont = 0;
        System.out.println(nev + " kapott" + sebzesPont + " sebzés; " + "Hp: " + eletPont);
    }

    @Override
    public String toString() {
        return "JatekosKarakter{" +
                "nev='" + nev + '\'' +
                ", fegyverNem='" + fegyverNem + '\'' +
                ", eletPont=" + eletPont +
                ", sebzesPont=" + sebzesPont +
                '}';
    }
}
