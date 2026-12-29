package com.example.threebottlesgame.business;
import com.example.threebottlesgame.data.HistoriquePartie;
import java.util.List;
public interface HistoriqueService { List<HistoriquePartie> charger(); void enregistrer(); }
