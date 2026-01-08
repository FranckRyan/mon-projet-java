// interface pour le formulaire pour l'enregistrment des employes
package vue.admin.interfaces;

import dao.*;
import exception.EmployeException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;
import model.employe.*;
import model.organisation.*;
import vue.admin.interfaces.VueAccueilAdmin;
import vue.admin.FenetreAdmin;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


import javafx.scene.control.cell.PropertyValueFactory;


public class VueEmployeFormulaire extends VBox {

    // attributs personnelles
    private TextField tfNom;
    private TextField tfPrenom;
    private DatePicker dpNaissance;
    private ComboBox<String> cbSexe;
    private TextField tfAdresse;
    private TextField tfNationalite;
    private TextField tfTelephone;
    private TextField tfEmail;

    // attributs professionnels
    private ComboBox<Poste> cbPoste;
    private ComboBox<Contrat> cbContrat;
    private ComboBox<Departement> cbDepartement;
    private TextField tfSalaire;

    // photo
    private ImageView photoView;
    private File photoFile;

    // dynamique
    private TextField tfSpecialite = new TextField();
    private Button btnEquipe = new Button("Équipe");
    private List<Employe> equipeSelectionnee = new ArrayList<>();

    private FenetreAdmin fenetreAdmin;

    // CALLBACK POUR ENREGISTREMENT 
    private Consumer<Employe> onSaved; // callback appelé après sauvegarde
    private Employe employeModifie;    // pour savoir si on est en modification

    public void setOnSaved(Consumer<Employe> callback){
        this.onSaved = callback;
    }

