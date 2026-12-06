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

    // 1 - مفاتيح البيانات (يجب أن تطابق ما ترسله MainActivity)
    public static final String KEY_NOM = "AS_EXPERT_NOM";
    public static final String KEY_SPECIALITE = "AS_EXPERT_SPECIALITE";
    public static final String KEY_TARIF = "AS_EXPERT_TARIF";
    public static final String KEY_TEL = "AS_EXPERT_TELEPHONE";
    public static final String KEY_EMAIL = "AS_EXPERT_EMAIL";
    public static final String KEY_LAT = "AS_EXPERT_LATITUDE";
    public static final String KEY_LON = "AS_EXPERT_LONGITUDE";
    public static final String KEY_DISPO = "AS_EXPERT_DISPONIBLE";
    public static final String KEY_ICONE = "AS_EXPERT_ICONE";
    public static final String KEY_POSITION = "AS_EXPERT_POSITION";
    public static final String KEY_TOTAL = "AS_EXPERT_TOTAL";

    // 2 - متغيرات لحفظ بيانات الخبير
    private String nom, specialite, telephone, email;
    private double tarif, latitude, longitude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // 3 - ربط عناصر الواجهة بالكود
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

        // 4 - استرجاع البيانات المرسلة من MainActivity
        Intent intent = getIntent();
        nom = intent.getStringExtra(KEY_NOM);
        specialite = intent.getStringExtra(KEY_SPECIALITE);
        tarif = intent.getDoubleExtra(KEY_TARIF, 0);
        telephone = intent.getStringExtra(KEY_TEL);
        email = intent.getStringExtra(KEY_EMAIL);
        latitude = intent.getDoubleExtra(KEY_LAT, 0);
        longitude = intent.getDoubleExtra(KEY_LON, 0);
        boolean dispo = intent.getBooleanExtra(KEY_DISPO, false);
        int iconeResId = intent.getIntExtra(KEY_ICONE, 0);
        int position = intent.getIntExtra(KEY_POSITION, 0);
        int total = intent.getIntExtra(KEY_TOTAL, 0);

        // 5 - عرض الملف الشخصي الكامل للخبير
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
            tvDispo.setTextColor(0xFF2E7D32); // 6 - أخضر إذا كان متاحًا
        } else {
            tvDispo.setText("Indisponible");
            tvDispo.setTextColor(0xFFC62828); // 7 - أحمر إذا كان غير متاح
        }

        // 8 - عرض الترتيب (الموضع يبدأ من 0 لذلك نضيف 1)
        tvRang.setText("Intervenant n°" + (position + 1) + " sur " + total);

        // 9 - زر الاتصال: فتح لوحة الاتصال بالرقم
        btnAppeler.setOnClickListener(v -> {
            Intent dial = new Intent(Intent.ACTION_DIAL);
            dial.setData(Uri.parse("tel:" + telephone));
            lancerAction(dial);
        });

        // 10 - زر تحديد الموقع: فتح الخريطة بإحداثيات الخبير
        btnLocaliser.setOnClickListener(v -> {
            Uri geo = Uri.parse("geo:" + latitude + "," + longitude
                    + "?q=" + latitude + "," + longitude + "(" + Uri.encode(nom) + ")");
            Intent map = new Intent(Intent.ACTION_VIEW, geo);
            lancerAction(map);
        });

        // 11 - زر طلب عرض سعر: فتح تطبيق البريد برسالة جاهزة
        btnDevis.setOnClickListener(v -> {
            String objet = "Demande de devis - " + specialite;
            String corps = "Bonjour " + nom + ",\n\n"
                    + "Je souhaite obtenir un devis pour une intervention en "
                    + specialite + ".\n\n"
                    + "Cordialement,\n"
                    + "Sara Ayari"; // 12 - التوقيع: الاسم واللقب الكاملين
            Intent mail = new Intent(Intent.ACTION_SENDTO);
            mail.setData(Uri.parse("mailto:"));
            mail.putExtra(Intent.EXTRA_EMAIL, new String[]{email});
            mail.putExtra(Intent.EXTRA_SUBJECT, objet);
            mail.putExtra(Intent.EXTRA_TEXT, corps);
            lancerAction(mail);
        });
    }

    // 13 - دالة مشتركة: التحقق من وجود تطبيق مناسب قبل startActivity
    private void lancerAction(Intent intent) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            // 14 - لا يوجد تطبيق مناسب: عرض رسالة Toast للمستخدم
            Toast.makeText(this,
                    "Aucune application compatible n'est disponible pour cette action",
                    Toast.LENGTH_LONG).show();
        }
    }
}