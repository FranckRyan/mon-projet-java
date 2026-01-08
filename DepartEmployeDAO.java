// fichier dao qui permet d'analyser le turn over c'est a dire le pourcentage d'employesupprimé
package dao;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import model.employe.DepartEmploye;

public class DepartEmployeDAO {

    private static final String FICHIER = "data/departs.dat";

    // methode qui charge les employes supprimé depuis le fichiers et renvoi une liste
    public static List<DepartEmploye> charger() {
        File f = new File(FICHIER);
        if (!f.exists()) return new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            return (List<DepartEmploye>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    // ici , lorsque on supprime un employe, on ajoute cet employe dans le fihcier pour savoir les employes qui sont parti
    public static void ajouter(DepartEmploye depart) {
        List<DepartEmploye> departs = charger();
        departs.add(depart);
        sauvegarder(departs);
    }

    // ici , apres avoir ajouté l'employe supprimé dans la liste , on stocke le tout dans le fichier

    private static void sauvegarder(List<DepartEmploye> departs) {
        new File("data").mkdirs();
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FICHIER))) {
            oos.writeObject(departs);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
