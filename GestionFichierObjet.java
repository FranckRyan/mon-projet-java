// classe pour la sérialisation des objets utilisé pour ObjectOutputStream et ObjectInputStream
package persistance;

import java.io.*;

public class GestionFichierObjet {

    // Écriture dans un fichier .dat
    public static void ecrireObjet(String chemin, Object objet) {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(chemin))) {

            oos.writeObject(objet);

        } catch (IOException e) {
            System.err.println("Erreur écriture fichier : " + e.getMessage());
        }
    }

    // Lecture depuis un fichier .dat 
    public static Object lireObjet(String chemin) {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(chemin))) {

            return ois.readObject();

        } catch (IOException | ClassNotFoundException e) {
            return null; // fichier inexistant ou vide
        }
    }
}
