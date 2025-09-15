package org.pa2.herrada.lectoravido;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import org.pa2.herrada.lectoravido.adaptadores.ListaLibrosAdapter;
import org.pa2.herrada.lectoravido.controlador.DbLibros;
import org.pa2.herrada.lectoravido.modelo.Libro;

public class MainActivity extends AppCompatActivity {

    RecyclerView listaLibros;
    ArrayList<Libro> listaArrayLibros;
    ListaLibrosAdapter adapter;
    FloatingActionButton fabCrear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listaLibros = findViewById(R.id.listaLibros);
        fabCrear = findViewById(R.id.fab);
        listaLibros.setLayoutManager(new LinearLayoutManager(this));

        listaArrayLibros = new ArrayList<>();
        adapter = new ListaLibrosAdapter(listaArrayLibros);
        listaLibros.setAdapter(adapter);

        fabCrear.setOnClickListener(view -> {
            Intent intent = new Intent(this, FormularioLibroActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarDatos();
    }

    private void cargarDatos() {
        DbLibros dbLibros = new DbLibros(this);
        ArrayList<Libro> nuevaLista = dbLibros.mostrarLibros();

        listaArrayLibros.clear();
        listaArrayLibros.addAll(nuevaLista);

        adapter.notifyDataSetChanged();
    }
}