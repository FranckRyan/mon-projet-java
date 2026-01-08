// fichier pour l'authetification 
package model.authentification;

import java.io.Serializable;

public interface Authentifiable extends Serializable {

    // returne le nom de l'utilisateur pour la connexion
    String getNomUtilisateur();

    // retourne le mot de passe pour la connexion
    String getMotDePasse();

    
    // verifi si le mot de passe est correcte avec celui passé en parametre
    boolean verifierMotDePasse(String motDePasseMotClé);
    String getRole() ;
}
