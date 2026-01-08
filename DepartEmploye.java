// class qui parmet de definir le depart d'un employe
package model.employe;

import java.io.Serializable;
import java.time.LocalDate;

public class DepartEmploye implements Serializable {

    private String matricule;
    private LocalDate dateDepart;

    public DepartEmploye(String matricule, LocalDate dateDepart) {
        this.matricule = matricule;
        this.dateDepart = dateDepart;
    }

    public String getMatricule() {
        return matricule;
    }

    public LocalDate getDateDepart() {
        return dateDepart;
    }
}
