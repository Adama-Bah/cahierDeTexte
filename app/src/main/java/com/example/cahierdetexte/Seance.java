package com.example.cahierdetexte;

public class Seance {
    private int id;
    private int matiereId;
    private String dateCours;
    private String heureDebut;
    private int duree;
    private String contenu;


    public Seance () {

    }
    public Seance(int matiereId, String dateCours, String heureDebut, int duree, String contenu) {
        this.matiereId = matiereId;
        this.dateCours = dateCours;
        this.heureDebut = heureDebut;
        this.duree = duree;
        this.contenu = contenu;
    }

    public int getMatiereId() { return matiereId; }
    public String getDateCours() { return dateCours; }
    public String getHeureDebut() { return heureDebut; }
    public int getDuree() { return duree; }
    public String getContenu() { return contenu; }
}
