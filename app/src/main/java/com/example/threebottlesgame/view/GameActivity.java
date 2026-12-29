package com.example.threebottlesgame.view;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.threebottlesgame.R;
import com.example.threebottlesgame.controller.GameController;
import com.example.threebottlesgame.data.HistoriquePartie;
import com.example.threebottlesgame.data.JeuRepository;
import com.example.threebottlesgame.data.SharedPreferencesJeuRepository;
import com.example.threebottlesgame.model.GameModel;

import java.text.DateFormat;
import java.util.Date;

/** Vue Android: affiche les données du contrôleur et transmet les actions. */
public final class GameActivity extends Activity implements GameController.GameView {
    private TextView scoreValue, attemptsValue, correctValue, resultMessage, historyValue, playerLevelValue;
    private LinearLayout glassesContainer;
    private GameController controller;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);
        scoreValue = findViewById(R.id.scoreValue);
        attemptsValue = findViewById(R.id.attemptsValue);
        correctValue = findViewById(R.id.correctValue);
        resultMessage = findViewById(R.id.resultMessage);
        historyValue = findViewById(R.id.historyValue);
        playerLevelValue = findViewById(R.id.playerLevelValue);
        glassesContainer = findViewById(R.id.glassesContainer);
        JeuRepository repository = new SharedPreferencesJeuRepository(this);
        repository.sauvegarderJoueur(repository.chargerJoueur());
        controller = new GameController(new GameModel(new java.util.Random(), repository.chargerJoueur()), this, repository);
        findViewById(R.id.replayButton).setOnClickListener(v -> controller.onReplayRequested());
        findViewById(R.id.newGameButton).setOnClickListener(v -> controller.onNewGameRequested());
        controller.showCurrentGame();
    }

    @Override public void showGame(GameController.GameSnapshot snapshot) {
        scoreValue.setText(String.valueOf(snapshot.getScore()));
        attemptsValue.setText(String.valueOf(snapshot.getAttempts()));
        correctValue.setText(String.valueOf(snapshot.getCorrectAnswers()));
        playerLevelValue.setText(getString(R.string.player_level, snapshot.getPlayerName(), snapshot.getCurrentLevel()));
        renderHistory(snapshot);
        renderGlasses(snapshot);
        if (snapshot.getResult() == null) {
            resultMessage.setText(R.string.choose_prompt);
            resultMessage.setTextColor(getColor(R.color.ink));
        } else if (snapshot.getResult().isCorrect()) {
            resultMessage.setText(R.string.correct_result);
            resultMessage.setTextColor(getColor(R.color.green));
        } else {
            resultMessage.setText(getString(R.string.incorrect_result, snapshot.getResult().getBallBottle()));
            resultMessage.setTextColor(getColor(R.color.red));
        }
    }

    private void renderGlasses(GameController.GameSnapshot snapshot) {
        glassesContainer.removeAllViews();
        int count = snapshot.getBottleCount();
        boolean finished = snapshot.getResult() != null;
        for (int i = 0; i < count; i++) {
            final int glassNumber = snapshot.getBottleNumbers().get(i);
            FrameLayout slot = new FrameLayout(this);
            LinearLayout.LayoutParams slotParams = new LinearLayout.LayoutParams(0, dp(178), 1f);
            if (i > 0) slotParams.leftMargin = dp(6);
            glassesContainer.addView(slot, slotParams);

            ImageView piece = new ImageView(this);
            piece.setImageResource(R.drawable.ball_shape);
            piece.setContentDescription(getString(R.string.ball_description));
            FrameLayout.LayoutParams pieceParams = new FrameLayout.LayoutParams(dp(30), dp(30), Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL);
            pieceParams.bottomMargin = dp(8);
            slot.addView(piece, pieceParams);
            piece.setVisibility(finished && snapshot.getResult().getBallBottle() == glassNumber ? View.VISIBLE : View.INVISIBLE);

            Button button = new Button(this);
            button.setBackgroundResource(R.drawable.bottle_shape);
            button.setText(String.valueOf(glassNumber));
            button.setTextColor(getColor(R.color.white));
            button.setTextSize(22);
            button.setStateListAnimator(null);
            button.setMinHeight(0);
            button.setMinWidth(0);
            button.setContentDescription(getString(R.string.bottle_description, glassNumber));
            FrameLayout.LayoutParams buttonParams = new FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, dp(138), Gravity.TOP);
            slot.addView(button, buttonParams);
            button.setEnabled(!finished);
            button.setOnClickListener(v -> controller.onBottleSelected(glassNumber));
        }
    }

    private void renderHistory(GameController.GameSnapshot snapshot) {
        if (snapshot.getHistory().isEmpty()) {
            historyValue.setText(R.string.no_history);
            return;
        }
        StringBuilder text = new StringBuilder();
        int shown = Math.min(8, snapshot.getHistory().size());
        for (int i = 0; i < shown; i++) {
            HistoriquePartie entry = snapshot.getHistory().get(i);
            if (i > 0) text.append('\n');
            String date = DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT)
                    .format(new Date(entry.getDate()));
            String outcome = getString(entry.isGagnee() ? R.string.history_win : R.string.history_loss);
            text.append(getString(R.string.history_row, date, entry.getNiveau(), outcome,
                    entry.getVerreChoisi(), entry.getVerreCorrect()));
        }
        historyValue.setText(text.toString());
    }

    private int dp(int value) { return (int) (value * getResources().getDisplayMetrics().density + 0.5f); }
}
