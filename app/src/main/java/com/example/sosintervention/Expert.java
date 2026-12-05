package com.example.sosintervention;

// 1. Classe Expert : fiha les informations mta3 kol expert
public class Expert {

    // 2. Les attributs (private bech n7amiwhom)
    private String nom;
    private String specialite;
    private double tarifHoraire; // b dinar (DT)
    private String telephone;
    private String email;
    private double latitude;
    private double longitude;
    private boolean estDisponible;
    private int iconeResId; // l'icône men drawable

    // 3. Constructeur : ya3mel expert jdid
    public Expert(String nom, String specialite, double tarifHoraire,
                  String telephone, String email,
                  double latitude, double longitude,
                  boolean estDisponible, int iconeResId) {
        this.nom = nom;
        this.specialite = specialite;
        this.tarifHoraire = tarifHoraire;
        this.telephone = telephone;
        this.email = email;
        this.latitude = latitude;
        this.longitude = longitude;
        this.estDisponible = estDisponible;
        this.iconeResId = iconeResId;
    }

    // 4. Getters : bech na9raw les valeurs
    public String getNom() { return nom; }
    public String getSpecialite() { return specialite; }
    public double getTarifHoraire() { return tarifHoraire; }
    public String getTelephone() { return telephone; }
    public String getEmail() { return email; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public boolean isEstDisponible() { return estDisponible; }
    public int getIconeResId() { return iconeResId; }

    // 5. Setter : la disponibilité tnajem tetbadel
    public void setEstDisponible(boolean estDisponible) {
        this.estDisponible = estDisponible;
    }
}