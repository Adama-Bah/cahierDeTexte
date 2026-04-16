package com.example.cahierdetexte;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MatiereAdapter extends RecyclerView.Adapter<MatiereAdapter.ViewHolder> {

    private List<Matiere> matiereList;

    public MatiereAdapter(List<Matiere> matieres) {
        this.matiereList = matieres;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textNomMatiere, textUe, textProfesseur, textVolume;

        public ViewHolder(View itemView) {
            super(itemView);
            textNomMatiere = itemView.findViewById(R.id.textNomMatiere);
            textUe = itemView.findViewById(R.id.textUe);
            textProfesseur = itemView.findViewById(R.id.textProfesseur);
            textVolume = itemView.findViewById(R.id.textVolume);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_matiere, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Matiere m = matiereList.get(position);
        holder.textNomMatiere.setText(m.getNom());
        holder.textUe.setText(m.getUe());
        holder.textProfesseur.setText("👤 " + m.getProfesseur());
        holder.textVolume.setText(m.getVolumeHoraire() + " H");
    }

    @Override
    public int getItemCount() {
        return matiereList.size();
    }
}
