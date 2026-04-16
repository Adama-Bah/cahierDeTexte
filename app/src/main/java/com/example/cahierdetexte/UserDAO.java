package com.example.cahierdetexte;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class UserDAO {
    private SQLiteHelper dbHelper;

    public UserDAO(Context context) {
        dbHelper = new SQLiteHelper(context);
    }

    // Insere un nouvel utilisateur
    public boolean insertUser(String nom, String prenom, String email, String password) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(SQLiteHelper.COL_NOM, nom);
        values.put(SQLiteHelper.COL_PRENOM, prenom);
        values.put(SQLiteHelper.COL_EMAIL, email);
        values.put(SQLiteHelper.COL_PASSWORD, password);

        long result = db.insert(SQLiteHelper.TABLE_USER, null, values);
        db.close();

        return result != -1;
    }

    // Vérification email et le mot de passe (pour le login)
    public boolean checkLogin(String email, String password) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        String query = "SELECT * FROM " + SQLiteHelper.TABLE_USER +
                " WHERE " + SQLiteHelper.COL_EMAIL + "=? AND " +
                SQLiteHelper.COL_PASSWORD + "=?";
        Cursor cursor = db.rawQuery(query, new String[]{email, password});

        boolean exists = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return exists;
    }
}
