// fichier pour la gestion des comptes
package persistance;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import model.authentification.CompteUtilisateur;


public class GestionCompte{

    private static final String CHEMIN_FICHIER = "data/comptes.dat";

   // charger tous les comptes depuis le fichiers comptes.dat
    public static List<CompteUtilisateur> chargerComptes() {
        List<CompteUtilisateur> comptes = new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(CHEMIN_FICHIER))) {
            comptes = (List<CompteUtilisateur>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("Fichier comptes.dat non trouvé, création d'une liste vide");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return comptes;
    }

    // verifie si le login est correct
    public static CompteUtilisateur verifierLogin(List<CompteUtilisateur> comptes, String username, String password){
        for(CompteUtilisateur compte : comptes){
            if(compte.getNomUtilisateur().equals(username) && compte.verifierMotDePasse(password)){
                return compte;
            }
        }
        return null; // login incorrect
    }

    // sauvegarder la listes des comptes dans compte.doublet
    public static void sauvegarderComptes(List<CompteUtilisateur> comptes) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(CHEMIN_FICHIER))) {
            oos.writeObject(comptes);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
