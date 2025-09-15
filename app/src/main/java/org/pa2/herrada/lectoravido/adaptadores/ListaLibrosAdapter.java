package org.pa2.herrada.lectoravido.adaptadores;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;
import org.pa2.herrada.lectoravido.FormularioLibroActivity;
import org.pa2.herrada.lectoravido.R;
import org.pa2.herrada.lectoravido.controlador.DbLibros;
import org.pa2.herrada.lectoravido.modelo.Libro;
import java.util.ArrayList;

public class ListaLibrosAdapter extends RecyclerView.Adapter<ListaLibrosAdapter.LibroViewHolder> {

    ArrayList<Libro> listaLibros;

    public ListaLibrosAdapter(ArrayList<Libro> listaLibros) {
        this.listaLibros = listaLibros;
    }

    @NonNull
    @Override
    public LibroViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_libro, parent, false);
        return new LibroViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LibroViewHolder holder, int position) {
        Libro libro = listaLibros.get(position);
        holder.tvTitulo.setText(libro.getTitulo());
        holder.tvAutor.setText(libro.getAutor());
        holder.tvStock.setText("Stock: " + libro.getStock());
    }

    @Override
    public int getItemCount() {
        return listaLibros.size();
    }

    public class LibroViewHolder extends RecyclerView.ViewHolder {

        TextView tvTitulo, tvAutor, tvStock;

        public LibroViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitulo = itemView.findViewById(R.id.tvTitulo);
            tvAutor = itemView.findViewById(R.id.tvAutor);
            tvStock = itemView.findViewById(R.id.tvStock);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Context context = view.getContext();
                    Intent intent = new Intent(context, FormularioLibroActivity.class);
                    intent.putExtra("ISBN_SELECCIONADO", listaLibros.get(getAdapterPosition()).getIsbn());
                    context.startActivity(intent);
                }
            });

            itemView.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View view) {
                    Context context = view.getContext();
                    final Libro libroSeleccionado = listaLibros.get(getAdapterPosition());

                    new AlertDialog.Builder(context)
                            .setTitle("Eliminar Libro")
                            .setMessage("¿Estás seguro de que quieres eliminar el libro \"" + libroSeleccionado.getTitulo() + "\"?")
                            .setPositiveButton("Sí", (dialog, which) -> {
                                DbLibros dbLibros = new DbLibros(context);
                                if (dbLibros.eliminarLibro(libroSeleccionado.getIsbn())) {
                                    listaLibros.remove(getAdapterPosition());
                                    notifyItemRemoved(getAdapterPosition());
                                    Toast.makeText(context, "Libro eliminado", Toast.LENGTH_SHORT).show();
                                } else {
                                    Toast.makeText(context, "Error al eliminar", Toast.LENGTH_SHORT).show();
                                }
                            })
                            .setNegativeButton("No", null)
                            .show();

                    return true;
                }
            });
        }
    }
}