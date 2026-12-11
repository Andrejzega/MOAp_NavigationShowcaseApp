package com.example.navigationshowcaseapp;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class TerminAdapter extends RecyclerView.Adapter<TerminAdapter.ViewHolder> {

    private ArrayList<Termin> termini;
    private KategorijaFragment fragment;

    public TerminAdapter(ArrayList<Termin> termini, KategorijaFragment fragment) {
        this.termini = termini;
        this.fragment = fragment;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_termin, parent, false);
        fragment.registerForContextMenu(view);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Termin termin = termini.get(position);
        holder.slika.setImageResource(Termin.ikona(termin.kategorija));
        holder.naslov.setText(termin.naslov);
        holder.opis.setText(termin.opis);
        holder.datum.setText(termin.datum);
        holder.itemView.setTag(termin);
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), DetailActivity.class);
            intent.putExtra("indeks", Termin.termini.indexOf(termin));
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return termini.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView slika;
        TextView naslov;
        TextView opis;
        TextView datum;

        public ViewHolder(View view) {
            super(view);
            slika = view.findViewById(R.id.slika);
            naslov = view.findViewById(R.id.naslov);
            opis = view.findViewById(R.id.opis);
            datum = view.findViewById(R.id.datum);
        }
    }
}
