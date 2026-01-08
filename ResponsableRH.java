// classe enfant responsable rh
package model.employe;

import exception.EmployeException;
import model.authentification.Authentifiable;

public class ResponsableRH extends Employe implements Authentifiable {

    private String nomUtilisateur;
    private String motDePasse;

    public ResponsableRH(String matricule, String nom, String prenom, int age, String sexe , double salaire,
                         String nomUtilisateur, String motDePasse) throws EmployeException {
        super(matricule, nom, prenom, age, sexe, salaire); // vérification déjà faite
        this.nomUtilisateur = nomUtilisateur;
        this.motDePasse = motDePasse;
    }

    // ----- Méthode abstraite héritée de Employe -----
    @Override
    public String getRole() {
        return "RESPONSABLE_RH";
    }

    // ----- Implémentation Authentifiable -----
    @Override
    public boolean verifierMotDePasse(String mdp) {
        return this.motDePasse.equals(mdp);
    }

    // ----- Getters et Setters -----
    public String getNomUtilisateur() { return nomUtilisateur; }
    public void setNomUtilisateur(String nomUtilisateur) { this.nomUtilisateur = nomUtilisateur; }

    public String getMotDePasse() { return motDePasse; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }
}
