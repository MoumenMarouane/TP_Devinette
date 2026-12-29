package com.example.threebottlesgame.model;

public final class Rotation {
    private int order;
    private Verre premierVerre, secondVerre;
    public Rotation() { }
    public Rotation(int order, Verre premierVerre, Verre secondVerre) {
        if (order < 1 || premierVerre == null || secondVerre == null || premierVerre == secondVerre) throw new IllegalArgumentException("Rotation invalide.");
        this.order=order; this.premierVerre=premierVerre; this.secondVerre=secondVerre;
    }
    public int getOrder() { return order; }
    public Verre getPremierVerre() { return premierVerre; }
    public Verre getSecondVerre() { return secondVerre; }
    public void setOrder(int order) { this.order = order; }
    public void setPremierVerre(Verre premierVerre) { this.premierVerre = premierVerre; }
    public void setSecondVerre(Verre secondVerre) { this.secondVerre = secondVerre; }
}
