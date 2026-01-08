// classe abstraite employe
package model.employe;

import exception.EmployeException;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.Period;
import model.organisation.Contrat;
import model.organisation.Departement;
import model.organisation.Poste;

public abstract class Employe implements Serializable {

    private static final long serialVersionUID = 1L;

    protected String matricule;
    protected String nom;
    protected String prenom;
    protected int age;
    protected String sexe ;
    protected double salaire;
    protected String email;
    protected String telephone;
    protected String adresseResidence;
    protected LocalDate dateNaissance;
    protected String etatCivil;
    protected String nationalite;
    protected Departement departement;
    protected Poste poste;
    protected Contrat contrat;
    protected String photoPath;

    // Attributs pour login
    protected String nomUtilisateur;
    protected String motDePasse;

    // Constructeur
    // Constructeur sans login
    public Employe(String matricule, String nom, String prenom, int age, String sexe ,double salaire) throws EmployeException {

        if(age <= 0) throw new EmployeException("L'âge doit être positif");
        if(salaire < 0) throw new EmployeException("Le salaire ne peut pas être négatif");

        this.matricule = matricule;
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.sexe = sexe ;
        this.salaire = salaire;
    }


    // Getters 

    public String getMatricule() { return matricule; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public int getAge() { return age; }
    public double getSalaire() { return salaire; }
    public String getNomUtilisateur() { return nomUtilisateur; }
    public String getMotDePasse() { return motDePasse; }
    public Poste getPoste() { return poste; }
    public Departement getDepartement() { return departement; }
    public Contrat getContrat() { return contrat; }
    public String getTelephone() { return telephone; }
    public String getEmail() { return email; }
    public String getNationalite() { return nationalite; }
    public String getEtatCivil() { return etatCivil; }
    public String getPhoto() { return photoPath; }
    public LocalDate getDateNaissance() { return dateNaissance; }
    public String getSexe() { return sexe; }
    public String getAdresse() { return adresseResidence; }

    public String getNomComplet() {
        return nom + " " + prenom;
    }
 

  

    // Méthodes abstraites ou spécifiques aux enfants
    public abstract String getRole(); // Admin, RH, Manager






    // setters
    public void setMatricule(String matricule) { this.matricule = matricule; }
    public void setNom(String nom) { this.nom = nom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public void setAge(int age) { this.age = age; }
    public void setSexe(String sexe) {this.sexe = sexe;}
    public void setSalaire(double salaire) { this.salaire = salaire; }
    public void setNomUtilisateur(String nomUtilisateur) { this.nomUtilisateur = nomUtilisateur; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }
    public void setPoste(Poste poste) { this.poste = poste; }
    public void setDepartement(Departement departement) { this.departement = departement; }
    public void setContrat(Contrat contrat) { this.contrat = contrat; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public void setEmail(String email) { this.email = email; }
    public void setNationalite(String nationalite) { this.nationalite = nationalite; }
    public void setEtatCivil(String etatCivil) { this.etatCivil = etatCivil; }
    public void setAdresse(String adresseResidence) { this.adresseResidence = adresseResidence; }
    //public void setDateNaissance(LocalDate dateNaissance) { this.dateNaissance = dateNaissance; }
    public void setPhoto(String photoPath) { this.photoPath = photoPath; }
    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
        this.age = Period.between(dateNaissance, LocalDate.now()).getYears();
    }

}
