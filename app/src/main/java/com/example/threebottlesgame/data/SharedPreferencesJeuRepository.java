package com.example.threebottlesgame.data;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.threebottlesgame.model.Joueur;
import com.example.threebottlesgame.model.Partie;
import com.example.threebottlesgame.model.Rotation;
import com.example.threebottlesgame.model.Tentative;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Stockage local durable du profil et des résumés de parties. */
public final class SharedPreferencesJeuRepository implements JeuRepository {
    private static final String PREFS = "jeu_des_verres";
    private static final String HISTORY = "historique_parties";
    private final SharedPreferences preferences;

    public SharedPreferencesJeuRepository(Context context) {
        preferences = context.getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    @Override public Joueur chargerJoueur() {
        int id = preferences.getInt("joueur_id", 1);
        String nom = preferences.getString("joueur_nom", "Joueur");
        int niveau = preferences.getInt("niveau_actuel", 1);
        return new Joueur(id, nom, niveau);
    }

    @Override public void sauvegarderJoueur(Joueur joueur) {
        preferences.edit().putInt("joueur_id", joueur.getId())
                .putString("joueur_nom", joueur.getNom())
                .putInt("niveau_actuel", joueur.getNiveauActuel()).apply();
    }

    @Override public void sauvegarderPartie(Partie partie) {
        if (partie.getTentatives().isEmpty() || partie.getStatus() == Partie.Status.EN_COURS) return;
        try {
            JSONArray history = readHistory();
            for (int i = 0; i < history.length(); i++) {
                if (history.getJSONObject(i).optLong("id") == partie.getId()) {
                    sauvegarderJoueur(partie.getJoueur());
                    return;
                }
            }
            Tentative tentative = partie.getTentatives().get(partie.getTentatives().size() - 1);
            JSONObject row = new JSONObject();
            row.put("id", partie.getId());
            row.put("date", partie.getDateDebut());
            row.put("niveau", partie.getNiveau().getNiveau());
            row.put("verres", partie.getNiveau().getNbrVerre());
            row.put("choisi", tentative.getNumeroVerreChoisi());
            row.put("correct", partie.getVerreAvecPiece().getNumero());
            row.put("gagnee", partie.getStatus() == Partie.Status.GAGNEE);
            JSONArray rotations = new JSONArray();
            for (Rotation rotation : partie.getRotations()) {
                JSONObject recordedRotation = new JSONObject();
                recordedRotation.put("ordre", rotation.getOrder());
                recordedRotation.put("verre_a", rotation.getPremierVerre().getNumero());
                recordedRotation.put("verre_b", rotation.getSecondVerre().getNumero());
                rotations.put(recordedRotation);
            }
            row.put("rotations", rotations);
            JSONArray attempts = new JSONArray();
            for (Tentative recordedAttempt : partie.getTentatives()) {
                JSONObject recorded = new JSONObject();
                recorded.put("numero", recordedAttempt.getNumero());
                recorded.put("verre", recordedAttempt.getNumeroVerreChoisi());
                recorded.put("date", recordedAttempt.getDate());
                recorded.put("correcte", recordedAttempt.isCorrecte());
                attempts.put(recorded);
            }
            row.put("tentatives", attempts);
            history.put(row);
            preferences.edit().putString(HISTORY, history.toString()).apply();
            sauvegarderJoueur(partie.getJoueur());
        } catch (JSONException e) {
            throw new IllegalStateException("Impossible d'enregistrer l'historique de la partie.", e);
        }
    }

    @Override public List<HistoriquePartie> chargerHistorique() {
        List<HistoriquePartie> result = new ArrayList<>();
        JSONArray history = readHistory();
        for (int i = history.length() - 1; i >= 0; i--) {
            JSONObject row = history.optJSONObject(i);
            if (row == null) continue;
            result.add(new HistoriquePartie(row.optLong("id"), row.optLong("date"),
                    row.optInt("niveau", 1), row.optInt("verres", 3),
                    row.optInt("choisi", 1), row.optInt("correct", 1), row.optBoolean("gagnee")));
        }
        return Collections.unmodifiableList(result);
    }

    private JSONArray readHistory() {
        String json = preferences.getString(HISTORY, "[]");
        try { return new JSONArray(json); }
        catch (JSONException ignored) { return new JSONArray(); }
    }
}
