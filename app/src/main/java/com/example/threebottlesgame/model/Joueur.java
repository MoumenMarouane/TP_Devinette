package com.example.threebottlesgame.model;

public final class Joueur {
    private final int id;
    private final String nom;
    private int niveauActuel;
    public Joueur(int id, String nom, int niveauActuel) {
        if (id <= 0 || niveauActuel < 1 || nom == null || nom.trim().isEmpty()) throw new IllegalArgumentException("Joueur invalide.");
        this.id = id; this.nom = nom; this.niveauActuel = niveauActuel;
    }
    public int getId() { return id; }
    public String getNom() { return nom; }
    public int getNiveauActuel() { return niveauActuel; }
    public void debloquerNiveauSuivant(int maximum) { if (niveauActuel < maximum) niveauActuel++; }
}
