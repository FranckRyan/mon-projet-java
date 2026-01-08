// classe enfant manager
package model.employe;

import exception.EmployeException;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import model.authentification.Authentifiable;
import model.organisation.IPoste;
import dao.EmployeDAO;

public class Manager extends Employe implements Authentifiable, IPoste {

    private String nomUtilisateur;
    private String motDePasse;
    private List<String> equipeMatricules = new ArrayList<>();

    private LocalDate dateNaissance;

 
    public Manager(
            String matricule,
            String nom,
            String prenom,
            LocalDate dateNaissance,
            String sexe,
            double salaire,
            String nomUtilisateur,
            String motDePasse,
            List<String> matricules
    ) throws EmployeException {

        super(
            matricule,
            nom,
            prenom,
            calculerAge(dateNaissance), 
            sexe,
            salaire
        );

        this.dateNaissance = dateNaissance;
        this.nomUtilisateur = nomUtilisateur;
        this.motDePasse = motDePasse;
        this.equipeMatricules = matricules;
    }

    // fonction pour calculer l'age d'un employe en fonction de la date de naissance
    private static int calculerAge(LocalDate dateNaissance) {
        return Period.between(dateNaissance, LocalDate.now()).getYears();
    }

    // fonction d'authentifiaction du manager
    @Override
    public boolean verifierMotDePasse(String mdp) {
        return motDePasse.equals(mdp);
    }

    // role
    @Override
    public String getRole() {
        return "MANAGER";
    }

    // fonction implenté depuis IPoste
    @Override
    public String genererRapport() {
        return "Rapport généré par le manager " + getNom();
    }

    @Override
    public void assignerTache(Employe employe, String tache) {
        System.out.println(
            "Le manager " + getNom() +
            " assigne la tâche '" + tache +
            "' à l'employé " + employe.getNom()
        );
    }


    /*public List<String> getEquipe() {
        return equipeMatricules;
    }

    public void setEquipe(List<String> equipe) {
        this.equipeMatricules = equipe;
    }*/


    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public String getNomUtilisateur() {
        return nomUtilisateur;
    }

    public void setNomUtilisateur(String nomUtilisateur) {
        this.nomUtilisateur = nomUtilisateur;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }


    public void setEquipeMatricules(List<String> matricules) {
        this.equipeMatricules = matricules;
    }


    // equipe du manager
    public List<String> getEquipeMatricules() {
        return equipeMatricules;
    }


    // pour afficher l'equipe du manager
    public List<Employe> getEquipeEmployes() {
        return EmployeDAO.chargerParMatricules(equipeMatricules);
    }



    // equipe du manager pour la modification
    public void ajouterMembreEquipe(String matricule) {
        if (equipeMatricules == null) {
            equipeMatricules = new ArrayList<>();
        }
        if (!equipeMatricules.contains(matricule)) {
            equipeMatricules.add(matricule);
        }
    }

    public void ajouterMembresEquipe(List<String> matricules) {
        if (equipeMatricules == null) {
            equipeMatricules = new ArrayList<>();
        }
        for (String m : matricules) {
            ajouterMembreEquipe(m);
        }
    }






}
