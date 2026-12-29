package com.example.threebottlesgame.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Partie {
    public enum Status { EN_COURS, GAGNEE, PERDUE }
    private long id, dateDebut;
    private Joueur joueur;
    private Niveau niveau;
    private Status status;
    private Verre verrePiece;
    private final List<Verre> verres = new ArrayList<>();
    private final List<Rotation> rotations = new ArrayList<>();
    private final List<Tentative> tentatives = new ArrayList<>();

    public Partie() { }
    public Partie(long id, Joueur joueur, Niveau niveau) { this.id=id; this.dateDebut=id; this.joueur=joueur; this.niveau=niveau; }
    public long getId() { return id; }
    public long getDateDebut() { return dateDebut; }
    public Joueur getJoueur() { return joueur; }
    public Niveau getNiveau() { return niveau; }
    public Status getStatus() { return status; }
    public Verre getVerrePiece() { return verrePiece; }
    public Verre getVerreAvecPiece() { return verrePiece; }
    public List<Verre> getVerres() { return Collections.unmodifiableList(verres); }
    public List<Rotation> getRotations() { return Collections.unmodifiableList(rotations); }
    public List<Tentative> getTentatives() { return Collections.unmodifiableList(tentatives); }
    public Verre getVerre(int numero) { for (Verre verre : verres) if (verre.getNumero() == numero) return verre; return null; }
    public void setId(long id) { this.id=id; }
    public void setDateDebut(long dateDebut) { this.dateDebut=dateDebut; }
    public void setJoueur(Joueur joueur) { this.joueur=joueur; }
    public void setNiveau(Niveau niveau) { this.niveau=niveau; }
    public void setStatus(Status status) { this.status=status; }
    public void setVerrePiece(Verre verrePiece) { this.verrePiece=verrePiece; }
    public void ajouterVerre(Verre verre) { verres.add(verre); }
    public void ajouterRotation(Rotation rotation) { rotations.add(rotation); }
    public void ajouterTentative(Tentative tentative) { tentatives.add(tentative); }
    public void terminer(Status status) { this.status=status; }
    public void setVerres(List<Verre> values) { verres.clear(); if (values != null) verres.addAll(values); }
    public void setRotations(List<Rotation> values) { rotations.clear(); if (values != null) rotations.addAll(values); }
    public void setTentatives(List<Tentative> values) { tentatives.clear(); if (values != null) tentatives.addAll(values); }
}
