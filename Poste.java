// classe Poste
package model.organisation;

import java.io.Serializable;

public class Poste implements Serializable {

    private static final long serialVersionUID = 1L;

    private String role;         
    private String responsabilite;
    private double salaireBase;

    public Poste(String role, String responsabilite, double salaireBase) {
        this.role = role;
        this.responsabilite = responsabilite;
        this.salaireBase = salaireBase;
    }

    // ----- Getters et Setters -----
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getResponsabilite() { return responsabilite; }
    public void setResponsabilite(String responsabilite) { this.responsabilite = responsabilite; }

    public double getSalaireBase() { return salaireBase; }
    public void setSalaireBase(double salaireBase) { this.salaireBase = salaireBase; }

    @Override
    public String toString() {
        return role; // pour l'affichage direct dans ComboBox
    }
}
