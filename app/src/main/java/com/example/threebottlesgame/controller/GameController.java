package com.example.threebottlesgame.controller;

import com.example.threebottlesgame.data.HistoriquePartie;
import com.example.threebottlesgame.data.JeuRepository;
import com.example.threebottlesgame.model.GameModel;
import com.example.threebottlesgame.model.GameResult;
import com.example.threebottlesgame.model.GameState;

import java.util.Objects;

/** Coordinates user actions, model operations, and view rendering. */
public final class GameController {
    private final GameModel model;
    private final GameView view;
    private final JeuRepository repository;

    public GameController(GameModel model, GameView view, JeuRepository repository) {
        this.model = Objects.requireNonNull(model, "model");
        this.view = Objects.requireNonNull(view, "view");
        this.repository = Objects.requireNonNull(repository, "repository");
    }

    public void onBottleSelected(int bottleNumber) {
        GameResult result = model.chooseBottle(bottleNumber);
        if (result != null) {
            repository.sauvegarderPartie(model.getPartie());
            render(result);
        }
    }

    public void onReplayRequested() {
        model.replay();
        render(null);
    }

    public void onNewGameRequested() {
        model.startNewGame();
        render(null);
    }

    public void showCurrentGame() {
        render(model.getLastResult());
    }

    private void render(GameResult result) {
        view.showGame(new GameSnapshot(
                model.getScore(),
                model.getAttempts(),
                model.getCorrectAnswers(),
                model.getState(),
                result,
                model.getBottleNumbersByPosition(),
                model.getBottleCount(),
                repository.chargerHistorique(),
                model.getJoueur().getNom(),
                model.getJoueur().getNiveauActuel()));
    }

    /** Read-only data the view needs to render the game. */
    public interface GameView {
        void showGame(GameSnapshot snapshot);
    }

    public static final class GameSnapshot {
        private final int score;
        private final int attempts;
        private final int correctAnswers;
        private final GameState state;
        private final GameResult result;
        private final java.util.List<Integer> bottleNumbers;
        private final int bottleCount;
        private final java.util.List<HistoriquePartie> history;
        private final String playerName;
        private final int currentLevel;

        private GameSnapshot(int score, int attempts, int correctAnswers, GameState state, GameResult result,
                             java.util.List<Integer> bottleNumbers, int bottleCount,
                             java.util.List<HistoriquePartie> history, String playerName, int currentLevel) {
            this.score = score;
            this.attempts = attempts;
            this.correctAnswers = correctAnswers;
            this.state = state;
            this.result = result;
            this.bottleNumbers = bottleNumbers;
            this.bottleCount = bottleCount;
            this.history = history;
            this.playerName = playerName;
            this.currentLevel = currentLevel;
        }

        public int getScore() { return score; }
        public int getAttempts() { return attempts; }
        public int getCorrectAnswers() { return correctAnswers; }
        public GameState getState() { return state; }
        public GameResult getResult() { return result; }
        public java.util.List<Integer> getBottleNumbers() { return bottleNumbers; }
        public int getBottleCount() { return bottleCount; }
        public java.util.List<HistoriquePartie> getHistory() { return history; }
        public String getPlayerName() { return playerName; }
        public int getCurrentLevel() { return currentLevel; }
    }
}
