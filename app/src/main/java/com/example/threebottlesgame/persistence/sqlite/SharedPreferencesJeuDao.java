package com.example.threebottlesgame.persistence.sqlite;

import android.content.Context;
import com.example.threebottlesgame.data.HistoriquePartie;
import com.example.threebottlesgame.data.JeuRepository;
import com.example.threebottlesgame.model.Joueur;
import com.example.threebottlesgame.model.Partie;
import com.example.threebottlesgame.persistence.dao.JeuDao;
import com.example.threebottlesgame.model.Niveau;
import com.example.threebottlesgame.model.Rotation;
import com.example.threebottlesgame.model.Tentative;
import com.example.threebottlesgame.model.Verre;
import java.util.Collections;
import java.util.List;

/** Adaptateur local compatible avec le format SharedPreferences historique. */
public final class SharedPreferencesJeuDao implements JeuDao {
    private final JeuRepository repository;
    public SharedPreferencesJeuDao(Context context) { repository = new com.example.threebottlesgame.data.SharedPreferencesJeuRepository(context); }
    @Override public Joueur charger() { return repository.chargerJoueur(); }
    @Override public void sauvegarder(Joueur joueur) { repository.sauvegarderJoueur(joueur); }
    @Override public void sauvegarder(Partie partie) { repository.sauvegarderPartie(partie); }
    @Override public List<HistoriquePartie> historique() { return repository.chargerHistorique(); }
    @Override public List<Niveau> niveaux() { return Collections.emptyList(); }
    @Override public List<Verre> verresDePartie(long partieId) { return Collections.emptyList(); }
    @Override public List<Rotation> rotationsDePartie(long partieId) { return Collections.emptyList(); }
    @Override public List<Tentative> tentativesDePartie(long partieId) { return Collections.emptyList(); }
}
