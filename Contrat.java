// classe pour contrat
package model.organisation;

import java.io.Serializable;
import java.time.LocalDate;

public class Contrat implements Serializable {

    private static final long serialVersionUID = 1L;

    private String type;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private double salaire;

    public Contrat(String type, LocalDate dateDebut, LocalDate dateFin, double salaire) {
        this.type = type;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.salaire = salaire;
    }

    // ----- Getters et Setters -----
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }

    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }

    public double getSalaire() { return salaire; }
    public void setSalaire(double salaire) { this.salaire = salaire; }

    @Override
    public String toString() {
        return type + " (" + dateDebut + " - " + dateFin + ")";
    }
}
