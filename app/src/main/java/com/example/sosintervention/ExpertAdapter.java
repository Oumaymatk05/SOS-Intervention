package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

//  Adapter y3abbi kol star fel liste
public class ExpertAdapter extends ArrayAdapter<Expert> {
    public ExpertAdapter(Context context, ArrayList<Expert> experts) {
        super(context, 0, experts); // 0 5ater bech nchargiw el layout b yidina
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // Nasn3ou view jdida ken ma famech 9dima
        if (convertView == null) {
            // nasn3ou view jdida men item_expert.xml
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
        }

        //  Njibou el expert w el views
        Expert expert = getItem(position);
        ImageView img = convertView.findViewById(R.id.imgSpecialite);
        TextView tvNom = convertView.findViewById(R.id.tvNom);
        TextView tvSpecialite = convertView.findViewById(R.id.tvSpecialite);
        TextView tvTarif = convertView.findViewById(R.id.tvTarif);
        View pastille = convertView.findViewById(R.id.viewDisponibilite);

        //N7ottou les infos mtee el expert
        img.setImageResource(expert.getIconeResId());
        tvNom.setText(expert.getNom());
        tvSpecialite.setText(expert.getSpecialite());
        tvTarif.setText(expert.getTarifHoraire() + " DT/h");

        // test ala disponibilté: khadhra ken dispo, sinon hamra
        if (expert.isEstDisponible()) {
            pastille.setBackgroundResource(R.drawable.pastille_verte);
        } else {
            pastille.setBackgroundResource(R.drawable.pastille_rouge);
        }

        //Mouch disponible w tarif akther men 50
        if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50) {
            convertView.setBackgroundColor(Color.LTGRAY); //l font ywali gris clair
            tvTarif.setTextColor(Color.RED); //tarif ywali ahmer
            tvTarif.setPaintFlags(tvTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            // 7. Style 3adi
            convertView.setBackgroundColor(Color.TRANSPARENT); //narj3ou lstyle el aadi
            tvTarif.setTextColor(tvNom.getTextColors()); // loun lktiba kima el esm
            tvTarif.setPaintFlags(tvTarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }

        return convertView;
    }
}