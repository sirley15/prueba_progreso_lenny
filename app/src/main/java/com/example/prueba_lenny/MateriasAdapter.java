package com.example.prueba_lenny;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MateriasAdapter extends RecyclerView.Adapter<MateriasAdapter.VH> {
    public static class MateriaUi {
        public String nombre, etiqueta; public int porcentaje;
        public MateriaUi(String n, int p, String e){ nombre=n; porcentaje=p; etiqueta=e; }
    }
    static class VH extends RecyclerView.ViewHolder {
        TextView tvNombre, tvPorcentaje, tvEtiqueta;
        LinearProgressIndicator lpi;
        VH(@NonNull View v) {
            super(v);
            tvNombre = v.findViewById(R.id.tvMateriaNombre);
            tvPorcentaje = v.findViewById(R.id.tvMateriaPorcentaje);
            tvEtiqueta = v.findViewById(R.id.tvMateriaEtiqueta);
            lpi = v.findViewById(R.id.lpiMateria);
        }
    }

    private final List<MateriaUi> data;
    public MateriasAdapter(List<MateriaUi> data) { this.data = data; }

    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup p, int vt) {
        View v = LayoutInflater.from(p.getContext()).inflate(R.layout.item_materia, p, false);
        return new VH(v);
    }

    @Override public void onBindViewHolder(@NonNull VH h, int pos) {
        MateriaUi m = data.get(pos);
        h.tvNombre.setText(m.nombre);
        h.tvPorcentaje.setText(m.porcentaje + "%");
        h.tvEtiqueta.setText(m.etiqueta);
        h.lpi.setProgress(m.porcentaje);
    }

    @Override public int getItemCount() { return data == null ? 0 : data.size(); }
}
