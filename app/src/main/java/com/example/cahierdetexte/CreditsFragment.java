package com.example.cahierdetexte;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.List;

public class CreditsFragment extends Fragment {

    private MatiereDAO dao;
    private ListView listViewCredits;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_credits, container, false);

        listViewCredits = view.findViewById(R.id.listViewCredits);
        dao = new MatiereDAO(getContext());

        // Récupère les crédits horaires (matières + heures effectuées)
        List<MatiereCredit> credits = dao.getCreditsHoraires();

        // Utilise un adapter personnalisé pour afficher les données
        CreditsAdapter adapter = new CreditsAdapter(getContext(), credits);
        listViewCredits.setAdapter(adapter);

        return view;
    }
}
