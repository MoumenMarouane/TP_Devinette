package com.example.threebottlesgame.business;

import com.example.threebottlesgame.data.HistoriquePartie;
import com.example.threebottlesgame.model.GameResult;
import com.example.threebottlesgame.model.Joueur;
import com.example.threebottlesgame.model.Partie;
import java.util.List;

public interface JeuService {
    void initialiser(Joueur joueur, List<HistoriquePartie> historique);
    Partie nouvellePartie();
    GameResult choisirVerre(int numero);
    Partie getPartieCourante();
    Joueur getJoueur();
    int getScore();
    int getTentativesTotales();
    int getBonnesReponses();
}
