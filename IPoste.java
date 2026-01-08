// interface IPoste
package model.organisation;

import model.employe.Employe;

public interface IPoste {

    String genererRapport();

    void assignerTache(Employe employe, String tache);
}
