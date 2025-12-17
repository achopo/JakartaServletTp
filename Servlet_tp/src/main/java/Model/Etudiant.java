package Model;

import java.io.Serializable;

public class Etudiant implements Serializable {

    String CNE,Nom,Prenom,Filiere;

    public Etudiant() {
    }

    public Etudiant(String CNE, String nom, String prenom, String filiere) {
        this.CNE = CNE;
        Nom = nom;
        Prenom = prenom;
        Filiere = filiere;
    }

    public String getCNE() {
        return CNE;
    }

    public void setCNE(String CNE) {
        this.CNE = CNE;
    }

    public String getFiliere() {
        return Filiere;
    }

    public void setFiliere(String filiere) {
        Filiere = filiere;
    }

    public String getPrenom() {
        return Prenom;
    }

    public void setPrenom(String prenom) {
        Prenom = prenom;
    }

    public String getNom() {
        return Nom;
    }

    public void setNom(String nom) {
        Nom = nom;
    }

    @Override
    public String toString() {
        return "Etudiant{" +
                "CNE='" + CNE + '\'' +
                ", Nom='" + Nom + '\'' +
                ", Prenom='" + Prenom + '\'' +
                ", Filiere='" + Filiere + '\'' +
                '}';
    }
}
