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

public class TerminAdapter extends RecyclerView.Adapter<TerminAdapter.Drzalo> {

    public interface Poslusalec {
        void obKliku(Termin termin);

        void registriraj(View view);
    }

    private List<Termin> termini = new ArrayList<>();
    private boolean mreza = false;
    private float pisava = 15f;
    private final Poslusalec poslusalec;

    public TerminAdapter(Poslusalec poslusalec) {
        this.poslusalec = poslusalec;
    }

    public void nastavi(List<Termin> termini, boolean mreza, float pisava) {
        this.termini = termini;
        this.mreza = mreza;
        this.pisava = pisava;
        notifyDataSetChanged();
    }

    @Override
    public int getItemViewType(int position) {
        return mreza ? 1 : 0;
    }

    @NonNull
    @Override
    public Drzalo onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        int postavitev = viewType == 1 ? R.layout.item_termin_mreza : R.layout.item_termin;
        View view = LayoutInflater.from(parent.getContext()).inflate(postavitev, parent, false);
        poslusalec.registriraj(view);
        return new Drzalo(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Drzalo h, int position) {
        Termin t = termini.get(position);
        h.slika.setImageResource(Termin.ikona(t.kategorija));
        h.naslov.setText(t.naslov);
        h.opis.setText(t.opis);
        h.termin.setText(h.itemView.getContext().getString(R.string.termin_cas, Termin.lepDatum(t.datum), t.ura));
        h.zvezda.setVisibility(t.priljubljen ? View.VISIBLE : View.GONE);
        h.naslov.setTextSize(pisava + 2);
        h.opis.setTextSize(pisava);
        h.termin.setTextSize(pisava - 1);
        h.itemView.setTag(t.id);
        h.itemView.setOnClickListener(v -> poslusalec.obKliku(t));
    }

    @Override
    public int getItemCount() {
        return termini.size();
    }

    static class Drzalo extends RecyclerView.ViewHolder {
        ImageView slika;
        ImageView zvezda;
        TextView naslov;
        TextView opis;
        TextView termin;

        Drzalo(View view) {
            super(view);
            slika = view.findViewById(R.id.slika);
            zvezda = view.findViewById(R.id.zvezda);
            naslov = view.findViewById(R.id.naslov);
            opis = view.findViewById(R.id.opis);
            termin = view.findViewById(R.id.termin);
        }
    }
}
