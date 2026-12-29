package com.example.threebottlesgame.persistence.dao;
import com.example.threebottlesgame.model.Rotation;
import java.util.List;
public interface RotationDao { List<Rotation> rotationsDePartie(long partieId); }
