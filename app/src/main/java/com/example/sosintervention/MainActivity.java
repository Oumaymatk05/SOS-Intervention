package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Expert> tousLesExperts; //liste feha les experts lkol (ma tetbadalch)
    private ArrayList<Expert> expertsAffiches; //liste feha les experts eli dhahrin (tetbadel bel filtre)
    private ExpertAdapter adapter; //adapter: lien bin les donnees wel listview

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); //nafichiw el interface mte3na (activityMain)

        CheckBox checkDispo = findViewById(R.id.checkDispo); //checkbox mel interface
        ListView listExperts = findViewById(R.id.listExperts); //liste view mel interface

        //N3abbiw el liste bel les experts
        tousLesExperts = ExpertData.getExperts(); //les experts lkol
        expertsAffiches = new ArrayList<>(tousLesExperts); //nasn3ou copie mel liste bech matdhi3ch
        adapter = new ExpertAdapter(this, expertsAffiches); //sna3na el adapter
        listExperts.setAdapter(adapter); //rbatna l adapter bel liste

        // ki el case tetbaddel n3aytou filtrer (coche = true wala false)
        checkDispo.setOnCheckedChangeListener((bouton, coche) -> filtrer(coche));

        // ki nenzlou 3la star nab3thou el position mte3ou
        listExperts.setOnItemClickListener((parent, view, position, id) ->
                ouvrirDetails(position));

        //Ken el case deja cochée (ba3d rotation)
        listExperts.post(() -> filtrer(checkDispo.isChecked()));
    }

    // methode tfiltri el liste 7asb el case
    private void filtrer(boolean disponiblesSeulement) {
        expertsAffiches.clear();
        for (Expert expert : tousLesExperts) { //na3mlpou parcours ala les experts lkol
            if (!disponiblesSeulement || expert.isEstDisponible()) {
                expertsAffiches.add(expert); // nzidouh lel liste el dhahra
            }
        }
        // n9oulou lel adapter el données tbaddlou, 3awed affichi
        adapter.notifyDataSetChanged();
    }

    // methode t7ell el page mta3 el details
    private void ouvrirDetails(int position) {
        Expert expert = expertsAffiches.get(position); // njibou el expert eli khtarneh
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra("AB_EXPERT_NOM", expert.getNom()); //esm el expert
        intent.putExtra("AB_EXPERT_SPECIALITE", expert.getSpecialite()); //specialité
        intent.putExtra("AB_EXPERT_TARIF", expert.getTarifHoraire()); // nab3thou el tarif
        intent.putExtra("AB_EXPERT_TELEPHONE", expert.getTelephone()); // nab3thou el tel
        intent.putExtra("AB_EXPERT_EMAIL", expert.getEmail()); // nab3thou el mail
        intent.putExtra("AB_EXPERT_LATITUDE", expert.getLatitude()); // nab3thou el lattitude
        intent.putExtra("AB_EXPERT_LONGITUDE", expert.getLongitude()); // nab3thou el longitude
        intent.putExtra("AB_EXPERT_DISPONIBLE", expert.isEstDisponible()); // nab3thou el disponibilite
        intent.putExtra("AB_EXPERT_ICONE", expert.getIconeResId()); // nab3thou el icone
        intent.putExtra("AB_EXPERT_POSITION", position); // nab3thou el position
        intent.putExtra("AB_EXPERT_TOTAL", expertsAffiches.size()); // nab3thou 9addeh men expert dhaher
        startActivity(intent); // n7ellou DetailActivity
    }
}