    public VueEmployeFormulaire(FenetreAdmin fenetreAdmin) {
        this.fenetreAdmin = fenetreAdmin;

        setSpacing(25);
        setPadding(new Insets(20));
        setStyle("-fx-background-color: #F4F6F8;");

        String STYLE_CARD =
                "-fx-background-color: white;" +
                "-fx-background-radius: 12;" +
                "-fx-padding: 20;";

        DropShadow shadow = new DropShadow(10, Color.rgb(0, 0, 0, 0.15));

        // retour
        ImageView backIcon = new ImageView(new Image("file:resources/icons/arrow-circle-left.png"));
        backIcon.setFitWidth(40);
        backIcon.setFitHeight(40);

        StackPane btnRetour = new StackPane(backIcon);
        btnRetour.setCursor(Cursor.HAND);
        btnRetour.setOnMouseClicked(e ->
                fenetreAdmin.afficherInterface(new VueAccueilAdmin(fenetreAdmin, "Admin"))
        );

        // personelle
        tfNom = new TextField();
        tfPrenom = new TextField();
        dpNaissance = new DatePicker();
        cbSexe = new ComboBox<>();
        cbSexe.setItems(FXCollections.observableArrayList("Masculin", "Féminin"));

        tfNationalite = new TextField();
        tfAdresse = new TextField();
        tfTelephone = new TextField();
        tfEmail = new TextField();

        GridPane gridPerso = new GridPane();
        gridPerso.setHgap(20);
        gridPerso.setVgap(15);
        gridPerso.add(champ("Nom", tfNom), 0, 0);
        gridPerso.add(champ("Prénom", tfPrenom), 1, 0);
        gridPerso.add(champ("Date naissance", dpNaissance), 2, 0);
        gridPerso.add(champ("Sexe", cbSexe), 0, 1);
        gridPerso.add(champ("Nationalité", tfNationalite), 1, 1);
        gridPerso.add(champ("Adresse", tfAdresse), 2, 1);
        gridPerso.add(champ("Téléphone", tfTelephone), 0, 2);
        gridPerso.add(champ("Email", tfEmail), 1, 2);

        VBox blockPerso = new VBox(10, titre("Informations personnelles"), gridPerso);
        blockPerso.setStyle(STYLE_CARD);
        blockPerso.setEffect(shadow);

        // professionel
        cbPoste = new ComboBox<>();
        cbContrat = new ComboBox<>();
        cbDepartement = new ComboBox<>();
        tfSalaire = new TextField();
        tfSalaire.setEditable(false);

        cbPoste.setItems(FXCollections.observableArrayList(PosteDAO.charger()));
        cbContrat.setItems(FXCollections.observableArrayList(ContratDAO.charger()));
        cbDepartement.setItems(FXCollections.observableArrayList(DepartementDAO.charger()));

        HBox lignePro = new HBox(15,
                champ("Poste", cbPoste),
                champ("Contrat", cbContrat),
                champ("Département", cbDepartement),
                champ("Salaire", tfSalaire)
        );

        VBox extraZone = new VBox(10);

        cbPoste.setOnAction(e -> {
            extraZone.getChildren().clear();
            Poste p = cbPoste.getValue();
            if (p == null) return;

            if (p.getRole().equalsIgnoreCase("TECHNICIEN")) {
                extraZone.getChildren().add(champ("Spécialité", tfSpecialite));
            }
            if (p.getRole().equalsIgnoreCase("MANAGER")) {
                extraZone.getChildren().add(btnEquipe);
            }
        });

        cbContrat.setOnAction(e -> {
            if (cbPoste.getValue() != null && cbContrat.getValue() != null) {
                double salaire = cbPoste.getValue().getSalaireBase()
                        + cbContrat.getValue().getSalaire();
                tfSalaire.setText(String.valueOf(salaire));
            }
        });

        btnEquipe.setOnAction(e -> ouvrirFenetreEquipe());

        VBox blockPro = new VBox(15, titre("Informations professionnelles"), lignePro, extraZone);
        blockPro.setStyle(STYLE_CARD);
        blockPro.setEffect(shadow);

        // login
        TextField tfUser = new TextField();
        PasswordField pfPass = new PasswordField();

        GridPane gridLogin = new GridPane();
        gridLogin.setHgap(15);
        gridLogin.setVgap(10);
        gridLogin.add(new Label("Username"), 0, 0);
        gridLogin.add(tfUser, 1, 0);
        gridLogin.add(new Label("Mot de passe"), 0, 1);
        gridLogin.add(pfPass, 1, 1);

        VBox blockLogin = new VBox(10, titre("Connexion"), gridLogin);
        blockLogin.setStyle(STYLE_CARD);
        blockLogin.setEffect(shadow);

        // phton
        photoView = new ImageView(new Image("file:resources/images/photo_default.jpg"));
        photoView.setFitWidth(120);
        photoView.setFitHeight(120);

        Button btnPhoto = new Button("Choisir photo");
        btnPhoto.setOnAction(e -> {
            FileChooser fc = new FileChooser();
            photoFile = fc.showOpenDialog(getScene().getWindow());
            if (photoFile != null)
                photoView.setImage(new Image(photoFile.toURI().toString()));
        });

        VBox blockPhoto = new VBox(10, titre("Photo"), photoView, btnPhoto);
        blockPhoto.setAlignment(Pos.CENTER);
        blockPhoto.setStyle(STYLE_CARD);

        // photo
        Button btnSave = new Button("Enregistrer");

        btnSave.setOnAction(e -> {
            try {
                if (tfNom.getText().isEmpty() || tfPrenom.getText().isEmpty())
                    throw new EmployeException("Champs obligatoires manquants");

                Poste poste = cbPoste.getValue();
                Contrat contrat = cbContrat.getValue();
                Departement dep = cbDepartement.getValue();

                String matricule;
                Employe emp;

                // Si on modifie un employé existant
          // modification
            if (employeModifie != null) {

                emp = employeModifie;

                emp.setNom(tfNom.getText());
                emp.setPrenom(tfPrenom.getText());
                emp.setDateNaissance(dpNaissance.getValue());

                
                emp.setSexe(cbSexe.getValue());

               
                emp.setAdresse(tfAdresse.getText());
                emp.setNationalite(tfNationalite.getText());
                emp.setTelephone(tfTelephone.getText());
                emp.setEmail(tfEmail.getText());

                emp.setPoste(poste);
                emp.setContrat(contrat);
                emp.setDepartement(dep);

                // salaire recalculé 
                double salaire = poste.getSalaireBase() + contrat.getSalaire();
                emp.setSalaire(salaire);

                if (emp instanceof Technicien)
                    ((Technicien) emp).setSpecialite(tfSpecialite.getText());

                if (emp instanceof Manager) {
                    ((Manager) emp).setEquipeMatricules(
                            equipeSelectionnee.stream()
                                    .map(Employe::getMatricule)
                                    .toList()
                    );
                }

                if (photoFile != null)
                    emp.setPhoto(photoFile.toURI().toString());

                EmployeDAO.modifier(emp);
                new Alert(Alert.AlertType.INFORMATION, "Employé modifié").show();
            }

            // ajout
            else {

                //matricule = "EMP-" + System.currentTimeMillis();
                matricule = EmployeDAO.genererMatricule();


                if (poste.getRole().equalsIgnoreCase("TECHNICIEN")) {

                    emp = new Technicien(
                            matricule,
                            tfNom.getText(),
                            tfPrenom.getText(),
                            dpNaissance.getValue(),
                            cbSexe.getValue(),
                            contrat,
                            dep,
                            poste,
                            tfSpecialite.getText()
                    );

                    } else if (poste.getRole().equalsIgnoreCase("MANAGER")) {

                        emp = new Manager(
                            matricule,
                            tfNom.getText(),
                            tfPrenom.getText(),
                            dpNaissance.getValue(),
                            cbSexe.getValue(),
                            //poste.getSalaireBase() + contrat.getSalaire(),
                            0,
                            tfUser.getText(),
                            pfPass.getText(),
                            equipeSelectionnee == null ? new ArrayList<>() :
                                equipeSelectionnee.stream().map(Employe::getMatricule).toList()
                        );

                        //  associer poste, contrat et département
                        emp.setPoste(poste);
                        emp.setContrat(contrat);
                        emp.setDepartement(dep);
                        emp.setSalaire(poste.getSalaireBase() + contrat.getSalaire());
                        System.out.println("=== ÉQUIPE DU MANAGER ===");
                        for (Employe i : equipeSelectionnee) {
                            System.out.println(i.getMatricule() + " - " + i.getNom());
                        }
                        System.out.println("========================");


                } else {

                    emp = new Ouvrier(
                            matricule,
                            tfNom.getText(),
                            tfPrenom.getText(),
                            dpNaissance.getValue(),
                            cbSexe.getValue(),
                            contrat,
                            dep,
                            poste
                    );
                }

                // ajout des champs obligatoires
                emp.setAdresse(tfAdresse.getText());
                emp.setNationalite(tfNationalite.getText());
                emp.setTelephone(tfTelephone.getText());
                emp.setEmail(tfEmail.getText());

                if (photoFile != null)
                    emp.setPhoto(photoFile.toURI().toString());

                EmployeDAO.ajouter(emp);
                if (onSaved != null) {
                    onSaved.accept(emp);
                }
                new Alert(Alert.AlertType.INFORMATION, "Employé ajouté").show();
            }

            resetFormulaire(
                    tfNom, tfPrenom, dpNaissance, cbSexe,
                    tfNationalite, tfAdresse, tfTelephone, tfEmail,
                    cbPoste, cbContrat, cbDepartement,
                    tfSalaire, tfUser, pfPass
            );
            resetZoneDynamique(extraZone);
            photoView.setImage(new Image("file:resources/images/photo_default.jpg"));
            photoFile = null;
            employeModifie = null;

            } catch (Exception ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage()).show();
            }
        });

