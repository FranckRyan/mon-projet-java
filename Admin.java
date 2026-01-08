// classe enfant admin
package model.employe;

import exception.EmployeException;
import java.io.Serializable;
import model.authentification.Authentifiable;


public class Admin extends Employe implements Authentifiable, Serializable {

    private static final long serialVersionUID = 1L;

    private String nomUtilisateur; 
    private String motDePasse;     

    public Admin(String matricule, String nom, String prenom, int age, String sexe , double salaire,
                 String nomUtilisateur, String motDePasse) throws EmployeException {
        super(matricule, nom, prenom, age, sexe ,  salaire); 
        this.nomUtilisateur = nomUtilisateur;
        this.motDePasse = motDePasse;
    }

   
    @Override
    public String getRole() {
        return "ADMIN"; // rôle de l'employé
    }

   
    @Override
    public boolean verifierMotDePasse(String mdp) {
        return motDePasse.equals(mdp);
    }

    public String getNomUtilisateur() { return nomUtilisateur; }
    public void setNomUtilisateur(String nomUtilisateur) { this.nomUtilisateur = nomUtilisateur; }

    public String getMotDePasse() { return motDePasse; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }
}
