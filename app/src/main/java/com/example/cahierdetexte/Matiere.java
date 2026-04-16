package com.example.cahierdetexte;

public class Matiere {

    private int id;
    private String nom;
    private String ue;
    private String professeur;
    private int volumeHoraire;

    public Matiere () {

    }
    public Matiere(int id, String nom, String ue, String professeur, int volumeHoraire) {
        this.id = id;
        this.nom = nom;
        this.ue = ue;
        this.professeur = professeur;
        this.volumeHoraire = volumeHoraire;
    }

    public int getId() {
        return id;
    }
    public String getNom() {
        return nom;
    }

    public String getUe() {
        return ue;
    }

    public String getProfesseur() {
        return professeur;
    }

    public int getVolumeHoraire() {
        return volumeHoraire;
    }
}
