package com.example.tp07;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class UpdateActivity extends AppCompatActivity {

    private EditText editPoste, editDescription;
    private Button btnUpdate, btnDelete;
    private OffreDAO offreDAO;
    private int offreId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update);

        editPoste = findViewById(R.id.editPosteUpdate);
        editDescription = findViewById(R.id.editDescriptionUpdate);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        offreDAO = new OffreDAO(this);
        offreDAO.open();

        // Récupérer les données de l'intent
        offreId = getIntent().getIntExtra("ID", -1);
        String poste = getIntent().getStringExtra("POSTE");
        String description = getIntent().getStringExtra("DESCRIPTION");

        editPoste.setText(poste);
        editDescription.setText(description);

        btnUpdate.setOnClickListener(v -> {
            String newPoste = editPoste.getText().toString().trim();
            String newDescription = editDescription.getText().toString().trim();

            if (newPoste.isEmpty() || newDescription.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                return;
            }

            Offre offre = new Offre(offreId, newPoste, newDescription);
            int result = offreDAO.modifierOffre(offre);

            if (result > 0) {
                Toast.makeText(this, "Offre mise à jour avec succès", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Erreur lors de la mise à jour", Toast.LENGTH_SHORT).show();
            }
        });

        btnDelete.setOnClickListener(v -> {
            offreDAO.supprimerOffre(offreId);
            Toast.makeText(this, "Offre supprimée", Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        offreDAO.close();
    }
}
