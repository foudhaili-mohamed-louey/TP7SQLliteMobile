package com.example.tp07;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddActivity extends AppCompatActivity {

    private EditText editPoste, editDescription;
    private Button btnAdd;
    private OffreDAO offreDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);

        editPoste = findViewById(R.id.editPoste);
        editDescription = findViewById(R.id.editDescription);
        btnAdd = findViewById(R.id.btnAdd);

        offreDAO = new OffreDAO(this);
        offreDAO.open();

        btnAdd.setOnClickListener(v -> {
            String poste = editPoste.getText().toString().trim();
            String description = editDescription.getText().toString().trim();

            if (poste.isEmpty() || description.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                return;
            }

            Offre offre = new Offre(poste, description);
            long result = offreDAO.ajouterOffre(offre);

            if (result > 0) {
                Toast.makeText(this, "Offre ajoutée avec succès", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Erreur lors de l'ajout", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        offreDAO.close();
    }
}
