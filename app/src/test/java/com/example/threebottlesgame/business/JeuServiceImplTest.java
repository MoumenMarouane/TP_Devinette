package com.example.threebottlesgame.business;

import com.example.threebottlesgame.model.Joueur;
import com.example.threebottlesgame.model.Partie;
import org.junit.Test;
import static org.junit.Assert.*;

public class JeuServiceImplTest {
    @Test public void creeUnNiveauAvecEntreDeuxEtCinqVerresEtTraceSesRotations() {
        JeuServiceImpl service=JeuServiceImpl.getInstance(); service.initialiser(new Joueur(1,"Test",3), null);
        Partie partie=service.nouvellePartie();
        assertEquals(5, partie.getVerres().size()); assertEquals(12, partie.getRotations().size());
        assertNotNull(partie.getVerrePiece());
    }
    @Test public void victoireDebloqueLeNiveauSuivantEtTermineLaPartie() {
        JeuServiceImpl service=JeuServiceImpl.getInstance(); Joueur joueur=new Joueur(1,"Test",1);
        service.initialiser(joueur,null); Partie partie=service.nouvellePartie();
        service.choisirVerre(partie.getVerrePiece().getNumero());
        assertEquals(2,joueur.getNiveauActuel()); assertEquals(Partie.Status.GAGNEE,partie.getStatus());
    }
    @Test public void deuxChoixVidesSontAcceptesSurUnNiveauADeuxTentatives() {
        JeuServiceImpl service=JeuServiceImpl.getInstance(); service.initialiser(new Joueur(1,"Test",2),null);
        Partie partie=service.nouvellePartie(); int piece=partie.getVerrePiece().getNumero();
        int premier=piece==1?2:1; service.choisirVerre(premier);
        assertEquals(Partie.Status.EN_COURS,partie.getStatus());
        int second=piece==4?3:4; service.choisirVerre(second);
        assertEquals(2,partie.getTentatives().size()); assertEquals(Partie.Status.PERDUE,partie.getStatus());
    }
    @Test public void partieEnCoursRefuseUneTentativeApresSaFin() {
        JeuServiceImpl service=JeuServiceImpl.getInstance(); service.initialiser(new Joueur(1,"Test",1),null);
        Partie partie=service.nouvellePartie(); service.choisirVerre(partie.getVerrePiece().getNumero());
        try { service.choisirVerre(1); fail("La partie terminée doit refuser les choix."); }
        catch (IllegalStateException expected) { assertEquals(Partie.Status.GAGNEE,partie.getStatus()); }
    }
}
