// classe enfant technicien
package model.employe;

import exception.EmployeException;
import java.time.LocalDate;
import model.organisation.Contrat;
import model.organisation.Departement;
import model.organisation.Poste;


public class Technicien extends Employe {

    private String specialite; // spécialité du technicien

    public Technicien(String matricule, String nom, String prenom, LocalDate dateNaissance, String sexe ,
                      Contrat contrat, Departement departement, Poste poste, String specialite) 
                      throws EmployeException {
        super(matricule, nom, prenom, calculateAge(dateNaissance), sexe ,
              calculateSalaire(contrat, poste));
        this.dateNaissance = dateNaissance;
        this.contrat = contrat;
        this.departement = departement;
        this.poste = poste;
        this.specialite = specialite;
    }

    // ----- Calcul de l'âge à partir de la date de naissance -----
    private static int calculateAge(LocalDate dateNaissance) {
        return LocalDate.now().getYear() - dateNaissance.getYear();
    }

    // ----- Calcul du salaire à partir du poste et du contrat -----
    private static double calculateSalaire(Contrat contrat, Poste poste) {
        return contrat.getSalaire() + poste.getSalaireBase();
    }

    @Override
    public String getRole() {
        return "TECHNICIEN";
    }

    // ----- Getters et Setters -----
    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }
}
