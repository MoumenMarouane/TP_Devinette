package com.example.threebottlesgame.business;

import com.example.threebottlesgame.data.HistoriquePartie;
import com.example.threebottlesgame.model.GameResult;
import com.example.threebottlesgame.model.Joueur;
import com.example.threebottlesgame.model.Niveau;
import com.example.threebottlesgame.model.Partie;
import com.example.threebottlesgame.model.Rotation;
import com.example.threebottlesgame.model.Tentative;
import com.example.threebottlesgame.model.Verre;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public final class JeuServiceImpl implements JeuService {
    private static volatile JeuServiceImpl instance;
    private final Random hasard = new Random();
    private final List<Niveau> niveaux = new ArrayList<>();
    private Joueur joueur;
    private Partie partie;
    private long idPartie;
    private int score, tentatives, bonnesReponses;

    private JeuServiceImpl() { }
    public static JeuServiceImpl getInstance() {
        if (instance == null) synchronized (JeuServiceImpl.class) { if (instance == null) instance = new JeuServiceImpl(); }
        return instance;
    }
    @Override public synchronized void initialiser(Joueur joueur, List<HistoriquePartie> historique) {
        this.joueur = joueur;
        niveaux.clear();
        niveaux.add(new Niveau(1, 3, 650, 5, 1));
        niveaux.add(new Niveau(2, 4, 500, 8, 2));
        niveaux.add(new Niveau(3, 5, 350, 12, 2));
        score = 0; tentatives = 0; bonnesReponses = 0; idPartie = System.currentTimeMillis();
    }
    @Override public synchronized Partie nouvellePartie() {
        ReglesJeu.verifierJoueur(joueur, niveaux);
        Niveau niveau = niveaux.get(joueur.getNiveauActuel() - 1);
        partie = new Partie(++idPartie, joueur, niveau);
        partie.setStatus(Partie.Status.EN_COURS);
        int piece = hasard.nextInt(niveau.getNbrVerre()) + 1;
        for (int numero=1; numero<=niveau.getNbrVerre(); numero++) {
            Verre verre = new Verre(numero, numero, false);
            partie.ajouterVerre(verre);
            if (numero == piece) partie.setVerrePiece(verre);
        }
        for (int ordre=1; ordre<=niveau.getNbrRotation(); ordre++) {
            List<Verre> verres = partie.getVerres();
            int a=hasard.nextInt(verres.size()), b=hasard.nextInt(verres.size()-1);
            if (b >= a) b++;
            Verre premier=verres.get(a), second=verres.get(b);
            int pos=premier.getPosition(); premier.setPosition(second.getPosition()); second.setPosition(pos);
            partie.ajouterRotation(new Rotation(ordre, premier, second));
        }
        return partie;
    }
    @Override public synchronized GameResult choisirVerre(int numero) {
        ReglesJeu.verifierChoix(partie, numero);
        Verre choisi=partie.getVerre(numero);
        boolean correct=choisi == partie.getVerrePiece();
        Tentative tentative=new Tentative(partie.getTentatives().size()+1, numero, System.currentTimeMillis(), correct);
        tentative.setVerreChoisi(choisi);
        tentative.setCorrecte(correct);
        partie.ajouterTentative(tentative);
        tentatives++;
        if (correct) { score++; bonnesReponses++; }
        if (partie.getTentatives().size() >= partie.getNiveau().getNbrTentative() || correct) {
            partie.terminer(correct ? Partie.Status.GAGNEE : Partie.Status.PERDUE);
            if (correct && joueur.getNiveauActuel() == partie.getNiveau().getNiveau() && joueur.getNiveauActuel() < niveaux.size()) joueur.setNiveauActuel(joueur.getNiveauActuel()+1);
        }
        return new GameResult(correct, numero, partie.getVerrePiece().getNumero());
    }
    @Override public Partie getPartieCourante() { return partie; }
    @Override public Joueur getJoueur() { return joueur; }
    @Override public int getScore() { return score; }
    @Override public int getTentativesTotales() { return tentatives; }
    @Override public int getBonnesReponses() { return bonnesReponses; }

    /** Toutes les règles métier du jeu sont regroupées dans cette classe. */
    private static final class ReglesJeu {
        private static void verifierJoueur(Joueur joueur, List<Niveau> niveaux) {
            if (joueur == null || joueur.getNom() == null || joueur.getNom().trim().isEmpty()) throw new IllegalArgumentException("Joueur invalide.");
            if (niveaux.isEmpty() || joueur.getNiveauActuel() < 1 || joueur.getNiveauActuel() > niveaux.size()) throw new IllegalStateException("Niveau du joueur invalide ou verrouillé.");
            for (Niveau niveau : niveaux) if (niveau.getNiveau() < 1 || niveau.getNbrVerre() < 2 || niveau.getNbrVerre() > 5 || niveau.getSpeed() < 1 || niveau.getNbrRotation() < 0 || niveau.getNbrTentative() < 1 || niveau.getNbrTentative() >= niveau.getNbrVerre()) throw new IllegalStateException("Configuration de niveau invalide.");
        }
        private static void verifierChoix(Partie partie, int numero) {
            if (partie == null || partie.getStatus() != Partie.Status.EN_COURS) throw new IllegalStateException("La partie est terminée ou absente.");
            if (numero < 1 || partie.getVerre(numero) == null) throw new IllegalArgumentException("Numéro de verre invalide.");
            for (Tentative tentative : partie.getTentatives()) if (tentative.getNumeroVerreChoisi() == numero) throw new IllegalArgumentException("Ce verre a déjà été choisi.");
            if (partie.getTentatives().size() >= partie.getNiveau().getNbrTentative()) throw new IllegalStateException("Nombre de tentatives épuisé.");
            if (partie.getVerrePiece() == null || !partie.getVerres().contains(partie.getVerrePiece())) throw new IllegalStateException("Verre de la pièce invalide.");
            for (Rotation rotation : partie.getRotations()) if (rotation.getPremierVerre() == rotation.getSecondVerre() || !partie.getVerres().contains(rotation.getPremierVerre()) || !partie.getVerres().contains(rotation.getSecondVerre())) throw new IllegalStateException("Rotation invalide.");
        }
    }
}
