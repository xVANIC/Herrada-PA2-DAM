package org.pa2.herrada.lectoravido.controlador;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import androidx.annotation.Nullable;

import java.util.ArrayList;

import org.pa2.herrada.lectoravido.db.DbHelper;
import org.pa2.herrada.lectoravido.modelo.Libro;

public class DbLibros extends DbHelper {

    Context context;

    public DbLibros(@Nullable Context context) {
        super(context);
        this.context = context;
    }

    // Metodo para insertar un nuevo libro
    public long insertarLibro(String isbn, String titulo, String autor, String editorial, int anio, String genero, int stock, double precio) {
        long id = 0;
        try {
            DbHelper dbHelper = new DbHelper(context);
            SQLiteDatabase db = dbHelper.getWritableDatabase();

            ContentValues values = new ContentValues();
            values.put("isbn", isbn);
            values.put("titulo", titulo);
            values.put("autor", autor);
            values.put("editorial", editorial);
            values.put("anio_publicacion", anio);
            values.put("genero", genero);
            values.put("stock", stock);
            values.put("precio", precio);

            id = db.insert(TABLA_LIBROS, null, values);
        } catch (Exception ex) {
            ex.toString();
        }
        return id;
    }

    // Metodo para listar todos los libros
    public ArrayList<Libro> mostrarLibros() {
        DbHelper dbHelper = new DbHelper(context);
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        ArrayList<Libro> listaLibros = new ArrayList<>();
        Libro libro = null;
        Cursor cursorLibros = null;

        cursorLibros = db.rawQuery("SELECT * FROM " + TABLA_LIBROS, null);

        if (cursorLibros.moveToFirst()) {
            do {
                libro = new Libro();
                libro.setIsbn(cursorLibros.getString(0));
                libro.setTitulo(cursorLibros.getString(1));
                libro.setAutor(cursorLibros.getString(2));
                libro.setEditorial(cursorLibros.getString(3));
                libro.setAnioPublicacion(cursorLibros.getInt(4));
                libro.setGenero(cursorLibros.getString(5));
                libro.setStock(cursorLibros.getInt(6));
                libro.setPrecio(cursorLibros.getDouble(7));
                listaLibros.add(libro);
            } while (cursorLibros.moveToNext());
        }

        cursorLibros.close();
        return listaLibros;
    }

    // Metodo para buscar un libro por ISBN
    public Libro buscarLibro(String isbn) {
        DbHelper dbHelper = new DbHelper(context);
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        Libro libro = null;
        Cursor cursorLibros;

        cursorLibros = db.rawQuery("SELECT * FROM " + TABLA_LIBROS + " WHERE isbn = '" + isbn + "' LIMIT 1", null);

        if (cursorLibros.moveToFirst()) {
            libro = new Libro();
            libro.setIsbn(cursorLibros.getString(0));
            libro.setTitulo(cursorLibros.getString(1));
            libro.setAutor(cursorLibros.getString(2));
            libro.setEditorial(cursorLibros.getString(3));
            libro.setAnioPublicacion(cursorLibros.getInt(4));
            libro.setGenero(cursorLibros.getString(5));
            libro.setStock(cursorLibros.getInt(6));
            libro.setPrecio(cursorLibros.getDouble(7));
        }

        cursorLibros.close();
        return libro;
    }

    // Metodo para editar un libro existente
    public boolean editarLibro(String isbn, String titulo, String autor, String editorial, int anio, String genero, int stock, double precio) {
        boolean correcto = false;
        DbHelper dbHelper = new DbHelper(context);
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        try {
            db.execSQL("UPDATE " + TABLA_LIBROS + " SET titulo = '" + titulo + "', autor = '" + autor + "', editorial = '" + editorial + "', anio_publicacion = " + anio + ", genero = '" + genero + "', stock = " + stock + ", precio = " + precio + " WHERE isbn = '" + isbn + "'");
            correcto = true;
        } catch (Exception ex) {
            ex.toString();
            correcto = false;
        } finally {
            db.close();
        }
        return correcto;
    }

    // Metodo para eliminar un libro
    public boolean eliminarLibro(String isbn) {
        boolean correcto = false;
        DbHelper dbHelper = new DbHelper(context);
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        try {
            db.execSQL("DELETE FROM " + TABLA_LIBROS + " WHERE isbn = '" + isbn + "'");
            correcto = true;
        } catch (Exception ex) {
            ex.toString();
            correcto = false;
        } finally {
            db.close();
        }
        return correcto;
    }
}