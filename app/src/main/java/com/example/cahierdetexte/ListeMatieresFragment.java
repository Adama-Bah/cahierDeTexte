package com.example.cahierdetexte;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ListeMatieresFragment extends Fragment {

    private RecyclerView recyclerView;
    private MatiereAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_liste_matieres, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewMatieres);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        MatiereDAO dao = new MatiereDAO(getContext());
        List<Matiere> matieres = dao.recupererMatieres();

        adapter = new MatiereAdapter(matieres);
        recyclerView.setAdapter(adapter);

        return view;
    }
}
