// fichier dao qui permet l'interaction avec le fichier employes.dat
package dao;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import model.employe.DepartEmploye;
import model.employe.Employe;
import model.employe.Manager;
import model.organisation.Departement;

public class EmployeDAO {

    private static final String FICHIER = "data/employes.dat";
    
    // fonction pour charger tous les employes depuis le fihier
    public static List<Employe> charger() {
        File f = new File(FICHIER);
        if (!f.exists()) return new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            return (List<Employe>) ois.readObject();
        } catch (Exception e) {
            //System.err.println("ERREUR CHARGEMENT : " + e.getMessage());
            e.printStackTrace();

            return new ArrayList<>();
        }
    }

    // fonction pour stocker les employes dans le fihcier 
    public static void ajouter(Employe emp) {
        emp.setMatricule(genererMatricule());
        List<Employe> employes = charger();
        employes.add(emp);
        sauvegarder(employes);
    }

    // fonction qui enregistre la modification d'un employe
    public static void modifier(Employe e) {
        List<Employe> employes = charger();
        for (int i = 0; i < employes.size(); i++) {
            if (employes.get(i).getMatricule().equals(e.getMatricule())) {
                employes.set(i, e);
                break;
            }
        }
        sauvegarder(employes);
    }


   


    public static void supprimer(String matricule) {
          // ici , lorsque on supprime un emplye , on ajoute cet employe dans le fichier de depart.dat
        DepartEmployeDAO.ajouter(
            new DepartEmploye(matricule, LocalDate.now())
        );

        List<Employe> employes = charger();
        employes.removeIf(e -> e.getMatricule().equals(matricule));
        sauvegarder(employes);
        
        

    }

    private static void sauvegarder(List<Employe> employes) {
        new File("data").mkdirs();

        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FICHIER))) {
            oos.writeObject(employes);
        } catch (Exception e) {
            System.err.println("ERREUR SAUVEGARDE : " + e.getMessage());
        }
    }





    // fonction pour charger tous les managers parmi les employes
    public static List<Employe> chargerManagers() {

        List<Employe> managers = new ArrayList<>();

        for (Employe e : charger()) {
            if (e instanceof Manager) {
                managers.add(e);
            }
        }
        return managers;
    }





    public static List<Employe> chargerParMatricules(List<String> matricules) {
        List<Employe> resultat = new ArrayList<>();

        for (Employe e : charger()) {
            if (matricules.contains(e.getMatricule())) {
                resultat.add(e);
            }
        }
        return resultat;
    }


    // fonction pour générer le matricule lorsque on créé un employe

    public static String genererMatricule() {
        List<Employe> employes = charger(); // récupère tous les employés
        int dernierNumero = 0;

        for (Employe e : employes) {
            String mat = e.getMatricule(); // EMP001
            if (mat != null && mat.startsWith("EMP")) {
                try {
                    int num = Integer.parseInt(mat.substring(3)); // récupère "001"
                    if (num > dernierNumero) dernierNumero = num;
                } catch (NumberFormatException ex) {
                    // ignorer si ça ne parse pas
                }
            }
        }

        int nouveauNum = dernierNumero + 1;
        return String.format("EMP%03d", nouveauNum); // EMP001, EMP002, etc.
    }



    // fonction pour charger les employes par departement
    public static List<Employe> chargerParDepartement(Departement dep) {
        List<Employe> result = new ArrayList<>();

        for (Employe e : charger()) {
            if (e.getDepartement() != null &&
                e.getDepartement().getNom().equals(dep.getNom())) {
                result.add(e);
            }
        }
        return result;
    }



    // fonction pour compter les employes par departement
   public static int compterParDepartement(Departement dep) {
        int count = 0;
        for (Employe e : charger()) {
            if (e.getDepartement() != null &&
                e.getDepartement().getNom().equals(dep.getNom())) {
                count++;
            }
        }
        return count;
    }




    // fonction pour calculer la masse salariale de l'entreprise
    public static double calculerMasseSalariale() {
        double total = 0;

        for (Employe e : charger()) {
            total += e.getSalaire();
        }

        return total;
    }

    // fonction pour calculer le salaire moyen des employes de l'entrprise
    public static double calculerSalaireMoyen()
    {
        return calculerMasseSalariale() / charger().size() ;
    }

    public static int calculerAgeMoyen()
    {
        int sommeAge = 0 ;
        for (Employe e : charger())
        {
            sommeAge += e.getAge() ;
        }
        return sommeAge / charger().size();
    }




    // fonction pour les statistiques par departement
    public static Map<String, Integer> statsParDepartement() {

        Map<String, Integer> stats = new HashMap<>();

        for (Employe e : charger()) {
            if (e.getDepartement() != null) {
                String nomDep = e.getDepartement().getNom();
                stats.put(nomDep, stats.getOrDefault(nomDep, 0) + 1);
            }
        }

        return stats;
    }


    // fonction pour les statistique par genre
    public static Map<String, Integer> statsParGenre() {
        Map<String, Integer> stats = new HashMap<>();

        for (Employe e : charger()) {
            String sexe = e.getSexe(); // "Homme" / "Femme"
            stats.put(sexe, stats.getOrDefault(sexe, 0) + 1);
        }

        return stats;
    }


    // fonction pour les statistique par contrat
    public static Map<String, Integer> statsParContrat() {
        return charger().stream()
            .filter(e -> e.getContrat() != null)
            .collect(
                Collectors.groupingBy(
                    e -> e.getContrat().getType(),
                    Collectors.summingInt(e -> 1)
                )
            );
    }








    




    










    
}


