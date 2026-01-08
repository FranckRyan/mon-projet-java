package persistance;

import java.util.ArrayList;
import java.util.List;
import model.organisation.Poste;

// Gestion des postes (chargement / sauvegarde)

public class PosteRepository {

    private static final String FICHIER = "data/postes.dat";

    // Charger la liste des postes
    @SuppressWarnings("unchecked")
    public static List<Poste> chargerPostes() {
        Object obj = GestionFichierObjet.lireObjet(FICHIER);
        if (obj != null) {
            return (List<Poste>) obj;
        }
        return new ArrayList<>();
    }

    // Sauvegarder la liste des postes
    public static void sauvegarderPostes(List<Poste> postes) {
        GestionFichierObjet.ecrireObjet(FICHIER, postes);
    }
}
