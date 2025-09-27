package com.example.prueba_lenny;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;

public class MateriasFragment extends Fragment {
    public MateriasFragment() { super(R.layout.fragment_materias); }

    @Override public void onViewCreated(@NonNull View v, @Nullable Bundle s) {
        RecyclerView rv = v.findViewById(R.id.rvMaterias);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        rv.setAdapter(new MateriasAdapter(Arrays.asList(
                new MateriasAdapter.MateriaUi("Matemáticas", 78, "Excelente"),
                new MateriasAdapter.MateriaUi("Lenguaje", 62, "Buen progreso"),
                new MateriasAdapter.MateriaUi("Ciencias", 55, "Buen progreso"),
                new MateriasAdapter.MateriaUi("Sociales", 71, "Buen progreso"),
                new MateriasAdapter.MateriaUi("Inglés", 48, "Necesita mejorar")
        )));
    }
}
