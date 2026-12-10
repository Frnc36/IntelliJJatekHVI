package hu.akkszalezi;

public interface Karakter {
    void bemutatkozik();

    void tamad(Karakter ellenseg);

    boolean elMeg();

    void sebzodik(int mennyiseg);
}
