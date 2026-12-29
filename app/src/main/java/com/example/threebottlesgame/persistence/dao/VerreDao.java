package com.example.threebottlesgame.persistence.dao;
import com.example.threebottlesgame.model.Verre;
import java.util.List;
public interface VerreDao { List<Verre> verresDePartie(long partieId); }
