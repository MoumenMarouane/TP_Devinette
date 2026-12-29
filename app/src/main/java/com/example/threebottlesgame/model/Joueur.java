package com.example.threebottlesgame.model;

public final class Joueur {
    private int id;
    private String nom;
    private int niveauActuel;
    public Joueur() { }
    public Joueur(int id, String nom, int niveauActuel) { this.id = id; this.nom = nom; this.niveauActuel = niveauActuel; }
    public int getId() { return id; }
    public String getNom() { return nom; }
    public int getNiveauActuel() { return niveauActuel; }
    public void setId(int id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setNiveauActuel(int niveauActuel) { this.niveauActuel = niveauActuel; }
}
