package com.example.cahierdetexte;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class SeanceFragment extends Fragment {

    private Spinner spinnerMatiere;
    private EditText editDate, editHeure, editDuree, editContenu;
    private Button btnAjouter;
    private MatiereDAO dao;
    private List<Matiere> matieres;

    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_seance, container, false);

        spinnerMatiere = view.findViewById(R.id.spinnerMatiere);
        editDate = view.findViewById(R.id.editDateCours);
        editHeure = view.findViewById(R.id.editHeureDebut);
        editDuree = view.findViewById(R.id.editDuree);
        editContenu = view.findViewById(R.id.editContenu);
        btnAjouter = view.findViewById(R.id.btnAjouterSeance);

        dao = new MatiereDAO(getContext());
        matieres = dao.getToutesLesMatieres();

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                getContext(),
                android.R.layout.simple_spinner_item,
                getNomsMatieres(matieres)
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMatiere.setAdapter(adapter);

        // Désactive saisie manuelle et ouvre DatePicker au clic
        editDate.setFocusable(false);
        editDate.setClickable(true);
        editDate.setOnClickListener(v -> showDatePicker());

        // Désactive saisie manuelle et ouvre TimePicker au clic
        editHeure.setFocusable(false);
        editHeure.setClickable(true);
        editHeure.setOnClickListener(v -> showTimePicker());

        btnAjouter.setOnClickListener(v -> ajouterSeance());

        return view;
    }

    private List<String> getNomsMatieres(List<Matiere> matieres) {
        List<String> noms = new ArrayList<>();
        for (Matiere m : matieres) {
            noms.add(m.getNom());
        }
        return noms;
    }

    private void showDatePicker() {
        final Calendar calendar = Calendar.getInstance();
        DatePickerDialog picker = new DatePickerDialog(
                requireContext(),
                (view, year, month, dayOfMonth) -> {
                    String date = String.format("%04d-%02d-%02d", year, month + 1, dayOfMonth);
                    editDate.setText(date);
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );
        picker.show();
    }

    private void showTimePicker() {
        final Calendar calendar = Calendar.getInstance();
        TimePickerDialog picker = new TimePickerDialog(
                requireContext(),
                (view, hourOfDay, minute) -> {
                    String time = String.format("%02d:%02d", hourOfDay, minute);
                    editHeure.setText(time);
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                true // Format 24h
        );
        picker.show();
    }

    private void ajouterSeance() {
        int position = spinnerMatiere.getSelectedItemPosition();
        if (position == -1) {
            Toast.makeText(getContext(), "Sélectionnez une matière", Toast.LENGTH_SHORT).show();
            return;
        }
        int matiereId = matieres.get(position).getId();

        String date = editDate.getText().toString().trim();
        String heure = editHeure.getText().toString().trim();
        String dureeStr = editDuree.getText().toString().trim();
        String contenu = editContenu.getText().toString().trim();

        //Vérifie TOUS les champs
        if (TextUtils.isEmpty(date) ||
                TextUtils.isEmpty(heure) ||
                TextUtils.isEmpty(dureeStr) ||
                TextUtils.isEmpty(contenu)) {
            Toast.makeText(getContext(), "Tous les champs sont obligatoires", Toast.LENGTH_SHORT).show();
            return;
        }

        int duree;
        try {
            duree = Integer.parseInt(dureeStr);
            if (duree <= 0) {
                Toast.makeText(getContext(), "La durée doit être positive", Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), "Durée invalide", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean success = dao.ajouterSeance(matiereId, date, heure, duree, contenu);

        if (success) {
            Toast.makeText(getContext(), "Séance ajoutée avec succès", Toast.LENGTH_SHORT).show();
            editDate.setText("");
            editHeure.setText("");
            editDuree.setText("");
            editContenu.setText("");
            spinnerMatiere.setSelection(0);
        } else {
            Toast.makeText(getContext(), "Volume horaire dépassé pour cette matière", Toast.LENGTH_LONG).show();
        }
    }
}
