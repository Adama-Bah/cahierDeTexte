package com.example.cahierdetexte;

public class MatiereCredit {
    private int id;
    private String nom;
    private int volumeTotal;
    private int heuresEffectuees;

    public MatiereCredit() {

    }

    public MatiereCredit(int id, String nom, int volumeTotal, int heuresEffectuees) {
        this.id = id;
        this.nom = nom;
        this.volumeTotal = volumeTotal;
        this.heuresEffectuees = heuresEffectuees;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public int getVolumeTotal() {
        return volumeTotal;
    }

    public int getHeuresEffectuees() {
        return heuresEffectuees;
    }

    public int getHeuresRestantes() {
        int restantes = volumeTotal - heuresEffectuees;
        return restantes > 0 ? restantes : 0;
    }
}
