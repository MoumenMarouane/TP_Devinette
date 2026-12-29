package com.example.threebottlesgame.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Partie {
    public enum Status { EN_COURS, GAGNEE, PERDUE }
    private final long id, dateDebut;
    private final Joueur joueur;
    private final Niveau niveau;
    private final List<Verre> verres = new ArrayList<>();
    private final List<Rotation> rotations = new ArrayList<>();
    private final List<Tentative> tentatives = new ArrayList<>();
    private Status status = Status.EN_COURS;
    public Partie(long id, Joueur joueur, Niveau niveau) {
        if (id < 0 || joueur == null || niveau == null) throw new IllegalArgumentException("Partie invalide.");
        this.id=id; this.dateDebut=id; this.joueur=joueur; this.niveau=niveau;
    }
    void ajouterVerre(Verre verre) { if (verres.size() >= niveau.getNbrVerre()) throw new IllegalStateException("Trop de verres."); verres.add(verre); }
    void ajouterRotation(Rotation rotation) {
        if (rotation.getOrder() != rotations.size()+1 || !verres.contains(rotation.getPremierVerre()) || !verres.contains(rotation.getSecondVerre())) throw new IllegalArgumentException("Rotation hors partie ou ordre invalide.");
        rotations.add(rotation);
    }
    void ajouterTentative(Tentative tentative) {
        if (status != Status.EN_COURS || !tentatives.isEmpty() || tentative.getNumero() != 1 || getVerre(tentative.getNumeroVerreChoisi()) == null) throw new IllegalStateException("Tentative non valide pour cette partie.");
        tentatives.add(tentative);
    }
    void terminer(Status status) { if (this.status != Status.EN_COURS || status == Status.EN_COURS) throw new IllegalStateException("Transition de statut invalide."); this.status=status; }
    public long getId() { return id; }
    public long getDateDebut() { return dateDebut; }
    public Joueur getJoueur() { return joueur; }
    public Niveau getNiveau() { return niveau; }
    public Status getStatus() { return status; }
    public List<Verre> getVerres() { return Collections.unmodifiableList(verres); }
    public List<Rotation> getRotations() { return Collections.unmodifiableList(rotations); }
    public List<Tentative> getTentatives() { return Collections.unmodifiableList(tentatives); }
    public Verre getVerre(int numero) { for (Verre v: verres) if (v.getNumero()==numero) return v; return null; }
    public Verre getVerreAvecPiece() { for (Verre v: verres) if (v.isCachePiece()) return v; throw new IllegalStateException("Aucun verre ne cache la pièce."); }
}
