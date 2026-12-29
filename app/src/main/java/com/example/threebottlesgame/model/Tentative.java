package com.example.threebottlesgame.model;

public final class Tentative {
    private final int numero, numeroVerreChoisi;
    private final long date;
    private final boolean correcte;
    public Tentative(int numero, int numeroVerreChoisi, long date, boolean correcte) {
        if (numero < 1 || numeroVerreChoisi < 1 || date < 0) throw new IllegalArgumentException("Tentative invalide.");
        this.numero=numero; this.numeroVerreChoisi=numeroVerreChoisi; this.date=date; this.correcte=correcte;
    }
    public int getNumero() { return numero; }
    public int getNumeroVerreChoisi() { return numeroVerreChoisi; }
    public long getDate() { return date; }
    public boolean isCorrecte() { return correcte; }
}
