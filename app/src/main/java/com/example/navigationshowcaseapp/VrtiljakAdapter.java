package com.example.navigationshowcaseapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class VrtiljakAdapter extends RecyclerView.Adapter<VrtiljakAdapter.Drzalo> {

    public interface Poslusalec {
        void obKliku(Termin termin);
    }

    private List<Termin> termini = new ArrayList<>();
    private final Poslusalec poslusalec;

    public VrtiljakAdapter(Poslusalec poslusalec) {
        this.poslusalec = poslusalec;
    }

    public void nastavi(List<Termin> termini) {
        this.termini = termini;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public Drzalo onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_vrtiljak, parent, false);
        return new Drzalo(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Drzalo h, int position) {
        Termin t = termini.get(position);
        h.slika.setImageResource(Termin.ikona(t.kategorija));
        h.naslov.setText(t.naslov);
        h.stranka.setText(t.stranka);
        h.termin.setText(h.itemView.getContext().getString(R.string.termin_cas, Termin.lepDatum(t.datum), t.ura));
        h.itemView.setOnClickListener(v -> poslusalec.obKliku(t));
    }

    @Override
    public int getItemCount() {
        return termini.size();
    }

    static class Drzalo extends RecyclerView.ViewHolder {
        ImageView slika;
        TextView naslov;
        TextView stranka;
        TextView termin;

        Drzalo(View view) {
            super(view);
            slika = view.findViewById(R.id.slika);
            naslov = view.findViewById(R.id.naslov);
            stranka = view.findViewById(R.id.stranka);
            termin = view.findViewById(R.id.termin);
        }
    }
}
