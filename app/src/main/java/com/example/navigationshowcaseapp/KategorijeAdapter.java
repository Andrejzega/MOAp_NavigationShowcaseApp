package com.example.navigationshowcaseapp;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class KategorijeAdapter extends FragmentStateAdapter {

    public KategorijeAdapter(@NonNull FragmentActivity activity) {
        super(activity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return KategorijaFragment.novFragment(position);
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}
