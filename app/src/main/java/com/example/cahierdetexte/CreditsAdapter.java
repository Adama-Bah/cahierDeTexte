package com.example.cahierdetexte;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

public class CreditsAdapter extends BaseAdapter {

    private Context context;
    private List<MatiereCredit> credits;

    public CreditsAdapter(Context context, List<MatiereCredit> credits) {
        this.context = context;
        this.credits = credits;
    }

    @Override
    public int getCount() {
        return credits.size();
    }

    @Override
    public Object getItem(int position) {
        return credits.get(position);
    }

    @Override
    public long getItemId(int position) {
        return credits.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if(convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_credit, parent, false);
        }

        TextView txtNom = convertView.findViewById(R.id.txtNomMatiere);
        TextView txtVolume = convertView.findViewById(R.id.txtVolumeTotal);
        TextView txtEffectuees = convertView.findViewById(R.id.txtHeuresEffectuees);
        TextView txtRestantes = convertView.findViewById(R.id.txtHeuresRestantes);
        TextView txtStatut = convertView.findViewById(R.id.txtStatut);

        MatiereCredit credit = credits.get(position);

        txtNom.setText(credit.getNom());
        txtVolume.setText("Volume total : " + credit.getVolumeTotal() + " h");
        txtEffectuees.setText("Heures effectuées : " + credit.getHeuresEffectuees() + " h");
        txtRestantes.setText("Heures restantes : " + credit.getHeuresRestantes() + " h");

        // Logique du statut
        if (credit.getHeuresRestantes() <= 0) {
            txtStatut.setText("Terminer");
            txtStatut.setTextColor(Color.GREEN);
        } else {
            txtStatut.setText("En cours");
            txtStatut.setTextColor(Color.RED);
        }

        return convertView;
    }

}
