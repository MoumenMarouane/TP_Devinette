package com.example.threebottlesgame.persistence.dao;
import com.example.threebottlesgame.model.Tentative;
import java.util.List;
public interface TentativeDao { List<Tentative> tentativesDePartie(long partieId); }
