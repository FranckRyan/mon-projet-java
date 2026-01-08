// interface pour l'affichage des employes de l'entreprise
package vue.admin.interfaces;

import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.layout.Region;


import dao.EmployeDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import model.employe.Employe;
import model.organisation.Poste;
import vue.admin.interfaces.VueEmployeFormulaire;
import vue.admin.FenetreAdmin;

public class VueEmployesAdmin extends VBox {

    private FenetreAdmin fenetreAdmin;
    private ImageView photo;
    private TableView<Employe> tableEmployes;
    private TableView<Employe> tableSuperviseurs;
    private Label lblTotalEmployes;
    private FilteredList<Employe> filteredEmployes;
    private SortedList<Employe> sortedEmployes;
    private String currentSearch = "";




    private ObservableList<Employe> empList;
    private ObservableList<Employe> supList;
    //lblTotalEmployes.setText(String.valueOf(empList.size()));

    

    public VueEmployesAdmin(FenetreAdmin fenetreAdmin) {
        this.fenetreAdmin = fenetreAdmin;
        setSpacing(20);
        setPadding(new Insets(20));
        setAlignment(Pos.TOP_LEFT);
        setStyle("-fx-background-color: #F4F6F9;");

        DropShadow shadow = new DropShadow(8, Color.rgb(0, 0, 0, 0.15));

        Label titre = new Label("Gestion des employés");
        titre.setStyle("-fx-font-size: 26px; -fx-font-weight: bold;");

        // block photo avec block superviseurs
        HBox topContainer = new HBox(100);
        topContainer.setAlignment(Pos.TOP_LEFT);

        // Photo
        photo = new ImageView(new Image("file:resources/images/avatar.png"));
        photo.setFitWidth(160);
        photo.setFitHeight(160);
        photo.setPreserveRatio(true);

        VBox photoBlock = new VBox(10, new Label("Photo de l’employé"), photo);
        photoBlock.setAlignment(Pos.CENTER);
        photoBlock.setPadding(new Insets(15));
        photoBlock.setPrefSize(160, 160);
        photoBlock.setStyle("-fx-background-color: white; -fx-background-radius: 12;");
        photoBlock.setMinHeight(180) ;
        photoBlock.setPrefWidth(180) ;
        photoBlock.setPrefHeight(180) ;
        photoBlock.setEffect(shadow);

       Label titreTotal = new Label("Total d'employé");

        lblTotalEmployes = new Label("0");
        lblTotalEmployes.setStyle("-fx-font-size: 26px; -fx-font-weight: bold;");

        VBox totalBlock = new VBox(10, titreTotal, lblTotalEmployes);
        totalBlock.setAlignment(Pos.CENTER);
        totalBlock.setPadding(new Insets(15));
        totalBlock.setPrefSize(160, 160);
        totalBlock.setStyle("-fx-background-color: white; -fx-background-radius: 12;");
        totalBlock.setEffect(shadow);


        // Superviseurs
        tableSuperviseurs = new TableView<>();
        tableSuperviseurs.setPrefHeight(160);

        TableColumn<Employe, String> cMatricule = new TableColumn<>("Matricule");
        cMatricule.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getMatricule()));

        TableColumn<Employe, String> cNom = new TableColumn<>("Nom");
        cNom.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNom()));

        TableColumn<Employe, String> cPrenom = new TableColumn<>("Prénom");
        cPrenom.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getPrenom()));

        TableColumn<Employe, String> cPoste = new TableColumn<>("Poste");
        cPoste.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getPoste() != null && d.getValue().getPoste().getRole() != null
                        ? d.getValue().getPoste().getRole() : "NON DEFINI"
        ));

        tableSuperviseurs.getColumns().addAll(cMatricule, cNom, cPrenom, cPoste);
        tableSuperviseurs.setPrefWidth(300) ;

        // Charger superviseurs
        supList = FXCollections.observableArrayList();
        for (Employe e : EmployeDAO.charger()) {
            if (e.getPoste() != null && e.getPoste().getRole() != null) {
                String role = e.getPoste().getRole().toLowerCase();
                if (role.equals("administrateur") || role.equals("manager") || role.equals("rh")) {
                    supList.add(e);
                }
            }
        }
        tableSuperviseurs.setItems(supList);

        VBox superviseurBlock = new VBox(10, new Label("Superviseurs"), tableSuperviseurs);
        superviseurBlock.setPadding(new Insets(15));
        superviseurBlock.setPrefWidth(700);
        superviseurBlock.setStyle("-fx-background-color:white; -fx-background-radius:12;");
        superviseurBlock.setEffect(shadow);

        topContainer.getChildren().addAll(photoBlock, superviseurBlock ,totalBlock);

        // tableau employe
        tableEmployes = new TableView<>();
        tableEmployes.setPrefHeight(400);
        tableEmployes.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);

        TableColumn<Employe, String> colMatricule = new TableColumn<>("Matricule");
        colMatricule.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getMatricule()));

        TableColumn<Employe, String> colNom = new TableColumn<>("Nom");
        colNom.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNom()));

        TableColumn<Employe, String> colPrenom = new TableColumn<>("Prénom");
        colPrenom.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getPrenom()));

        TableColumn<Employe, String> colPoste = new TableColumn<>("Poste");
        colPoste.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getPoste() != null && d.getValue().getPoste().getRole() != null
                        ? d.getValue().getPoste().getRole() : "NON DEFINI"
        ));

        TableColumn<Employe, String> colDep = new TableColumn<>("Département");
        colDep.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getDepartement() != null && d.getValue().getDepartement().getNom() != null
                        ? d.getValue().getDepartement().getNom() : "NON DEFINI"
        ));

        TableColumn<Employe, String> colContrat = new TableColumn<>("Contrat");
        colContrat.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getContrat() != null && d.getValue().getContrat().getType() != null
                        ? d.getValue().getContrat().getType() : "NON DEFINI"
        ));

        TableColumn<Employe, String> colSalaire = new TableColumn<>("Salaire");
        colSalaire.setCellValueFactory(d -> new SimpleStringProperty(
                String.valueOf(d.getValue().getSalaire())
        ));

        TableColumn<Employe, String> colTel = new TableColumn<>("Téléphone");
        colTel.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getTelephone() != null ? d.getValue().getTelephone() : ""
        ));

        TableColumn<Employe, String> colAge = new TableColumn<>("Âge");
        colAge.setCellValueFactory(d -> new SimpleStringProperty(String.valueOf(d.getValue().getAge())));

        TableColumn<Employe, String> colEmail = new TableColumn<>("Email");
        colEmail.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getEmail() != null ? d.getValue().getEmail() : ""
        ));

        TableColumn<Employe, String> colAdresse = new TableColumn<>("Adresse");
        colAdresse.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getAdresse() != null ? d.getValue().getAdresse() : ""
        ));

        TableColumn<Employe, String> colNat = new TableColumn<>("Nationalité");
        colNat.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getNationalite() != null ? d.getValue().getNationalite() : ""
        ));

        TableColumn<Employe, String> colSexe = new TableColumn<>("Sexe");
        colSexe.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getSexe() != null ? d.getValue().getSexe() : "NON DEFINI"
        ));
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    
        tableEmployes.getColumns().addAll(colMatricule, colNom, colPrenom, colPoste, colDep,
                colContrat, colSalaire, colTel, colAge, colEmail, colAdresse, colNat, colSexe);

        

        tableEmployes.setRowFactory(tv -> new TableRow<>() {
            @Override
            protected void updateItem(Employe emp, boolean empty) {
                super.updateItem(emp, empty);

                if (emp == null || empty) {
                    setStyle("");
                } else {
                    String filtre = currentSearch.toLowerCase();

                    if (!filtre.isEmpty() &&
                        (emp.getNom().toLowerCase().contains(filtre) ||
                        emp.getPrenom().toLowerCase().contains(filtre))) {

                        setStyle("-fx-background-color: #C8E6C9;"); // vert clair
                    } else {
                        setStyle("");
                    }
                }
            }
        });


        // Charger employés
        //empList = FXCollections.observableArrayList(EmployeDAO.charger());
        //tableEmployes.setItems(empList);
        //lblTotalEmployes.setText(String.valueOf(empList.size()));


        empList = FXCollections.observableArrayList(EmployeDAO.charger());

        // Filtrage
        filteredEmployes = new FilteredList<>(empList, e -> true);

        // Tri (pour remonter les résultats)
        sortedEmployes = new SortedList<>(filteredEmployes);

        // Lier le tri à la table
        sortedEmployes.comparatorProperty().bind(tableEmployes.comparatorProperty());

        tableEmployes.setItems(sortedEmployes);
        lblTotalEmployes.setText(String.valueOf(empList.size()));



        // Boutons action
        Button btnDetails = new Button("Détails");
        Button btnModifier = new Button("Modifier");
        Button btnSupprimer = new Button("Supprimer");

        btnDetails.setCursor(Cursor.HAND);
        btnModifier.setCursor(Cursor.HAND);
        btnSupprimer.setCursor(Cursor.HAND);

        btnSupprimer.setOnAction(e -> {
            Employe sel = tableEmployes.getSelectionModel().getSelectedItem();
            if (sel != null) {
                EmployeDAO.supprimer(sel.getMatricule());
                empList.remove(sel);
                supList.remove(sel);
                rafraichirManagers() ;
                lblTotalEmployes.setText(String.valueOf(empList.size()));

            }
        });

        btnModifier.setOnAction(e -> {
            Employe sel = tableEmployes.getSelectionModel().getSelectedItem();
            if (sel != null) {
                VueEmployeFormulaire form = new VueEmployeFormulaire(fenetreAdmin);
                form.loadEmploye(sel);

                // Callback pour mise à jour
                form.setOnSaved(modifiedEmploye -> {
                    // Recalcul salaire 
                    if (modifiedEmploye.getPoste() != null && modifiedEmploye.getContrat() != null) {
                        double salaire = modifiedEmploye.getPoste().getSalaireBase() + modifiedEmploye.getContrat().getSalaire();
                        modifiedEmploye.setSalaire(salaire);
                    }

                    int index = empList.indexOf(sel);
                    if (index >= 0) {
                        empList.set(index, modifiedEmploye);
                    }

                    // Mettre à jour les superviseurs
                    supList.clear();
                    for (Employe e2 : empList) {
                        if (e2.getPoste() != null && e2.getPoste().getRole() != null) {
                            String role = e2.getPoste().getRole().toLowerCase();
                            if (role.equals("admin") || role.equals("manager") || role.equals("rh")) {
                                supList.add(e2);
                            }
                        }
                    }

                    tableEmployes.refresh();
                    tableSuperviseurs.refresh();
                    lblTotalEmployes.setText(String.valueOf(empList.size()));

                });

                fenetreAdmin.afficherInterface(form);
            }
        });

        tableEmployes.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                if (newSel.getPhoto() != null)
                    photo.setImage(new Image(newSel.getPhoto()));
            }
        });

        HBox actionsBlock = new HBox(10, btnDetails, btnModifier, btnSupprimer);
        actionsBlock.setAlignment(Pos.CENTER_LEFT);

        VBox mainBlock = new VBox(10, actionsBlock, tableEmployes);
        mainBlock.setPadding(new Insets(15));
        mainBlock.setStyle("-fx-background-color:white; -fx-background-radius:12;");
        mainBlock.setEffect(shadow);

        getChildren().addAll(titre, topContainer, mainBlock);
    }


    private void rafraichirManagers() {
        supList.clear();
        for (Employe e : empList) {
            if (e.getPoste() != null && e.getPoste().getRole() != null) {
                String role = e.getPoste().getRole().toLowerCase();
                if (role.equals("admin") || role.equals("manager") || role.equals("rh")) {
                    supList.add(e);
                }
            }
        }
    }

    public void rechercherEmploye(String texte) {

        currentSearch = texte == null ? "" : texte.toLowerCase().trim();

        filteredEmployes.setPredicate(emp -> {
            if (currentSearch.isEmpty()) return true;

            return emp.getNom().toLowerCase().contains(currentSearch)
                || emp.getPrenom().toLowerCase().contains(currentSearch);
        });

        // Forcer affichage des résultats en haut
        tableEmployes.scrollTo(0);
    }


}
