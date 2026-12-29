package com.example.threebottlesgame.model;

public final class Niveau {
    private final int niveau, nbrVerre, speed, nbrRotation, nbrTentative;
    public Niveau(int niveau, int nbrVerre, int speed, int nbrRotation, int nbrTentative) {
        if (niveau < 1 || nbrVerre < 2 || nbrVerre > 5 || speed < 1 || nbrRotation < 0 || nbrTentative < 1) throw new IllegalArgumentException("Configuration de niveau invalide.");
        this.niveau=niveau; this.nbrVerre=nbrVerre; this.speed=speed; this.nbrRotation=nbrRotation; this.nbrTentative=nbrTentative;
    }
    public int getNiveau() { return niveau; }
    public int getNbrVerre() { return nbrVerre; }
    public int getSpeed() { return speed; }
    public int getNbrRotation() { return nbrRotation; }
    public int getNbrTentative() { return nbrTentative; }
}
