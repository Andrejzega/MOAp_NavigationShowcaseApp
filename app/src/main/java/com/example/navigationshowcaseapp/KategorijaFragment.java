package com.example.navigationshowcaseapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class KategorijaFragment extends Fragment implements TerminAdapter.Poslusalec {

    private static final String KATEGORIJA = "kategorija";

    private int kategorija;
    private long izbranId = -1;
    private RecyclerView seznam;
    private TextView prazno;
    private TerminAdapter adapter;
    private BazaPodatkov baza;

    public static KategorijaFragment novFragment(int kategorija) {
        KategorijaFragment fragment = new KategorijaFragment();
        Bundle argumenti = new Bundle();
        argumenti.putInt(KATEGORIJA, kategorija);
        fragment.setArguments(argumenti);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_kategorija, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        kategorija = requireArguments().getInt(KATEGORIJA);
        baza = new BazaPodatkov(requireContext());
        seznam = view.findViewById(R.id.seznam);
        prazno = view.findViewById(R.id.prazno);
        adapter = new TerminAdapter(this);
        seznam.setLayoutManager(new LinearLayoutManager(getContext()));
        seznam.setAdapter(adapter);
    }

    @Override
    public void onResume() {
        super.onResume();
        nalozi();
    }

    public void nalozi() {
        if (getView() == null || !(getActivity() instanceof MainActivity)) {
            return;
        }
        MainActivity main = (MainActivity) getActivity();
        List<Termin> termini = baza.vrniTermine(kategorija, main.isSamoPriljubljeni(), main.getIskanje(), Nastavitve.razvrstitev(main));
        boolean mreza = Nastavitve.mreza(main);
        boolean jeMreza = seznam.getLayoutManager() instanceof GridLayoutManager;
        if (mreza && !jeMreza) {
            seznam.setLayoutManager(new GridLayoutManager(getContext(), 2));
        } else if (!mreza && jeMreza) {
            seznam.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        adapter.nastavi(termini, mreza, Nastavitve.velikostPisave(main));
        prazno.setVisibility(termini.isEmpty() ? View.VISIBLE : View.GONE);
    }

    @Override
    public void obKliku(Termin termin) {
        Intent intent = new Intent(getActivity(), DetailActivity.class);
        intent.putExtra(DetailActivity.ID, termin.id);
        startActivity(intent);
    }

    @Override
    public void registriraj(View view) {
        registerForContextMenu(view);
    }

    @Override
    public void onCreateContextMenu(@NonNull ContextMenu menu, @NonNull View v, @Nullable ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        izbranId = (long) v.getTag();
        Termin termin = baza.vrniTermin(izbranId);
        if (termin == null) {
            return;
        }
        requireActivity().getMenuInflater().inflate(R.menu.context_menu, menu);
        menu.setHeaderTitle(termin.naslov);
        menu.findItem(R.id.kontekst_priljubljeno).setChecked(termin.priljubljen);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        if (!isResumed()) {
            return false;
        }
        Termin termin = baza.vrniTermin(izbranId);
        if (termin == null) {
            return false;
        }
        MainActivity main = (MainActivity) requireActivity();
        return Akcije.izvedi(main, item.getItemId(), termin, main::osveziSezname);
    }
}
