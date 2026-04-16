package com.example.cahierdetexte;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

public class AccueilFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_accueil, container, false);

        TextView textBienvenue = view.findViewById(R.id.textBienvenue);
        Button buttonMatieres = view.findViewById(R.id.btnMatiere);
        Button buttonCredit = view.findViewById(R.id.btnCredit);
        Button buttonCahierTexte = view.findViewById(R.id.btnCahierTexte);
        Button btnVoirMatieres = view.findViewById(R.id.btnVoirMatieres);

        Animation animation = AnimationUtils.loadAnimation(getContext(), R.anim.fade_in_scale);
        textBienvenue.startAnimation(animation);

        buttonMatieres.setOnClickListener(v -> {
            getActivity().getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new MatiereFragment())
                    .addToBackStack(null)
                    .commit();
        });

        Button buttonCredits = view.findViewById(R.id.btnCredit);
        buttonCredits.setOnClickListener(v -> {
            getActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, new CreditsFragment())
                    .addToBackStack(null)
                    .commit();
        });


        buttonCahierTexte.setOnClickListener(v -> {
            getActivity().getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new SeanceFragment())
                    .addToBackStack(null)
                    .commit();
        });

        btnVoirMatieres.setOnClickListener(v -> {
            getActivity().getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new ListeMatieresFragment())
                    .addToBackStack(null)
                    .commit();
        });

        return view;
    }
}

