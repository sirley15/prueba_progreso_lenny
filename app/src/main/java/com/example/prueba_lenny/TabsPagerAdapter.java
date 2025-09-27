package com.example.prueba_lenny;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class TabsPagerAdapter extends FragmentStateAdapter {
    public TabsPagerAdapter(@NonNull FragmentActivity fa) { super(fa); }
    @NonNull @Override public Fragment createFragment(int position) {
        if (position == 0) return new GeneralFragment();
        if (position == 1) return new MateriasFragment();
        return new HistorialFragmen(); // nombre como el de tu proyecto
    }
    @Override public int getItemCount() { return 3; }
}
