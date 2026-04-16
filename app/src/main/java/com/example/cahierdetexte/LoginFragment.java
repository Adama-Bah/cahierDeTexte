package com.example.cahierdetexte;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

public class LoginFragment extends Fragment {

    private EditText editEmail, editPassword;
    private Button btnLogin;
    private TextView linkRegister;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_login, container, false);

        editEmail = view.findViewById(R.id.editEmail);
        editPassword = view.findViewById(R.id.editPassword);
        btnLogin = view.findViewById(R.id.btnLogin);
        linkRegister = view.findViewById(R.id.linkRegister);

        UserDAO userDAO = new UserDAO(getContext()); // instanciation de l'accès à la base

        // Clic sur le bouton de connexion
        btnLogin.setOnClickListener(v -> {
            String email = editEmail.getText().toString().trim();
            String password = editPassword.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(getActivity(), "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
            } else {
                boolean loginOK = userDAO.checkLogin(email, password); // vérification dans la base

                if (loginOK) {
                    Toast.makeText(getActivity(), "Connexion réussie", Toast.LENGTH_SHORT).show();

                    // Redirection vers la page d'accueil ou autre fragment
                    FragmentTransaction ft = getActivity().getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.fragment_container, new AccueilFragment());
                    ft.commit();
                } else {
                    Toast.makeText(getActivity(), "Identifiants incorrects", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Lien vers l’inscription
        linkRegister.setOnClickListener(v -> {
            FragmentTransaction ft = getActivity().getSupportFragmentManager().beginTransaction();
            ft.replace(R.id.fragment_container, new RegisterFragment());
            ft.addToBackStack(null);
            ft.commit();
        });

        return view;
    }

}
