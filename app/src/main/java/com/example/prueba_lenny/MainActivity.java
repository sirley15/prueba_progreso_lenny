package com.example.prueba_lenny;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {
    @Override protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        ViewPager2 vp = findViewById(R.id.viewPager);
        TabLayout tabs = findViewById(R.id.tabLayout);

        vp.setAdapter(new TabsPagerAdapter(this));
        new TabLayoutMediator(tabs, vp, (tab, pos) ->
                tab.setText(new String[]{"General","Por Materias","Historial"}[pos])
        ).attach();
    }
}
