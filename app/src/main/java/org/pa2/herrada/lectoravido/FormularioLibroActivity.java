package org.pa2.herrada.lectoravido;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import org.pa2.herrada.lectoravido.controlador.DbLibros;
import org.pa2.herrada.lectoravido.modelo.Libro;

public class FormularioLibroActivity extends AppCompatActivity {

    private EditText etIsbn, etTitulo, etAutor, etEditorial, etAnio, etGenero, etStock, etPrecio;
    private Button btnGuardar;

    private boolean modoEdicion = false;
    private String isbnOriginal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_formulario_libro);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        etIsbn = findViewById(R.id.etIsbn);
        etTitulo = findViewById(R.id.etTitulo);
        etAutor = findViewById(R.id.etAutor);
        etEditorial = findViewById(R.id.etEditorial);
        etAnio = findViewById(R.id.etAnio);
        etGenero = findViewById(R.id.etGenero);
        etStock = findViewById(R.id.etStock);
        etPrecio = findViewById(R.id.etPrecio);
        btnGuardar = findViewById(R.id.btnGuardar);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            isbnOriginal = extras.getString("ISBN_SELECCIONADO");
            if (isbnOriginal != null) {
                modoEdicion = true;
                cargarDatosLibro();
            }
        }

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (TextUtils.isEmpty(etIsbn.getText().toString()) || TextUtils.isEmpty(etTitulo.getText().toString())
                        || TextUtils.isEmpty(etAutor.getText().toString()) || TextUtils.isEmpty(etStock.getText().toString())
                        || TextUtils.isEmpty(etPrecio.getText().toString())) {
                    Toast.makeText(FormularioLibroActivity.this, "Por favor, completa todos los campos obligatorios", Toast.LENGTH_LONG).show();
                } else {
                    if (modoEdicion) {
                        editarLibro();
                    } else {
                        guardarLibro();
                    }
                }
            }
        });
    }

    private void cargarDatosLibro() {
        DbLibros dbLibros = new DbLibros(this);
        Libro libro = dbLibros.buscarLibro(isbnOriginal);

        if (libro != null) {
            etIsbn.setText(libro.getIsbn());
            etTitulo.setText(libro.getTitulo());
            etAutor.setText(libro.getAutor());
            etEditorial.setText(libro.getEditorial());
            etAnio.setText(String.valueOf(libro.getAnioPublicacion()));
            etGenero.setText(libro.getGenero());
            etStock.setText(String.valueOf(libro.getStock()));
            etPrecio.setText(String.valueOf(libro.getPrecio()));

            etIsbn.setEnabled(false);
            btnGuardar.setText(R.string.btn_actualizar);
        }
    }

    private void guardarLibro() {
        DbLibros dbLibros = new DbLibros(this);
        long id = dbLibros.insertarLibro(
                etIsbn.getText().toString(),
                etTitulo.getText().toString(),
                etAutor.getText().toString(),
                etEditorial.getText().toString(),
                etAnio.getText().toString().isEmpty() ? 0 : Integer.parseInt(etAnio.getText().toString()),
                etGenero.getText().toString(),
                Integer.parseInt(etStock.getText().toString()),
                Double.parseDouble(etPrecio.getText().toString())
        );

        if (id > 0) {
            Toast.makeText(this, "Libro guardado correctamente", Toast.LENGTH_LONG).show();
            limpiarCampos();
        } else {
            Toast.makeText(this, "Error al guardar el libro. El ISBN ya existe.", Toast.LENGTH_LONG).show();
        }
    }

    private void editarLibro() {
        DbLibros dbLibros = new DbLibros(this);
        boolean correcto = dbLibros.editarLibro(
                isbnOriginal,
                etTitulo.getText().toString(),
                etAutor.getText().toString(),
                etEditorial.getText().toString(),
                etAnio.getText().toString().isEmpty() ? 0 : Integer.parseInt(etAnio.getText().toString()),
                etGenero.getText().toString(),
                Integer.parseInt(etStock.getText().toString()),
                Double.parseDouble(etPrecio.getText().toString())
        );

        if (correcto) {
            Toast.makeText(this, "Libro actualizado correctamente", Toast.LENGTH_LONG).show();
            finish();
        } else {
            Toast.makeText(this, "Error al actualizar el libro", Toast.LENGTH_LONG).show();
        }
    }

    private void limpiarCampos() {
        etIsbn.setText("");
        etTitulo.setText("");
        etAutor.setText("");
        etEditorial.setText("");
        etAnio.setText("");
        etGenero.setText("");
        etStock.setText("");
        etPrecio.setText("");
    }
}