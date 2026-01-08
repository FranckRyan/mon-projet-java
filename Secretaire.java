// classe enfant secretaire
package model.employe;

import exception.EmployeException;
import java.time.LocalDate;
import model.organisation.Contrat;
import model.organisation.Departement;
import model.organisation.Poste;

public class Secretaire extends Employe {

    public Secretaire(String matricule, String nom, String prenom, LocalDate dateNaissance, String sexe ,
                      Contrat contrat, Departement departement, Poste poste) throws EmployeException {
        super(matricule, nom, prenom, calculateAge(dateNaissance), sexe ,
              calculateSalaire(contrat, poste));
        this.dateNaissance = dateNaissance;
        this.contrat = contrat;
        this.departement = departement;
        this.poste = poste;
    }

    private static int calculateAge(LocalDate dateNaissance) {
        return LocalDate.now().getYear() - dateNaissance.getYear();
    }

    private static double calculateSalaire(Contrat contrat, Poste poste) {
        return contrat.getSalaire() + poste.getSalaireBase();
    }

    @Override
    public String getRole() {
        return "SECRETAIRE";
    }
}
