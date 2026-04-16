package com.example.cahierdetexte;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class MatiereDAO {
    private SQLiteHelper dbHelper;

    public MatiereDAO(Context context) {
        dbHelper = new SQLiteHelper(context);
    }

    public boolean ajouterMatiere(String nom, String ue, String professeur, int volumeHoraire) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(SQLiteHelper.COL_MATIERE_NOM, nom);
        values.put(SQLiteHelper.COL_MATIERE_UE, ue);
        values.put(SQLiteHelper.COL_MATIERE_PROF, professeur);
        values.put(SQLiteHelper.COL_MATIERE_VOLUME, volumeHoraire);

        long result = db.insert(SQLiteHelper.TABLE_MATIERE, null, values);
        db.close();
        return result != -1;
    }

    public List<Matiere> recupererMatieres() {
        List<Matiere> liste = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + SQLiteHelper.TABLE_MATIERE, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(SQLiteHelper.COL_MATIERE_ID));
                String nom = cursor.getString(cursor.getColumnIndexOrThrow(SQLiteHelper.COL_MATIERE_NOM));
                String ue = cursor.getString(cursor.getColumnIndexOrThrow(SQLiteHelper.COL_MATIERE_UE));
                String prof = cursor.getString(cursor.getColumnIndexOrThrow(SQLiteHelper.COL_MATIERE_PROF));
                int volume = cursor.getInt(cursor.getColumnIndexOrThrow(SQLiteHelper.COL_MATIERE_VOLUME));

                liste.add(new Matiere(id, nom, ue, prof, volume));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return liste;
    }

    // Récupère le volume horaire total d'une matière
    public int getVolumeTotal(int matiereId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT " + SQLiteHelper.COL_MATIERE_VOLUME + " FROM " + SQLiteHelper.TABLE_MATIERE + " WHERE " + SQLiteHelper.COL_MATIERE_ID + "=?", new String[]{String.valueOf(matiereId)});
        int total = 0;
        if (cursor.moveToFirst()) {
            total = cursor.getInt(0);
        }
        cursor.close();
        db.close();
        return total;
    }

    // Récupère les heures déjà effectuées
    public int getHeuresEffectuees(int matiereId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT IFNULL(SUM(duree),0) FROM seances WHERE matiere_id=?", new String[]{String.valueOf(matiereId)});
        int total = 0;
        if (cursor.moveToFirst()) {
            total = cursor.getInt(0);
        }
        cursor.close();
        db.close();
        return total;
    }

    // Ajoute une séance si le quota d'heures n'est pas dépassé
    public boolean ajouterSeance(int matiereId, String date, String heureDebut, int duree, String contenu) {
        int heuresEffectuees = getHeuresEffectuees(matiereId);
        int volumeTotal = getVolumeTotal(matiereId);

        if (heuresEffectuees + duree > volumeTotal) {
            return false; // On dépasse le quota
        }

        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("matiere_id", matiereId);
        values.put("dateCours", date);
        values.put("heureDebut", heureDebut);
        values.put("duree", duree);
        values.put("contenu", contenu);

        long result = db.insert("seances", null, values);
        db.close();
        return result != -1;
    }

    public List<Matiere> getToutesLesMatieres() {
        return recupererMatieres();
    }

    public List<MatiereCredit> getCreditsHoraires() {
        List<MatiereCredit> liste = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        String query = "SELECT m." + SQLiteHelper.COL_MATIERE_ID + ", m." + SQLiteHelper.COL_MATIERE_NOM + ", m." + SQLiteHelper.COL_MATIERE_VOLUME + ", " +
                "IFNULL(SUM(s.duree), 0) AS heures_effectuees " +
                "FROM " + SQLiteHelper.TABLE_MATIERE + " m LEFT JOIN seances s ON m." + SQLiteHelper.COL_MATIERE_ID + " = s.matiere_id " +
                "GROUP BY m." + SQLiteHelper.COL_MATIERE_ID + ", m." + SQLiteHelper.COL_MATIERE_NOM + ", m." + SQLiteHelper.COL_MATIERE_VOLUME;

        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(SQLiteHelper.COL_MATIERE_ID));
                String nom = cursor.getString(cursor.getColumnIndexOrThrow(SQLiteHelper.COL_MATIERE_NOM));
                int volumeTotal = cursor.getInt(cursor.getColumnIndexOrThrow(SQLiteHelper.COL_MATIERE_VOLUME));
                int heuresEffectuees = cursor.getInt(cursor.getColumnIndexOrThrow("heures_effectuees"));

                liste.add(new MatiereCredit(id, nom, volumeTotal, heuresEffectuees));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return liste;
    }


}
