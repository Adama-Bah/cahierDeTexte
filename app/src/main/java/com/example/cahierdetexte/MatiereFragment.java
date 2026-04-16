package com.example.cahierdetexte;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

public class MatiereFragment extends Fragment {

    private EditText editNom, editProf, editVolume;
    private Spinner spinnerUe;
    private Button btnAjouter;
    private TextView textErrorNom, textErrorProf, textErrorVolume, textErrorUe;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_matiere, container, false);

        editNom = view.findViewById(R.id.editNomMatiere);
        spinnerUe = view.findViewById(R.id.spinnerUe);
        editProf = view.findViewById(R.id.editProfesseur);
        editVolume = view.findViewById(R.id.editVolumeHoraire);
        btnAjouter = view.findViewById(R.id.btnAjouterMatiere);

        textErrorNom = view.findViewById(R.id.textErrorNom);
        textErrorProf = view.findViewById(R.id.textErrorProf);
        textErrorVolume = view.findViewById(R.id.textErrorVolume);
        textErrorUe = view.findViewById(R.id.textErrorUe);

        // Liste des UE
        String[] ueList = {
                "Selectionner une UE",
                "UE001 - Réseaux et services",
                "UE002 - Ingénierie des Réseaux et Services",
                "UE003 - Communication Scientifique",
                "UE004 - Sécurité des réseaux",
                "UE005 - Développement d'applications"
        };

        // Configuration du Spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, ueList);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerUe.setAdapter(adapter);

        MatiereDAO dao = new MatiereDAO(getContext());

        btnAjouter.setOnClickListener(v -> {
            String nom = editNom.getText().toString().trim();
            String ue = spinnerUe.getSelectedItem().toString();
            String prof = editProf.getText().toString().trim();
            String volumeStr = editVolume.getText().toString().trim();

            boolean hasError = false;

            // Réinitialiser les erreurs
            textErrorNom.setVisibility(View.GONE);
            textErrorProf.setVisibility(View.GONE);
            textErrorVolume.setVisibility(View.GONE);
            textErrorUe.setVisibility(View.GONE);

            if (TextUtils.isEmpty(nom)) {
                textErrorNom.setVisibility(View.VISIBLE);
                shakeView(editNom);
                hasError = true;
            }

            if (ue.equals("Selectionner une UE")) {
                textErrorUe.setVisibility(View.VISIBLE);
                shakeView(spinnerUe);
                hasError = true;
            }

            if (TextUtils.isEmpty(prof)) {
                textErrorProf.setVisibility(View.VISIBLE);
                shakeView(editProf);
                hasError = true;
            }

            if (TextUtils.isEmpty(volumeStr)) {
                textErrorVolume.setText("Veuillez entrer le volume horaire");
                textErrorVolume.setVisibility(View.VISIBLE);
                shakeView(editVolume);
                hasError = true;
            } else {
                try {
                    int volume = Integer.parseInt(volumeStr);
                    if (volume <= 0) {
                        textErrorVolume.setText("Le volume horaire doit être > 0");
                        textErrorVolume.setVisibility(View.VISIBLE);
                        shakeView(editVolume);
                        hasError = true;
                    }
                } catch (NumberFormatException e) {
                    textErrorVolume.setText("Volume horaire invalide");
                    textErrorVolume.setVisibility(View.VISIBLE);
                    shakeView(editVolume);
                    hasError = true;
                }
            }

            if (hasError) return; // On stoppe ici si une erreur est détectée

            // Si tout est correct
            int volume = Integer.parseInt(volumeStr);
            boolean inserted = dao.ajouterMatiere(nom, ue, prof, volume);
            if (inserted) {
                Toast.makeText(getActivity(), "Matière ajoutée avec succès", Toast.LENGTH_SHORT).show();
                editNom.setText("");
                editProf.setText("");
                editVolume.setText("");
                spinnerUe.setSelection(0);
            } else {
                Toast.makeText(getActivity(), "Erreur lors de l'ajout", Toast.LENGTH_SHORT).show();
            }

            Log.d("DEBUG", "Ajout matière : " + nom + " / " + ue);
        });

        return view;
    }

    // Animation de secousse pour attirer l'attention
    private void shakeView(View view) {
        Animation shake = new TranslateAnimation(0, 10, 0, 0);
        shake.setDuration(300);
        shake.setRepeatMode(Animation.REVERSE);
        shake.setRepeatCount(3);
        view.startAnimation(shake);
    }
}
