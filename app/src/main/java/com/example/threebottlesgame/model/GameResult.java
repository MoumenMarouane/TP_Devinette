package com.example.threebottlesgame.model;

/** Immutable outcome returned after one accepted bottle choice. */
public final class GameResult {
    private final boolean correct;
    private final int chosenBottle;
    private final int ballBottle;

    public GameResult(boolean correct, int chosenBottle, int ballBottle) {
        this.correct = correct;
        this.chosenBottle = chosenBottle;
        this.ballBottle = ballBottle;
    }

    public boolean isCorrect() {
        return correct;
    }

    public int getChosenBottle() {
        return chosenBottle;
    }

    public int getBallBottle() {
        return ballBottle;
    }
}
