package com.estn.dao;

import java.sql.Date;

public class Employe {
    private int id;
    private String nom;
    private String prenom;
    private double salaire;
    private Date embauche;
    
    public Employe() {}
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public String getPrenom() {
        return prenom;
    }
    
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    
    public double getSalaire() {
        return salaire;
    }
    
    public void setSalaire(double salaire) {
        this.salaire = salaire;
    }
    
    public Date getEmbauche() {
        return embauche;
    }
    
    public void setEmbauche(Date embauche) {
        this.embauche = embauche;
    }
}