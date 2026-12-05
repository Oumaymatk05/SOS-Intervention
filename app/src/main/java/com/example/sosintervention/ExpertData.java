package com.example.sosintervention;

import java.util.ArrayList;

// 1. Classe fiha la liste mta3 les experts
public class ExpertData {

    // 2. Trajja3 ArrayList fiha 12 experts
    public static ArrayList<Expert> getExperts() {
        ArrayList<Expert> liste = new ArrayList<>();

        liste.add(new Expert("Ali Ben Salah", "Plombier", 40, "+21620000001", "ali@example.com", 36.8065, 10.1815, true, R.drawable.ic_plomberie));
        liste.add(new Expert("Sami Trabelsi", "Serrurier", 60, "+21620000002", "sami@example.com", 36.8625, 10.1956, false, R.drawable.ic_serrure));
        liste.add(new Expert("Mouna Gharbi", "Réparateur Telecom", 55, "+21620000003", "mouna@example.com", 36.8782, 10.3247, true, R.drawable.ic_telecom));
        liste.add(new Expert("Karim Jlassi", "Réparateur de machine à café", 35, "+21620000004", "karim@example.com", 36.8434, 10.2433, false, R.drawable.ic_cafe));
        liste.add(new Expert("Hela Mansour", "Électricien", 50, "+21620000005", "hela@example.com", 36.7538, 10.2188, false, R.drawable.ic_electricite));
        liste.add(new Expert("Walid Chaabane", "Climatisation", 70, "+21620000006", "walid@example.com", 36.8665, 10.1647, false, R.drawable.ic_clim));
        liste.add(new Expert("Nizar Ayari", "Menuisier", 45, "+21620000007", "nizar@example.com", 36.8092, 10.0963, true, R.drawable.ic_menuiserie));
        liste.add(new Expert("Ines Bouazizi", "Électroménager", 48, "+21620000008", "ines@example.com", 35.8256, 10.6369, true, R.drawable.ic_electromenager));
        liste.add(new Expert("Mehdi Karray", "Plombier", 65, "+21620000009", "mehdi@example.com", 34.7406, 10.7603, false, R.drawable.ic_plomberie));
        liste.add(new Expert("Rim Haddad", "Serrurier", 30, "+21620000010", "rim@example.com", 36.4561, 10.7376, true, R.drawable.ic_serrure));
        liste.add(new Expert("Youssef Hamdi", "Électricien", 80, "+21620000011", "youssef@example.com", 37.2744, 9.8739, true, R.drawable.ic_electricite));
        liste.add(new Expert("Salma Dridi", "Réparateur Telecom", 42, "+21620000012", "salma@example.com", 35.6781, 10.0963, false, R.drawable.ic_telecom));

        return liste;
    }
}
