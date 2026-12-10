package com.example.sosintervention;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

// neprisentiw tout les données d'expert avec 3 bouttons pour le contacter
public class DetailActivity extends AppCompatActivity {

    private String nom, specialite, telephone, email;
    private double tarif, latitude, longitude;
    private boolean estDisponible;
    private int position, total;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        TextView tvNom = findViewById(R.id.Nom);
        TextView tvSpecialite = findViewById(R.id.Specialite);
        TextView tvDispo = findViewById(R.id.Dispo);
        TextView tvTarif = findViewById(R.id.Tarif);
        TextView tvTel = findViewById(R.id.Tel);
        TextView tvEmail = findViewById(R.id.Email);
        TextView tvPosition = findViewById(R.id.Position);

        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis = findViewById(R.id.btnDevis);

        // khdhina les donnes mn main_activity w zedethz RS
        Intent intent = getIntent();
        if (intent != null) {
            nom = intent.getStringExtra("RS_NOM");
            specialite = intent.getStringExtra("RS_SPECIALITE");
            tarif = intent.getDoubleExtra("RS_TARIF", 0.0);
            telephone = intent.getStringExtra("RS_TELEPHONE");
            email = intent.getStringExtra("RS_EMAIL");
            latitude = intent.getDoubleExtra("RS_LATITUDE", 0.0);
            longitude = intent.getDoubleExtra("RS_LONGITUDE", 0.0);
            estDisponible = intent.getBooleanExtra("RS_DISPONIBLE", false);
            position = intent.getIntExtra("RS_POSITION", 1);
            total = intent.getIntExtra("RS_TOTAL", 12);

            // affichage des données
            tvNom.setText(nom);
            tvSpecialite.setText(specialite);
            tvTarif.setText("Tarif horaire : " + tarif + " DT/h");
            tvTel.setText("Téléphone : " + telephone);
            tvEmail.setText("Email : " + email);
            tvPosition.setText("Intervenant n°" + position + " sur " + total);

            if (estDisponible) {
                tvDispo.setText("● Disponible");
                tvDispo.setTextColor(Color.parseColor("#16A34A"));
            } else {
                tvDispo.setText("● Indisponible");
                tvDispo.setTextColor(Color.parseColor("#DC2626"));
            }
        }

        // 1. bouton de telephone (ACTION_DIAL)
        btnAppeler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent callIntent = new Intent(Intent.ACTION_DIAL);
                callIntent.setData(Uri.parse("tel:" + telephone));
                lancerIntentSecurise(callIntent);
            }
        });

        // 2. boutton pour fixer la localisation (ACTION_VIEW)
        btnLocaliser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Uri geoUri = Uri.parse("geo:" + latitude + "," + longitude + "?q=" + latitude + "," + longitude + "(" + Uri.encode(nom) + ")");
                Intent mapIntent = new Intent(Intent.ACTION_VIEW, geoUri);
                lancerIntentSecurise(mapIntent);
            }
        });

        // 3. boutton de tarif par Email (ACTION_SENDTO)
        btnDevis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String sujet = "Demande de devis - Intervention " + specialite;
                String corps = "Bonjour " + nom + ",\n\n"
                        + "Je souhaite demander un devis pour une intervention urgente (" + specialite + ").\n"
                        + "Pourriez-vous m'indiquer vos disponibilités et le coût estimatif ?\n\n"
                        + "Cordialement,\nRihab Soltani";

                Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
                emailIntent.setData(Uri.parse("mailto:" + email));
                emailIntent.putExtra(Intent.EXTRA_SUBJECT, sujet);
                emailIntent.putExtra(Intent.EXTRA_TEXT, corps);
                lancerIntentSecurise(emailIntent);
            }
        });
    }

    private void lancerIntentSecurise(Intent intent) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, "Aucune application compatible disponible", Toast.LENGTH_SHORT).show();
        }
    }
}