        getChildren().addAll(
                btnRetour,
                blockPerso,
                blockPro,
                new HBox(30, blockLogin, blockPhoto),
                btnSave
        );
    }


    private Label titre(String t) {
        Label l = new Label(t);
        l.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        return l;
    }

    private HBox champ(String label, Control c) {
        return new HBox(10, new Label(label), c);
    }

    private void resetFormulaire(Control... controls) {
        for (Control c : controls) {
            if (c instanceof TextField) ((TextField) c).clear();
            else if (c instanceof PasswordField) ((PasswordField) c).clear();
            else if (c instanceof ComboBox<?>) ((ComboBox<?>) c).setValue(null);
            else if (c instanceof DatePicker) ((DatePicker) c).setValue(null);
        }
    }

    private void resetZoneDynamique(VBox extraZone) {
        extraZone.getChildren().clear();
        tfSpecialite.clear();
        equipeSelectionnee.clear();
    }

    // fenetre pour selectionner l'equipe du manager 
    private void ouvrirFenetreEquipe() {
        Stage s = new Stage();
        s.initModality(Modality.APPLICATION_MODAL);

        TableView<Employe> table = new TableView<>();
        table.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

        table.getColumns().add(col("Matricule", "matricule"));
        table.getColumns().add(col("Nom", "nom"));
        table.getColumns().add(col("Prénom", "prenom"));

        ObservableList<Employe> data = FXCollections.observableArrayList(EmployeDAO.charger());
        table.setItems(data);

        Button ok = new Button("Valider");
        ok.setOnAction(e -> {
            equipeSelectionnee = table.getSelectionModel().getSelectedItems();
            s.close();
        });

        VBox root = new VBox(10, table, ok);
        root.setPadding(new Insets(15));
        s.setScene(new Scene(root, 600, 400));
        s.show();
    }

    private TableColumn<Employe, String> col(String t, String prop) {
        TableColumn<Employe, String> c = new TableColumn<>(t);
        c.setCellValueFactory(new PropertyValueFactory<>(prop));
        return c;
    }

    // chargement des informations pour la modification
    public void loadEmploye(Employe e) {
        this.employeModifie = e; // on mémorise pour modifier au lieu d'ajouter
        tfNom.setText(e.getNom());
        tfPrenom.setText(e.getPrenom());
        dpNaissance.setValue(e.getDateNaissance());
        cbSexe.setValue(e.getSexe());
        tfAdresse.setText(e.getAdresse());
        tfTelephone.setText(e.getTelephone());
        tfEmail.setText(e.getEmail());
        tfNationalite.setText(e.getNationalite());
        cbPoste.setValue(e.getPoste());
        cbContrat.setValue(e.getContrat());
        cbDepartement.setValue(e.getDepartement());
        tfSalaire.setText(String.valueOf(e.getSalaire()));

        if(e.getPhoto() != null) {
            photoView.setImage(new Image(e.getPhoto()));
        }

        if(e instanceof Technicien){
            tfSpecialite.setText(((Technicien) e).getSpecialite());
        }
        if(e instanceof Manager){
            equipeSelectionnee = ((Manager) e).getEquipeEmployes();
        }
    }

  

    
}
