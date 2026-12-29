package com.example.threebottlesgame.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Random;

/** Règles métier et agrégat d'une partie en mémoire. */
public final class GameModel {
    private final Random random;
    private final Joueur joueur;
    private final List<Niveau> niveaux;
    private Partie partie;
    private int score;
    private int tentatives;
    private int bonnesReponses;
    private long lastPartieId;

    public GameModel() { this(new Random()); }

    public GameModel(Random random) {
        this(random, new Joueur(1, "Joueur", 1));
    }

    public GameModel(Random random, Joueur joueur) {
        this.random = Objects.requireNonNull(random, "random");
        this.joueur = Objects.requireNonNull(joueur, "joueur");
        niveaux = new ArrayList<>();
        niveaux.add(new Niveau(1, 3, 650, 5, 1));
        niveaux.add(new Niveau(2, 4, 500, 8, 1));
        niveaux.add(new Niveau(3, 5, 350, 12, 1));
        startNewGame();
    }

    public void startNewGame() {
        score = 0;
        tentatives = 0;
        bonnesReponses = 0;
        int index = Math.min(joueur.getNiveauActuel() - 1, niveaux.size() - 1);
        Niveau niveau = niveaux.get(index);
        lastPartieId = Math.max(System.currentTimeMillis(), lastPartieId + 1);
        partie = new Partie(lastPartieId, joueur, niveau);
        int piece = random.nextInt(niveau.getNbrVerre()) + 1;
        for (int numero = 1; numero <= niveau.getNbrVerre(); numero++) {
            partie.ajouterVerre(new Verre(numero, numero, numero == piece));
        }
        melanger();
    }

    /** Crée un nouvel essai du même niveau, avec un seul choix accepté. */
    public void replay() { startNewGame(); }

    public GameResult chooseBottle(int numeroVerre) {
        if (partie.getStatus() != Partie.Status.EN_COURS) return null;
        Verre choisi = partie.getVerre(numeroVerre);
        if (choisi == null) throw new IllegalArgumentException("Numéro de verre invalide.");
        boolean correct = choisi.isCachePiece();
        Tentative tentative = new Tentative(partie.getTentatives().size() + 1, numeroVerre,
                System.currentTimeMillis(), correct);
        partie.ajouterTentative(tentative);
        partie.terminer(correct ? Partie.Status.GAGNEE : Partie.Status.PERDUE);
        tentatives++;
        if (correct) {
            score++;
            bonnesReponses++;
            joueur.debloquerNiveauSuivant(niveaux.size());
        }
        return new GameResult(correct, numeroVerre, partie.getVerreAvecPiece().getNumero());
    }

    private void melanger() {
        List<Verre> verres = partie.getVerres();
        Niveau niveau = partie.getNiveau();
        for (int ordre = 1; ordre <= niveau.getNbrRotation(); ordre++) {
            int a = random.nextInt(verres.size());
            int b = random.nextInt(verres.size() - 1);
            if (b >= a) b++;
            Verre premier = verres.get(a);
            Verre second = verres.get(b);
            int position = premier.getPosition();
            premier.setPosition(second.getPosition());
            second.setPosition(position);
            partie.ajouterRotation(new Rotation(ordre, premier, second));
        }
    }

    public int getScore() { return score; }
    public int getAttempts() { return tentatives; }
    public int getCorrectAnswers() { return bonnesReponses; }
    public int getBallBottle() { return partie.getVerreAvecPiece().getNumero(); }
    public GameState getState() { return partie.getStatus() == Partie.Status.EN_COURS ? GameState.READY : GameState.RESULT; }
    public GameResult getLastResult() {
        if (partie.getTentatives().isEmpty()) return null;
        Tentative t = partie.getTentatives().get(partie.getTentatives().size() - 1);
        return new GameResult(t.isCorrecte(), t.getNumeroVerreChoisi(), partie.getVerreAvecPiece().getNumero());
    }
    public int getBottleCount() { return partie.getNiveau().getNbrVerre(); }
    public List<Integer> getBottleNumbersByPosition() {
        List<Verre> verres = new ArrayList<>(partie.getVerres());
        Collections.sort(verres, (a, b) -> Integer.compare(a.getPosition(), b.getPosition()));
        List<Integer> result = new ArrayList<>();
        for (Verre verre : verres) result.add(verre.getNumero());
        return result;
    }
    public Joueur getJoueur() { return joueur; }
    public Partie getPartie() { return partie; }
}
