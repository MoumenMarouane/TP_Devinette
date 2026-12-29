package com.example.threebottlesgame.presentation.activity;

import android.app.Activity;
import android.os.Bundle;
import com.example.threebottlesgame.application.DevinerApplication;
import com.example.threebottlesgame.business.JeuService;
import com.example.threebottlesgame.data.HistoriquePartie;
import com.example.threebottlesgame.model.GameResult;
import com.example.threebottlesgame.model.Partie;
import com.example.threebottlesgame.presentation.action.GameAction;
import java.util.List;

public final class GameActivity extends Activity {
    private JeuService service;
    private GameAction action;
    private DevinerApplication application;
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        application=(DevinerApplication)getApplication();
        service=application.getJeuService();
        action=new GameAction(this);
        action.bind(new GameAction.Listener() {
            @Override public void onChoix(int numero) { choisir(numero); }
            @Override public void onNouvellePartie() { service.nouvellePartie(); afficher(null); }
        });
        service.nouvellePartie();
        afficher(null);
    }
    private void choisir(int numero) {
        try {
            GameResult result=service.choisirVerre(numero);
            Partie partie=service.getPartieCourante();
            if (partie.getStatus() != Partie.Status.EN_COURS) application.getJeuDao().sauvegarder(partie);
            application.sauvegarderJoueur(service.getJoueur());
            afficher(result);
        } catch (IllegalArgumentException | IllegalStateException exception) { afficher(null); }
    }
    private void afficher(GameResult result) {
        Partie partie=service.getPartieCourante();
        List<HistoriquePartie> historique=application.getJeuDao().historique();
        action.afficher(new GameAction.Donnees(service.getJoueur().getNom(), service.getJoueur().getNiveauActuel(),
                service.getScore(), service.getTentativesTotales(), service.getBonnesReponses(), partie,
                result, historique));
    }
}
