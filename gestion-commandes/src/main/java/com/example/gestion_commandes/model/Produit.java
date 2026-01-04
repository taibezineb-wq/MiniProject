package com.example.gestion_commandes.model;

public class Produit {

    private Long id;
    private String nom;
    private String descr;
    private double prix;
    private Integer quantite;
    private byte[] image;


    public boolean isDisponible() {
        return quantite != null && quantite > 0;
    }

   
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescr() { return descr; }
    public void setDescr(String descr) { this.descr = descr; }

    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }

    public Integer getQuantite() { return quantite; }
    public void setQuantite(Integer quantite) { this.quantite = quantite; }

    public byte[] getImage() { return image; }
    public void setImage(byte[] image) { this.image = image; }
}
