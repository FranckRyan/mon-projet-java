// fichier dao pour l'interaction avec le fichier postes.dat
package dao;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import model.organisation.Poste;

public class PosteDAO {

    private static final String FICHIER = "data/postes.dat";
    // fonction pour charger les postes depuis le fichier
    public static List<Poste> charger() {
        List<Poste> postes = new ArrayList<>();

        File f = new File(FICHIER);
        if (!f.exists()) return postes;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            postes = (List<Poste>) ois.readObject();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return postes;
    }
    // fonction pour stocker les postes dans le fichier
    public static void sauvegarder(List<Poste> postes) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FICHIER))) {
            oos.writeObject(postes);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
