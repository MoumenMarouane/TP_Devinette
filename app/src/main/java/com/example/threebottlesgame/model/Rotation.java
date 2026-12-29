package com.example.threebottlesgame.model;

public final class Rotation {
    private final int order;
    private final Verre premierVerre, secondVerre;
    public Rotation(int order, Verre premierVerre, Verre secondVerre) {
        if (order < 1 || premierVerre == null || secondVerre == null || premierVerre == secondVerre) throw new IllegalArgumentException("Rotation invalide.");
        this.order=order; this.premierVerre=premierVerre; this.secondVerre=secondVerre;
    }
    public int getOrder() { return order; }
    public Verre getPremierVerre() { return premierVerre; }
    public Verre getSecondVerre() { return secondVerre; }
}
