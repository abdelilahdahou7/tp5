package org.example.entities;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

// Déclare cette classe comme une entité JPA (mappée à une table en base de données)
@Entity
public class Product {

    // Clé primaire avec auto-incrémentation
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Attributs du produit
    private String nom;
    private double prix;
    private int quantite;

    // Constructeur sans arguments (requis par JPA)
    public Product() {
    }

    // Constructeur avec arguments pour faciliter la création d'instances
    public Product(String nom, double prix, int quantite) {
        this.nom = nom;
        this.prix = prix;
        this.quantite = quantite;
    }

    // --- Getters et Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    // Redéfinition de la méthode toString pour un affichage clair
    @Override
    public String toString() {
        return "Product{"
                + "id=" + id + ", "
                + "nom='" + nom + "'"
                + ", prix=" + prix + ", "
                + "quantite=" + quantite + 
                '}';
    }
}
