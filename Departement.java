// classe departement
package model.organisation;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import model.employe.Employe;

public class Departement implements Serializable {

    private static final long serialVersionUID = 1L;

    private String nom;
    private String responsable;          // ComboBox de managers disponibles
    private List<Employe> employes;       // Liste des employés du département
    private String description;

    public Departement(String nom, String responsable, String description) {
        this.nom = nom;
        this.responsable = responsable;
        this.description = description;
        this.employes = new ArrayList<>();
    }

    // ----- Getters et Setters -----
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getResponsable() { return responsable; }
    public void setResponsable(String responsable) { this.responsable = responsable; }

    public List<Employe> getEmployes() { return employes; }
    public void setEmployes(List<Employe> employes) { this.employes = employes; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return nom; // pour l'affichage dans ComboBox
    }
}
