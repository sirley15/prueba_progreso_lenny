package com.example.prueba_lenny;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;

public class HistorialFragmen extends Fragment {
    public HistorialFragmen() { super(R.layout.fragment_historia); }

    @Override public void onViewCreated(@NonNull View v, @Nullable Bundle s) {
        RecyclerView rv = v.findViewById(R.id.rvHistorial);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        rv.setAdapter(new HistorialAdapter(Arrays.asList(
                new HistorialAdapter.HistUi(1,"Matemáticas",85,"Avanzado","20 Feb"),
                new HistorialAdapter.HistUi(2,"Lenguaje",72,"Intermedio","19 Feb"),
                new HistorialAdapter.HistUi(3,"Ciencias",68,"Intermedio","18 Feb"),
                new HistorialAdapter.HistUi(4,"Sociales",78,"Avanzado","17 Feb"),
                new HistorialAdapter.HistUi(5,"Inglés",82,"Avanzado","16 Feb")
        ), id -> {
            // click detalle (a futuro)
        }));
    }
}
