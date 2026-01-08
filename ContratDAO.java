// fichier qui defini le code (fonction) pour charger et stocker les contrats depuis le fichier contrats.dat
package dao;   

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import model.organisation.Contrat;

public class ContratDAO {

    private static final String FILE_PATH = "contrats.dat";

    // fonction qui charge les contrat depuis le fichier et retourne ces contrat dans une liste
    public static List<Contrat> charger() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_PATH))) {
            return (List<Contrat>) ois.readObject();
        } catch (FileNotFoundException e) {
            return new ArrayList<>(); // pas de fichier :  liste vide
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // methoode qui sauvegarde les contrats dans le fichiers
    public static void sauvegarder(List<Contrat> contrats) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(contrats);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
