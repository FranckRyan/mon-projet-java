// fichier qui defini la compte utilisateur (pour les administrateur ca permet de defni les identifiant de connexions)
package model.authentification;

import java.io.Serializable;

public class CompteUtilisateur implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nomUtilisateur;
    private String motDePasse;
    private String matriculeEmploye; // lien vers l'employé
    private String role; // ADMIN, RH, MANAGER
    private String photoPath;

    public CompteUtilisateur(String nomUtilisateur, String motDePasse, String matriculeEmploye, String role,String photoPath) {
        this.nomUtilisateur = nomUtilisateur;
        this.motDePasse = motDePasse;
        this.matriculeEmploye = matriculeEmploye;
        this.role = role;
        this.photoPath = photoPath;
    }

    public String getNomUtilisateur() {
        return nomUtilisateur;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public String getMatriculeEmploye() {
        return matriculeEmploye;
    }

    public String getRole() {
        return role;
    }

      public String getPhotoPath() {
        return photoPath;
    }

    public boolean verifierMotDePasse(String motDePasse) {
        return this.motDePasse.equals(motDePasse);
    }
}
