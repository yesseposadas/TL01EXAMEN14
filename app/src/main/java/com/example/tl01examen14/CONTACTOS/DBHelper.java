package com.example.tl01examen14.CONTACTOS;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "contacts.db";
    private static final int DB_VERSION = 1;

    public static final String TABLE = "contactos";
    public static final String COL_ID = "id";
    public static final String COL_PAIS = "pais";
    public static final String COL_NOMBRE = "nombre";
    public static final String COL_TELEFONO = "telefono";
    public static final String COL_NOTA = "nota";
    public static final String COL_IMAGEN = "imagenUri";

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE " + TABLE + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_PAIS + " TEXT, " +
                COL_NOMBRE + " TEXT, " +
                COL_TELEFONO + " TEXT, " +
                COL_NOTA + " TEXT, " +
                COL_IMAGEN + " TEXT)";
        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    public long insertContacto(Contacto c) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_PAIS, String.valueOf(c.getClass()));
        cv.put(COL_NOMBRE, c.getClass().getModifiers());
        cv.put(COL_TELEFONO, c.getTelefono());
        cv.put(COL_NOTA, c.getNota());
        cv.put(COL_IMAGEN, c.getImagenUri());
        long id = db.insert(TABLE, null, cv);
        db.close();
        return id;
    }

    public int updateContacto(Contacto c) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_PAIS, c.getPais());
        cv.put(COL_NOMBRE, c.getNombre());
        cv.put(COL_TELEFONO, c.getTelefono());
        cv.put(COL_NOTA, c.getNota());
        cv.put(COL_IMAGEN, c.getImagenUri());
        int rows = db.update(TABLE, cv, COL_ID + "=?", new String[]{String.valueOf(c.getId())});
        db.close();
        return rows;
    }

    public int deleteContacto(int id) {
        SQLiteDatabase db = getWritableDatabase();
        int rows = db.delete(TABLE, COL_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }

    public List<Contacto> getAllContactos() {
        List<Contacto> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TABLE + " ORDER BY " + COL_NOMBRE + " ASC", null);
        if (c.moveToFirst()) {
            do {
                Contacto co = new Contacto(
                        c.getInt(c.getColumnIndexOrThrow(COL_ID)),
                        c.getString(c.getColumnIndexOrThrow(COL_PAIS)),
                        c.getString(c.getColumnIndexOrThrow(COL_NOMBRE)),
                        c.getString(c.getColumnIndexOrThrow(COL_TELEFONO)),
                        c.getString(c.getColumnIndexOrThrow(COL_NOTA)),
                        c.getString(c.getColumnIndexOrThrow(COL_IMAGEN))
                );
                list.add(co);
            } while (c.moveToNext());
        }
        c.close();
        db.close();
        return list;
    }

    public Contacto getContactoById(int id) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TABLE + " WHERE " + COL_ID + "=?", new String[]{String.valueOf(id)});
        Contacto co = null;
        if (c.moveToFirst()) {
            co = new Contacto(c.getInt(c.getColumnIndexOrThrow(COL_ID)), c.getString(c.getColumnIndexOrThrow(COL_PAIS)), c.getString(c.getColumnIndexOrThrow(COL_NOMBRE)), c.getString(c.getColumnIndexOrThrow(COL_TELEFONO)), c.getString(c.getColumnIndexOrThrow(COL_NOTA)), c.getString(c.getColumnIndexOrThrow(COL_IMAGEN)));
            c.close();
        } else {
            c.close();
        }
        db.close();
        return co;
    }
}
