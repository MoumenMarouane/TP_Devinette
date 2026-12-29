package com.example.threebottlesgame.presentation.action;

import android.app.Activity;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.threebottlesgame.R;
import com.example.threebottlesgame.data.HistoriquePartie;
import com.example.threebottlesgame.model.GameResult;
import com.example.threebottlesgame.model.Partie;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public final class GameAction {
    public interface Listener { void onChoix(int numero); void onNouvellePartie(); }
    private final Activity activity;
    private Listener listener;
    private TextView score, attempts, correct, message, history, playerLevel;
    private LinearLayout glasses;
    public GameAction(Activity activity) {
        this.activity=activity;
        activity.setContentView(R.layout.activity_game);
        score=activity.findViewById(R.id.scoreValue); attempts=activity.findViewById(R.id.attemptsValue);
        correct=activity.findViewById(R.id.correctValue); message=activity.findViewById(R.id.resultMessage);
        history=activity.findViewById(R.id.historyValue); playerLevel=activity.findViewById(R.id.playerLevelValue);
        glasses=activity.findViewById(R.id.glassesContainer);
    }
    public void bind(Listener listener) {
        this.listener=listener;
        activity.findViewById(R.id.replayButton).setOnClickListener(new View.OnClickListener() { @Override public void onClick(View view) { GameAction.this.listener.onNouvellePartie(); } });
        activity.findViewById(R.id.newGameButton).setOnClickListener(new View.OnClickListener() { @Override public void onClick(View view) { GameAction.this.listener.onNouvellePartie(); } });
    }
    public void afficher(Donnees data) {
        score.setText(String.valueOf(data.score)); attempts.setText(String.valueOf(data.attempts)); correct.setText(String.valueOf(data.correct));
        playerLevel.setText(activity.getString(R.string.player_level, data.name, data.level));
        renderHistory(data.history); renderGlasses(data.partie);
        if (data.result == null) { message.setText(R.string.choose_prompt); message.setTextColor(activity.getColor(R.color.ink)); }
        else if (data.result.isCorrect()) { message.setText(R.string.correct_result); message.setTextColor(activity.getColor(R.color.green)); }
        else { message.setText(activity.getString(R.string.incorrect_result, data.result.getBallBottle())); message.setTextColor(activity.getColor(R.color.red)); }
    }
    private void renderGlasses(Partie partie) {
        glasses.removeAllViews();
        List<com.example.threebottlesgame.model.Verre> verres=new ArrayList<>(partie.getVerres());
        Collections.sort(verres, new java.util.Comparator<com.example.threebottlesgame.model.Verre>() { @Override public int compare(com.example.threebottlesgame.model.Verre a, com.example.threebottlesgame.model.Verre b) { return Integer.compare(a.getPosition(), b.getPosition()); } });
        boolean finished=partie.getStatus()!=Partie.Status.EN_COURS;
        for (final com.example.threebottlesgame.model.Verre verre : verres) {
            FrameLayout slot=new FrameLayout(activity);
            LinearLayout.LayoutParams slotParams=new LinearLayout.LayoutParams(0, dp(178), 1f);
            glasses.addView(slot, slotParams);
            ImageView piece=new ImageView(activity); piece.setImageResource(R.drawable.ball_shape); piece.setContentDescription(activity.getString(R.string.ball_description));
            FrameLayout.LayoutParams pieceParams=new FrameLayout.LayoutParams(dp(30), dp(30), Gravity.BOTTOM|Gravity.CENTER_HORIZONTAL); pieceParams.bottomMargin=dp(8); slot.addView(piece, pieceParams);
            piece.setVisibility(finished && partie.getVerrePiece()==verre ? View.VISIBLE : View.INVISIBLE);
            Button button=new Button(activity); button.setBackgroundResource(R.drawable.bottle_shape); button.setText(String.valueOf(verre.getNumero())); button.setTextColor(activity.getColor(R.color.white)); button.setTextSize(22); button.setStateListAnimator(null); button.setMinHeight(0); button.setMinWidth(0);
            button.setContentDescription(activity.getString(R.string.bottle_description, verre.getNumero()));
            slot.addView(button, new FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, dp(138), Gravity.TOP));
            button.setEnabled(!finished); button.setOnClickListener(new View.OnClickListener() { @Override public void onClick(View view) { listener.onChoix(verre.getNumero()); } });
        }
    }
    private void renderHistory(List<HistoriquePartie> entries) {
        if (entries.isEmpty()) { history.setText(R.string.no_history); return; }
        StringBuilder output=new StringBuilder(); int count=Math.min(entries.size(), 8);
        for (int i=0; i<count; i++) { HistoriquePartie entry=entries.get(i); if(i>0) output.append('\n');
            String date=DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT).format(new Date(entry.getDate()));
            output.append(activity.getString(R.string.history_row, date, entry.getNiveau(), activity.getString(entry.isGagnee()?R.string.history_win:R.string.history_loss), entry.getVerreChoisi(), entry.getVerreCorrect())); }
        history.setText(output.toString());
    }
    private int dp(int value) { return (int)(value*activity.getResources().getDisplayMetrics().density+0.5f); }
    public static final class Donnees {
        final String name; final int level,score,attempts,correct; final Partie partie; final GameResult result; final List<HistoriquePartie> history;
        public Donnees(String name,int level,int score,int attempts,int correct,Partie partie,GameResult result,List<HistoriquePartie> history) { this.name=name;this.level=level;this.score=score;this.attempts=attempts;this.correct=correct;this.partie=partie;this.result=result;this.history=history; }
    }
}
