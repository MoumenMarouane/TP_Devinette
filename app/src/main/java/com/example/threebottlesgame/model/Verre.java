package com.example.threebottlesgame.model;

public final class Verre {
    private final int numero;
    private int position;
    private final boolean cachePiece;
    public Verre(int numero, int position, boolean cachePiece) {
        if (numero < 1 || position < 1) throw new IllegalArgumentException("Verre invalide.");
        this.numero=numero; this.position=position; this.cachePiece=cachePiece;
    }
    public int getNumero() { return numero; }
    public int getPosition() { return position; }
    public boolean isCachePiece() { return cachePiece; }
    void setPosition(int position) { this.position=position; }
}
