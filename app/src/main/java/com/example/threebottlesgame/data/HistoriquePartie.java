package com.example.threebottlesgame.data;

/** Résumé persistant d'une partie terminée. */
public final class HistoriquePartie {
    private final long id, date;
    private final int niveau, nombreVerres, verreChoisi, verreCorrect;
    private final boolean gagnee;

    public HistoriquePartie(long id, long date, int niveau, int nombreVerres,
                            int verreChoisi, int verreCorrect, boolean gagnee) {
        this.id=id; this.date=date; this.niveau=niveau; this.nombreVerres=nombreVerres;
        this.verreChoisi=verreChoisi; this.verreCorrect=verreCorrect; this.gagnee=gagnee;
    }
    public long getId() { return id; }
    public long getDate() { return date; }
    public int getNiveau() { return niveau; }
    public int getNombreVerres() { return nombreVerres; }
    public int getVerreChoisi() { return verreChoisi; }
    public int getVerreCorrect() { return verreCorrect; }
    public boolean isGagnee() { return gagnee; }
}
