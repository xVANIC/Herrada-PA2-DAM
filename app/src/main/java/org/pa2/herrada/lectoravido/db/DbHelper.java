package org.pa2.herrada.lectoravido.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DbHelper extends SQLiteOpenHelper {

    private static final int DATABASE_VERSION = 1;
    private static final String DATABASE_NOMBRE = "libreria.db";
    public static final String TABLA_LIBROS = "t_libros";

    public DbHelper(Context context) {
        super(context, DATABASE_NOMBRE, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLA_LIBROS + "(" +
                "isbn TEXT PRIMARY KEY," +
                "titulo TEXT NOT NULL," +
                "autor TEXT NOT NULL," +
                "editorial TEXT," +
                "anio_publicacion INTEGER," +
                "genero TEXT," +
                "stock INTEGER NOT NULL," +
                "precio REAL NOT NULL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_LIBROS);
        onCreate(db);
    }
}