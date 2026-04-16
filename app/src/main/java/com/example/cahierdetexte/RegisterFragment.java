package com.example.cahierdetexte;

import android.os.Bundle;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

public class RegisterFragment extends Fragment {

    private EditText editNom, editPrenom, editEmailRegister, editPasswordRegister;
    private Button btnRegister;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Charge le layout fragment_register.xml
        View view = inflater.inflate(R.layout.fragment_register, container, false);
        UserDAO userDAO = new UserDAO(getContext());


        // Récupération des vues
        editNom = view.findViewById(R.id.editNom);
        editPrenom = view.findViewById(R.id.Prenom);
        editEmailRegister = view.findViewById(R.id.editEmailRegister);
        editPasswordRegister = view.findViewById(R.id.editPasswordRegister);
        btnRegister = view.findViewById(R.id.btnRegister);

        ImageView eyeToggle = view.findViewById(R.id.eyeToggle);

        eyeToggle.setOnClickListener(v -> {
            if (editPasswordRegister.getInputType() == (InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD)) {
                // Affiche le mot de passe
                editPasswordRegister.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                eyeToggle.setImageResource(R.drawable.ic_eye_open);
            } else {
                // Masque le mot de passe
                editPasswordRegister.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                eyeToggle.setImageResource(R.drawable.ic_eye_closed);
            }
            editPasswordRegister.setSelection(editPasswordRegister.getText().length()); // place le curseur à la fin
        });

        Button btnGoToLogin = view.findViewById(R.id.btnGoToLogin);

        btnGoToLogin.setOnClickListener(v -> {
            FragmentTransaction ft = getActivity().getSupportFragmentManager().beginTransaction();
            ft.replace(R.id.fragment_container, new LoginFragment());
            ft.addToBackStack(null);
            ft.commit();
        });



        btnRegister.setOnClickListener(v -> {
            String nom = editNom.getText().toString().trim();
            String prenom = editPrenom.getText().toString().trim();
            String email = editEmailRegister.getText().toString().trim();
            String password = editPasswordRegister.getText().toString().trim();

            if (nom.isEmpty() || prenom.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(getActivity(), "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
            } else {
                boolean inserted = userDAO.insertUser(nom, prenom, email, password);
                if (inserted) {
                    Toast.makeText(getActivity(), "Inscription réussie", Toast.LENGTH_SHORT).show();

                    // Redirige vers login
                    getParentFragmentManager()
                            .beginTransaction()
                            .replace(R.id.fragment_container, new LoginFragment())
                            .commit();
                } else {
                    Toast.makeText(getActivity(), "Erreur : Email déjà utilisé", Toast.LENGTH_SHORT).show();
                }
            }

        });

        return view;
    }
}
