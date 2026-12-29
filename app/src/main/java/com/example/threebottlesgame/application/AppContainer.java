package com.example.threebottlesgame.application;
import android.content.Context;
import com.example.threebottlesgame.persistence.sqlite.SharedPreferencesJeuDao;
public final class AppContainer {
    private final SharedPreferencesJeuDao jeuDao;
    public AppContainer(Context context) { jeuDao = new SharedPreferencesJeuDao(context); }
    public SharedPreferencesJeuDao getJeuDao() { return jeuDao; }
}
