package com.example.prueba_lenny;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class HistorialAdapter extends RecyclerView.Adapter<HistorialAdapter.VH> {
    public interface OnItemClick { void onClick(long intentoId); }

    public static class HistUi {
        public long intentoId; public String materia, fecha, nivel; public int porcentaje;
        public HistUi(long id, String m, int p, String n, String f){
            intentoId=id; materia=m; porcentaje=p; nivel=n; fecha=f;
        }
    }

    static class VH extends RecyclerView.ViewHolder {
        View vDot; TextView tvMateria, tvFecha, tvPorcentaje, tvNivel;
        VH(@NonNull View v) {
            super(v);
            vDot = v.findViewById(R.id.vDot);
            tvMateria = v.findViewById(R.id.tvHistMateria);
            tvFecha = v.findViewById(R.id.tvHistFecha);
            tvPorcentaje = v.findViewById(R.id.tvHistPorcentaje);
            tvNivel = v.findViewById(R.id.tvHistNivel);
        }
    }

    private final List<HistUi> data; private final OnItemClick cb;
    public HistorialAdapter(List<HistUi> d, OnItemClick c){ data=d; cb=c; }

    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup p, int vt) {
        View v = LayoutInflater.from(p.getContext()).inflate(R.layout.item_historial, p, false);
        return new VH(v);
    }

    @Override public void onBindViewHolder(@NonNull VH h, int pos) {
        HistUi it = data.get(pos);
        h.tvMateria.setText(it.materia);
        h.tvPorcentaje.setText(it.porcentaje + "%");
        h.tvNivel.setText(it.nivel);
        h.tvFecha.setText(it.fecha);
        h.itemView.setOnClickListener(v -> { if (cb != null) cb.onClick(it.intentoId); });
    }

    @Override public int getItemCount() { return data==null?0:data.size(); }
}
