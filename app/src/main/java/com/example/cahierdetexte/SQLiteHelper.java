package com.example.cahierdetexte;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class SQLiteHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "CahierTexte.db";
    public static final int DATABASE_VERSION = 8;

    public static final String TABLE_USER = "users";
    public static final String COL_ID = "id";
    public static final String COL_NOM = "nom";
    public static final String COL_PRENOM = "prenom";
    public static final String COL_EMAIL = "email";
    public static final String COL_PASSWORD = "password";

    //Tables matières
    public static final String TABLE_MATIERE = "matieres";
    public static final String COL_MATIERE_ID = "id";
    public static final String COL_MATIERE_NOM = "nom";
    public static final String COL_MATIERE_UE = "ue";
    public static final String COL_MATIERE_PROF = "professeur";
    public static final String COL_MATIERE_VOLUME = "volume_horaire";

    public SQLiteHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_USER + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NOM + " TEXT, " +
                COL_PRENOM + " TEXT, " +
                COL_EMAIL + " TEXT UNIQUE, " +
                COL_PASSWORD + " TEXT)";

        String createMatiereTable = "CREATE TABLE " + TABLE_MATIERE + " (" +
                COL_MATIERE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_MATIERE_NOM + " TEXT NOT NULL, " +
                COL_MATIERE_UE + " TEXT, " +
                COL_MATIERE_PROF + " TEXT, " +
                COL_MATIERE_VOLUME + " INTEGER)";

        db.execSQL(createTable);
        db.execSQL(createMatiereTable);

        db.execSQL("CREATE TABLE seances (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "matiere_id INTEGER, " +
                "dateCours TEXT, " +
                "heureDebut TEXT, " +
                "duree INTEGER, " +
                "contenu TEXT, " +
                "FOREIGN KEY(matiere_id) REFERENCES matieres(id))");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USER);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MATIERE);
        db.execSQL("DROP TABLE IF EXISTS seances");
        onCreate(db);
    }



}
