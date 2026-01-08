// fichier dao qui defini les fonctions pour charger et stocker les departements dans le fichiers departements.dat
package dao;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import model.organisation.Departement;

public class DepartementDAO {

    private static final String FICHIER = "departements.dat";

    // methode qui permet de charger les departements depuis le fichier et retourne une liste
    public static List<Departement> charger() {
        List<Departement> list = new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FICHIER))) {
            Object obj;
            while (true) {
                try {
                    obj = ois.readObject();
                    if (obj instanceof Departement) {
                        list.add((Departement) obj);
                    }
                } catch (EOFException ex) {
                    break;
                }
            }
        } catch (FileNotFoundException e) {
            // fichier inexistant = liste vide
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // fichier qui permet de stocker les departements dans le fichier
    public static void sauvegarder(List<Departement> list) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FICHIER))) {
            for (Departement d : list) {
                oos.writeObject(d);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
