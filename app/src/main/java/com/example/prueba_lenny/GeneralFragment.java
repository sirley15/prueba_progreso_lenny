package com.example.prueba_lenny;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import android.widget.TextView;

public class GeneralFragment extends Fragment {
    public GeneralFragment() { super(R.layout.fragment_general); }

    public CircularProgressIndicator cpiGlobal;
    public TextView tvPorcentajeGlobal, tvNivelActual;

    static class NivelViews {
        TextView tvNombre, tvRango; LinearProgressIndicator bar; View lyActual;
        NivelViews(View root) {
            tvNombre = root.findViewById(R.id.tvNombreNivel);
            tvRango  = root.findViewById(R.id.tvRangoNivel);
            bar      = root.findViewById(R.id.lpiNivel);
            lyActual = root.findViewById(R.id.lyNivelActual);
        }
    }
    public NivelViews rowBasico, rowIntermedio, rowAvanzado, rowExperto;

    @Override public void onViewCreated(@NonNull View v, @Nullable Bundle s) {
        cpiGlobal = v.findViewById(R.id.cpiGlobal);
        tvPorcentajeGlobal = v.findViewById(R.id.tvPorcentajeGlobal);
        tvNivelActual = v.findViewById(R.id.tvNivelActual);

        rowBasico     = new NivelViews(v.findViewById(R.id.rowBasico));
        rowIntermedio = new NivelViews(v.findViewById(R.id.rowIntermedio));
        rowAvanzado   = new NivelViews(v.findViewById(R.id.rowAvanzado));
        rowExperto    = new NivelViews(v.findViewById(R.id.rowExperto));

        setDemo();
    }

    private void setDemo() {
        int progreso = 65;
        cpiGlobal.setProgress(progreso);
        tvPorcentajeGlobal.setText(progreso + "% Completado");
        tvNivelActual.setText("Intermedio");

        setNivel(rowBasico, "Básico", "0-50%", progreso, false, 0xFFEF4444);
        setNivel(rowIntermedio, "Intermedio", "51-75%", progreso, true, 0xFFF59E0B);
        setNivel(rowAvanzado, "Avanzado", "76-90%", progreso, false, 0xFF10B981);
        setNivel(rowExperto, "Experto", "91-100%", progreso, false, 0xFF60A5FA);
    }

    public void setNivel(NivelViews nv, String nombre, String rango,
                         int valor0a100, boolean actual, int color) {
        nv.tvNombre.setText(nombre);
        nv.tvRango.setText(rango);
        nv.bar.setMax(100);
        nv.bar.setProgress(valor0a100);
        nv.bar.setIndicatorColor(color);
        nv.lyActual.setVisibility(actual ? View.VISIBLE : View.GONE);
    }
}
