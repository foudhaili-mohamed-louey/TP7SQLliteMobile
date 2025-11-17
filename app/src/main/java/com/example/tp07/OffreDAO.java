package com.example.tp07;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class OffreDAO {
    private MyDatabaseHelper dbHelper;
    private SQLiteDatabase database;

    public OffreDAO(Context context) {
        dbHelper = new MyDatabaseHelper(context);
    }

    public void open() {
        database = dbHelper.getWritableDatabase();
    }

    public void close() {
        dbHelper.close();
    }

    // Ajouter une offre
    public long ajouterOffre(Offre offre) {
        ContentValues values = new ContentValues();
        values.put(MyDatabaseHelper.KEY_POSTE, offre.getPoste());
        values.put(MyDatabaseHelper.KEY_DESCRIPTION, offre.getDescription());

        return database.insert(MyDatabaseHelper.TABLE_OFFRE, null, values);
    }

    // Afficher toutes les offres
    public List<Offre> afficherOffres() {
        List<Offre> offreList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + MyDatabaseHelper.TABLE_OFFRE;

        Cursor cursor = database.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Offre offre = new Offre();
                offre.setId(cursor.getInt(cursor.getColumnIndexOrThrow(MyDatabaseHelper.KEY_ID)));
                offre.setPoste(cursor.getString(cursor.getColumnIndexOrThrow(MyDatabaseHelper.KEY_POSTE)));
                offre.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(MyDatabaseHelper.KEY_DESCRIPTION)));

                offreList.add(offre);
            } while (cursor.moveToNext());
        }

        cursor.close();
        return offreList;
    }

    // Mettre à jour une offre
    public int modifierOffre(Offre offre) {
        ContentValues values = new ContentValues();
        values.put(MyDatabaseHelper.KEY_POSTE, offre.getPoste());
        values.put(MyDatabaseHelper.KEY_DESCRIPTION, offre.getDescription());

        return database.update(MyDatabaseHelper.TABLE_OFFRE, values,
                MyDatabaseHelper.KEY_ID + " = ?",
                new String[]{String.valueOf(offre.getId())});
    }

    // Supprimer une offre
    public void supprimerOffre(int id) {
        database.delete(MyDatabaseHelper.TABLE_OFFRE,
                MyDatabaseHelper.KEY_ID + " = ?",
                new String[]{String.valueOf(id)});
    }

    // Obtenir une offre par ID
    public Offre getOffre(int id) {
        Cursor cursor = database.query(MyDatabaseHelper.TABLE_OFFRE,
                new String[]{MyDatabaseHelper.KEY_ID, MyDatabaseHelper.KEY_POSTE, MyDatabaseHelper.KEY_DESCRIPTION},
                MyDatabaseHelper.KEY_ID + "=?",
                new String[]{String.valueOf(id)}, null, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            Offre offre = new Offre(
                    cursor.getInt(cursor.getColumnIndexOrThrow(MyDatabaseHelper.KEY_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(MyDatabaseHelper.KEY_POSTE)),
                    cursor.getString(cursor.getColumnIndexOrThrow(MyDatabaseHelper.KEY_DESCRIPTION))
            );
            cursor.close();
            return offre;
        }
        return null;
    }
}
