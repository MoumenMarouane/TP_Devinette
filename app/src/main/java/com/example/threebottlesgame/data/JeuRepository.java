package com.example.threebottlesgame.data;

import com.example.threebottlesgame.model.Joueur;
import com.example.threebottlesgame.model.Partie;

import java.util.List;

/** Frontière de persistance; le domaine n'est pas dépendant d'Android. */
public interface JeuRepository {
    Joueur chargerJoueur();
    void sauvegarderJoueur(Joueur joueur);
    void sauvegarderPartie(Partie partie);
    List<HistoriquePartie> chargerHistorique();
}
