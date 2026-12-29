package com.example.threebottlesgame.application;

import android.app.Application;
import com.example.threebottlesgame.business.JeuService;
import com.example.threebottlesgame.business.JeuServiceImpl;
import com.example.threebottlesgame.model.Joueur;
import com.example.threebottlesgame.persistence.sqlite.SharedPreferencesJeuDao;

public final class DevinerApplication extends Application {
    private JeuService jeuService;
    private SharedPreferencesJeuDao jeuDao;
    @Override public void onCreate() {
        super.onCreate();
        jeuDao = new AppContainer(this).getJeuDao();
        JeuServiceImpl implementation = JeuServiceImpl.getInstance();
        implementation.initialiser(jeuDao.charger(), jeuDao.historique());
        jeuService = implementation;
    }
    public JeuService getJeuService() { return jeuService; }
    public SharedPreferencesJeuDao getJeuDao() { return jeuDao; }
    public void sauvegarderJoueur(Joueur joueur) { jeuDao.sauvegarder(joueur); }
}
