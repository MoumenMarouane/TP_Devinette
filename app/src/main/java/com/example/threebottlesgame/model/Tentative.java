package com.example.threebottlesgame.model;

public final class Tentative {
    private int id, numero;
    private long date;
    private Verre verreChoisi;
    private boolean correcte;
    public Tentative() { }
    public Tentative(int numero, int numeroVerreChoisi, long date, boolean correcte) {
        if (numero < 1 || numeroVerreChoisi < 1 || date < 0) throw new IllegalArgumentException("Tentative invalide.");
        this.numero=numero; this.verreChoisi=new Verre(numeroVerreChoisi, numeroVerreChoisi, false); this.date=date;
    }
    public Tentative(int id, int numero, Verre verreChoisi, long date) { this.id=id; this.numero=numero; this.verreChoisi=verreChoisi; this.date=date; }
    public int getId() { return id; }
    public void setId(int id) { this.id=id; }
    public int getNumero() { return numero; }
    public int getNumeroVerreChoisi() { return verreChoisi == null ? 0 : verreChoisi.getNumero(); }
    public Verre getVerreChoisi() { return verreChoisi; }
    public void setVerreChoisi(Verre verreChoisi) { this.verreChoisi=verreChoisi; }
    public long getDate() { return date; }
    public boolean isCorrecte() { return correcte; }
    public void setCorrecte(boolean correcte) { this.correcte=correcte; }
    public void setNumero(int numero) { this.numero=numero; }
    public void setDate(long date) { this.date=date; }
}
