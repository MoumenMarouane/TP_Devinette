package com.example.threebottlesgame.business;
import com.example.threebottlesgame.data.HistoriquePartie;
import com.example.threebottlesgame.model.Partie;
import com.example.threebottlesgame.persistence.dao.PartieDao;
import java.util.List;
public final class HistoriqueServiceImpl implements HistoriqueService {
    private final PartieDao dao;
    private Partie partie;
    public HistoriqueServiceImpl(PartieDao dao) { this.dao=dao; }
    public void definirPartie(Partie partie) { this.partie=partie; }
    @Override public List<HistoriquePartie> charger() { return dao.historique(); }
    @Override public void enregistrer() { if (partie != null) dao.sauvegarder(partie); }
}
