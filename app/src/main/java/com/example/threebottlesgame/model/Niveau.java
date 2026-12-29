package com.example.threebottlesgame.model;

public final class Niveau {
    private int niveau, nbrVerre, speed, nbrRotation, nbrTentative;
    public Niveau() { }
    public Niveau(int niveau, int nbrVerre, int speed, int nbrRotation, int nbrTentative) {
        this.niveau=niveau; this.nbrVerre=nbrVerre; this.speed=speed; this.nbrRotation=nbrRotation; this.nbrTentative=nbrTentative;
    }
    public int getNiveau() { return niveau; }
    public int getNbrVerre() { return nbrVerre; }
    public int getSpeed() { return speed; }
    public int getNbrRotation() { return nbrRotation; }
    public int getNbrTentative() { return nbrTentative; }
    public void setNiveau(int niveau) { this.niveau = niveau; }
    public void setNbrVerre(int nbrVerre) { this.nbrVerre = nbrVerre; }
    public void setSpeed(int speed) { this.speed = speed; }
    public void setNbrRotation(int nbrRotation) { this.nbrRotation = nbrRotation; }
    public void setNbrTentative(int nbrTentative) { this.nbrTentative = nbrTentative; }
}
