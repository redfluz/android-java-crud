package com.youtube.crudyoutube.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.youtube.crudyoutube.model.DataModel;

import java.util.ArrayList;
import java.util.List;

/**
 * Local SQLite database for the CRUD example. No server or network is used.
 */
public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "crud.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_PERSON = "person";
    private static final String COLUMN_ID = "person_id";
    private static final String COLUMN_NAME = "name";
    private static final String COLUMN_AGE = "age";

    public DatabaseHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(@NonNull SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_PERSON + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_NAME + " TEXT NOT NULL, " +
                COLUMN_AGE + " INTEGER NOT NULL)");
    }

    @Override
    public void onUpgrade(@NonNull SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PERSON);
        onCreate(db);
    }

    /** Insert a new person and return the new row id (or -1 on failure). */
    public long createPerson(@NonNull String name, int age) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, name);
        values.put(COLUMN_AGE, age);
        return getWritableDatabase().insert(TABLE_PERSON, null, values);
    }

    /** Read every person, ordered by id. */
    @NonNull
    public List<DataModel> readPersons() {
        List<DataModel> persons = new ArrayList<>();
        String[] columns = {COLUMN_ID, COLUMN_NAME, COLUMN_AGE};
        try (Cursor cursor = getReadableDatabase().query(
                TABLE_PERSON, columns, null, null, null, null, COLUMN_ID + " ASC")) {
            int idIndex = cursor.getColumnIndexOrThrow(COLUMN_ID);
            int nameIndex = cursor.getColumnIndexOrThrow(COLUMN_NAME);
            int ageIndex = cursor.getColumnIndexOrThrow(COLUMN_AGE);
            while (cursor.moveToNext()) {
                DataModel person = new DataModel();
                person.setPersonId(cursor.getInt(idIndex));
                person.setName(cursor.getString(nameIndex));
                person.setAge(cursor.getInt(ageIndex));
                persons.add(person);
            }
        }
        return persons;
    }

    /** Update one person and return how many rows changed. */
    public int updatePerson(int personId, @NonNull String name, int age) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, name);
        values.put(COLUMN_AGE, age);
        return getWritableDatabase().update(
                TABLE_PERSON,
                values,
                COLUMN_ID + " = ?",
                new String[]{String.valueOf(personId)});
    }

    /** Delete one person and return how many rows were removed. */
    public int deletePerson(int personId) {
        return getWritableDatabase().delete(
                TABLE_PERSON,
                COLUMN_ID + " = ?",
                new String[]{String.valueOf(personId)});
    }
}
