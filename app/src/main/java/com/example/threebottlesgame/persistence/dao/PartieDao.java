package com.example.threebottlesgame.persistence.dao;
import com.example.threebottlesgame.data.HistoriquePartie;
import com.example.threebottlesgame.model.Partie;
import java.util.List;
public interface PartieDao { void sauvegarder(Partie partie); List<HistoriquePartie> historique(); }
