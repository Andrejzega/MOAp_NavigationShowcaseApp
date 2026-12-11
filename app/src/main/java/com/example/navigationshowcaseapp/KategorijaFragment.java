package com.example.navigationshowcaseapp;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class KategorijaFragment extends Fragment {

    private Termin izbran;

    public static KategorijaFragment nov(int kategorija) {
        KategorijaFragment fragment = new KategorijaFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("kategorija", kategorija);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_kategorija, container, false);
        int kategorija = requireArguments().getInt("kategorija");

        ArrayList<Termin> seznam = new ArrayList<>();
        for (Termin termin : Termin.termini) {
            if (termin.kategorija == kategorija) {
                seznam.add(termin);
            }
        }

        RecyclerView recyclerView = view.findViewById(R.id.seznam);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(new TerminAdapter(seznam, this));
        return view;
    }

    @Override
    public void onCreateContextMenu(@NonNull ContextMenu menu, @NonNull View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        izbran = (Termin) v.getTag();
        requireActivity().getMenuInflater().inflate(R.menu.context_menu, menu);
        menu.setHeaderTitle(izbran.naslov);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        if (!isResumed() || izbran == null) {
            return false;
        }
        if (item.getItemId() == R.id.kontekst_deli) {
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_TEXT, izbran.naslov + "\n" + izbran.datum + "\n" + izbran.opis);
            startActivity(Intent.createChooser(intent, getString(R.string.deli_z)));
            return true;
        } else if (item.getItemId() == R.id.kontekst_kopiraj) {
            ClipboardManager clipboard = (ClipboardManager) requireContext().getSystemService(Context.CLIPBOARD_SERVICE);
            clipboard.setPrimaryClip(ClipData.newPlainText("termin", izbran.naslov));
            Toast.makeText(getContext(), R.string.sporocilo_kopirano, Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onContextItemSelected(item);
    }
}
