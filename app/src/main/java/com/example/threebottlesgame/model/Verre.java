package com.example.threebottlesgame.model;

public final class Verre {
    private int numero;
    private int position;
    private boolean cachePiece;
    public Verre() { }
    public Verre(int numero, int position, boolean cachePiece) {
        if (numero < 1 || position < 1) throw new IllegalArgumentException("Verre invalide.");
        this.numero=numero; this.position=position; this.cachePiece=cachePiece;
    }
    public int getNumero() { return numero; }
    public int getPosition() { return position; }
    public boolean isCachePiece() { return cachePiece; }
    public void setNumero(int numero) { this.numero = numero; }
    public void setCachePiece(boolean cachePiece) { this.cachePiece = cachePiece; }
    public void setPosition(int position) { this.position=position; }
}
