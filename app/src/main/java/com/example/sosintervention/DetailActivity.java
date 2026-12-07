package com.example.sosintervention;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    // 1 - Les clés mta3 les données (lazem ykounou kif kif m3a eli tab3athhom MainActivity)
    public static final String KEY_NOM = "AB_EXPERT_NOM";
    public static final String KEY_SPECIALITE = "AB_EXPERT_SPECIALITE";
    public static final String KEY_TARIF = "AB_EXPERT_TARIF";
    public static final String KEY_TEL = "AB_EXPERT_TELEPHONE";
    public static final String KEY_EMAIL = "AB_EXPERT_EMAIL";
    public static final String KEY_LAT = "AB_EXPERT_LATITUDE";
    public static final String KEY_LON = "AB_EXPERT_LONGITUDE";
    public static final String KEY_DISPO = "AB_EXPERT_DISPONIBLE";
    public static final String KEY_ICONE = "AB_EXPERT_ICONE";
    public static final String KEY_POSITION = "AB_EXPERT_POSITION";
    public static final String KEY_TOTAL = "AB_EXPERT_TOTAL";

    // 2 - Les variables bech nsajlou fihom les infos mta3 l'expert
    private String nom, specialite, telephone, email;
    private double tarif, latitude, longitude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // 3 - Narbtou les éléments mta3 l'interface m3a l code
        ImageView imgIcone = findViewById(R.id.imgIcone);
        TextView tvRang = findViewById(R.id.tvRang);
        TextView tvNom = findViewById(R.id.tvNom);
        TextView tvSpecialite = findViewById(R.id.tvSpecialite);
        TextView tvTarif = findViewById(R.id.tvTarif);
        TextView tvDispo = findViewById(R.id.tvDispo);
        TextView tvTelephone = findViewById(R.id.tvTelephone);
        TextView tvEmail = findViewById(R.id.tvEmail);
        TextView tvGps = findViewById(R.id.tvGps);
        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis = findViewById(R.id.btnDevis);

        // 4 - Njibou les données eli b3athethom MainActivity
        Intent intent = getIntent();
        nom = intent.getStringExtra(KEY_NOM);
        specialite = intent.getStringExtra(KEY_SPECIALITE);
        tarif = intent.getDoubleExtra(KEY_TARIF, 0);
        telephone = intent.getStringExtra(KEY_TEL);
        email = intent.getStringExtra(KEY_EMAIL);
        latitude = intent.getDoubleExtra(KEY_LAT, 0);
        longitude = intent.getDoubleExtra(KEY_LON, 0);
        boolean dispo = intent.getBooleanExtra(KEY_DISPO, true);
        int iconeResId = intent.getIntExtra(KEY_ICONE, 0);
        int position = intent.getIntExtra(KEY_POSITION, 0);
        int total = intent.getIntExtra(KEY_TOTAL, 0);

        // 5 - Naffichiw l profil kamel mta3 l'expert
        if (iconeResId != 0) {
            imgIcone.setImageResource(iconeResId);
        }
        tvNom.setText(nom);
        tvSpecialite.setText(specialite);
        tvTarif.setText("Tarif : " + tarif + " DT/h");
        tvTelephone.setText("Tél : " + telephone);
        tvEmail.setText("Email : " + email);
        tvGps.setText("GPS : " + latitude + " , " + longitude);

        if (dispo) {
            tvDispo.setText("Disponible");
            tvDispo.setTextColor(0xFF2E7D32); // 6 - Akhdher ken howa disponible
        } else {
            tvDispo.setText("Indisponible");
            tvDispo.setTextColor(0xFFC62828); // 7 - A7mer ken mouch disponible
        }

        // 8 - Naffichiw l rang (l position tebda men 0 donc nzidou 1)
        tvRang.setText("Intervenant n°" + (position + 1) + " sur " + total);

        // 9 - Bouton l'appel: y7el l clavier mta3 l telephone bel numéro
        btnAppeler.setOnClickListener(v -> {
            Intent dial = new Intent(Intent.ACTION_DIAL);
            dial.setData(Uri.parse("tel:" + telephone));
            lancerAction(dial);
        });

        // 10 - Bouton localiser: y7el l carte 3al coordonnées mta3 l'expert
        btnLocaliser.setOnClickListener(v -> {
            Uri geo = Uri.parse("geo:" + latitude + "," + longitude
                    + "?q=" + latitude + "," + longitude + "(" + Uri.encode(nom) + ")");
            Intent map = new Intent(Intent.ACTION_VIEW, geo);
            lancerAction(map);
        });

        // 11 - Bouton devis: y7el l'appli mta3 l mail b message 7adher
        btnDevis.setOnClickListener(v -> {
            String objet = "Demande de devis - " + specialite;
            String corps = "Bonjour " + nom + ",\n\n"
                    + "Je souhaite obtenir un devis pour une intervention en "
                    + specialite + ".\n\n"
                    + "Cordialement,\n"
                    + "Sara Ayari"; // 12 - L signature: l esm w l la9ab kamlin
            Intent mail = new Intent(Intent.ACTION_SENDTO);
            mail.setData(Uri.parse("mailto:"));
            mail.putExtra(Intent.EXTRA_EMAIL, new String[]{email});
            mail.putExtra(Intent.EXTRA_SUBJECT, objet);
            mail.putExtra(Intent.EXTRA_TEXT, corps);
            lancerAction(mail);
        });
    }

    // 13 - Fonction commune: nthabtou ken famma appli tnajem ta3mel l'action 9bal startActivity
    private void lancerAction(Intent intent) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            // 14 - Ma famma 7atta appli: naffichiw Toast lel utilisateur
            Toast.makeText(this,
                    "Aucune application compatible n'est disponible pour cette action",
                    Toast.LENGTH_LONG).show();
        }
    }
}