package vue.admin.interfaces;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.effect.DropShadow;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.chart.*;

import model.organisation.Poste;
import model.organisation.Contrat;
import model.employe.Employe;
import vue.admin.interfaces.VueAccueilAdmin;
import exception.EmployeException;
import dao.EmployeDAO;
import dao.PosteDAO;
import vue.admin.FenetreAdmin;

import java.util.List;


public class VuePostesAdmin extends VBox {

    // Champs formulaire
    private TextField tfRole;
    private TextArea taResponsabilite;
    private TextField tfSalaire;

    // Tableau
    private TableView<Poste> tablePostes;

    // Diagramme en bâtons
    private BarChart<String, Number> barChart;

    // Label total postes
    private Label lblTotalPostes;

    private List<Poste> postes;

    private FenetreAdmin fenetreAdmin;

    // Poste sélectionné pour modification
    private Poste posteSelectionne = null;

    private TableView<Employe> tableEmployesParPoste;


   


    public VuePostesAdmin(FenetreAdmin fenetreAdmin) {
        this.fenetreAdmin = fenetreAdmin;

        // configuration globale
        setSpacing(25);
        setPadding(new Insets(20));
        setStyle("-fx-background-color: #F4F6F9;");

        DropShadow shadow = new DropShadow(8, Color.rgb(0, 0, 0, 0.15));

        // header
        ImageView backIcon = new ImageView(
                new Image("file:resources/icons/arrow-circle-left.png")
        );
        backIcon.setFitWidth(30);
        backIcon.setFitHeight(30);

        StackPane btnRetour = new StackPane(backIcon);
        btnRetour.setPrefSize(50, 50);
        btnRetour.setStyle("-fx-background-color: white; -fx-background-radius: 25;");
        btnRetour.setCursor(Cursor.HAND);
        btnRetour.setEffect(shadow);

        btnRetour.setOnMouseClicked(e ->
                fenetreAdmin.afficherInterface(new VueAccueilAdmin(fenetreAdmin, "Admin"))
        );

        Label titre = new Label("Gestion des Postes");
        titre.setStyle("-fx-font-size: 26px; -fx-font-weight: bold;");

        HBox header = new HBox(15, btnRetour, titre);
        header.setAlignment(Pos.CENTER_LEFT);

        // block statistique
        HBox statsContainer = new HBox(20);




        // Tableau des employés du poste sélectionné
        tableEmployesParPoste = new TableView<>();

        TableColumn<Employe, String> colMat = new TableColumn<>("Matricule");
        colMat.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getMatricule()));

        TableColumn<Employe, String> colNom = new TableColumn<>("Nom");
        colNom.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNom()));

        TableColumn<Employe, String> colPrenom = new TableColumn<>("Prénom");
        colPrenom.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getPrenom()));

        TableColumn<Employe, String> colDep = new TableColumn<>("Département");
        colDep.setCellValueFactory(d -> {
            return new SimpleStringProperty(
                d.getValue().getDepartement() != null ? d.getValue().getDepartement().getNom() : "NON DÉFINI"
            );
        });

        TableColumn<Employe, String> colContrat = new TableColumn<>("Contrat");
        colContrat.setCellValueFactory(d -> {
            Contrat c = d.getValue().getContrat();
            return new SimpleStringProperty(c != null ? c.toString() : "");
        });


        tableEmployesParPoste.getColumns().addAll(colMat, colNom, colPrenom, colDep, colContrat);

        VBox employesBlock = new VBox(new Label("Employés du poste sélectionné"), tableEmployesParPoste);
        employesBlock.setPadding(new Insets(10));
        employesBlock.setStyle("-fx-background-color: white; -fx-background-radius: 12;");
        employesBlock.setEffect(shadow);
        employesBlock.setPrefWidth(600) ;
        VBox.setVgrow(tableEmployesParPoste, Priority.ALWAYS);



        // Diagramme en bâtons (BarChart)
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Poste");

        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Salaire");

        barChart = new BarChart<>(xAxis, yAxis);
        barChart.setLegendVisible(false);
        barChart.setPrefSize(400, 250);
        VBox barBlock = new VBox(barChart);
        barBlock.setPadding(new Insets(10));
        barBlock.setStyle("-fx-background-color: white; -fx-background-radius: 12;");
        barBlock.setEffect(shadow);

        // Total postes
        lblTotalPostes = new Label("0");
        lblTotalPostes.setStyle("-fx-font-size: 36px; -fx-font-weight: bold;");
        Label lblTotalTitre = new Label("Total postes");
        lblTotalTitre.setStyle("-fx-font-size: 14px; -fx-text-fill: gray;");
        VBox totalBlock = new VBox(10, lblTotalTitre, lblTotalPostes);
        totalBlock.setAlignment(Pos.CENTER);
        totalBlock.setPrefWidth(180);
        totalBlock.setStyle("-fx-background-color: white; -fx-background-radius: 12;");
        totalBlock.setEffect(shadow);

        statsContainer.getChildren().addAll(employesBlock, barBlock, totalBlock);

        // partie en bas
        HBox contenuBas = new HBox(20);

        // Formulaire
        Label formTitre = new Label("Nouveau poste");
        formTitre.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        tfRole = new TextField();
        taResponsabilite = new TextArea();
        tfSalaire = new TextField();

        VBox formBlock = new VBox(10,
                formTitre,
                new Label("Rôle"), tfRole,
                new Label("Responsabilités"), taResponsabilite,
                new Label("Salaire de base"), tfSalaire
        );

        formBlock.setPrefWidth(320);
        formBlock.setPadding(new Insets(15));
        formBlock.setStyle("-fx-background-color: white; -fx-background-radius: 12;");
        formBlock.setEffect(shadow);

        Button btnSave = new Button("Enregistrer");
        btnSave.setStyle("-fx-background-color: #2F80ED; -fx-text-fill: white;");

        Button btnModify = new Button("Modifier");
        btnModify.setStyle("-fx-background-color: #F2994A; -fx-text-fill: white;");

        Button btnDelete = new Button("Supprimer");
        btnDelete.setStyle("-fx-background-color: #EB5757; -fx-text-fill: white;");

        HBox actions = new HBox(10, btnSave, btnModify, btnDelete);
        actions.setAlignment(Pos.CENTER_RIGHT);
        formBlock.getChildren().add(actions);

        // Tableau
        tablePostes = new TableView<>();
        TableColumn<Poste, String> colRole = new TableColumn<>("Rôle");
        colRole.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getRole()));

        TableColumn<Poste, String> colResp = new TableColumn<>("Responsabilités");
        colResp.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getResponsabilite()));

        TableColumn<Poste, String> colSalaire = new TableColumn<>("Salaire");
        colSalaire.setCellValueFactory(d -> new SimpleStringProperty(String.valueOf(d.getValue().getSalaireBase())));

        tablePostes.getColumns().addAll(colRole, colResp, colSalaire);

        VBox tableBlock = new VBox(10, new Label("Détails des postes"), tablePostes);
        tableBlock.setPadding(new Insets(15));
        tableBlock.setStyle("-fx-background-color: white; -fx-background-radius: 12;");
        tableBlock.setEffect(shadow);
        HBox.setHgrow(tableBlock, Priority.ALWAYS);

        contenuBas.getChildren().addAll(formBlock, tableBlock);

        getChildren().addAll(header, statsContainer, contenuBas);

        // chargement des postes
        postes = PosteDAO.charger(); 
        if (postes != null) {
            tablePostes.getItems().setAll(postes);
        }
        updateStats();

        // selection du tableau
       tablePostes.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            posteSelectionne = newSel;

            if (posteSelectionne != null) {
                List<Employe> tous = EmployeDAO.charger(); // tous les employés
                List<Employe> filtres = tous.stream()
                    .filter(e -> e.getPoste() != null && e.getPoste().getRole().equals(posteSelectionne.getRole()))
                    .toList();
                tableEmployesParPoste.getItems().setAll(filtres);
            } else {
                tableEmployesParPoste.getItems().clear();
            }
        });


        // actions boutons
        btnSave.setOnAction(e -> {
            try {
                Poste p = creerPoste();
                if (posteSelectionne != null) {
                    int index = postes.indexOf(posteSelectionne);
                    postes.set(index, p);
                    posteSelectionne = null;
                } else {
                    postes.add(p);
                }
                PosteDAO.sauvegarder(postes);
                tablePostes.getItems().setAll(postes);
                clearForm();
                updateStats();
            } catch (EmployeException ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage()).show();
            }
        });

        btnModify.setOnAction(e -> {
            if (posteSelectionne != null) {
                tfRole.setText(posteSelectionne.getRole());
                taResponsabilite.setText(posteSelectionne.getResponsabilite());
                tfSalaire.setText(String.valueOf(posteSelectionne.getSalaireBase()));
            } else {
                new Alert(Alert.AlertType.WARNING, "Sélectionnez un poste à modifier").show();
            }
        });

        btnDelete.setOnAction(e -> {
            if (posteSelectionne != null) {
                postes.remove(posteSelectionne);
                PosteDAO.sauvegarder(postes);
                tablePostes.getItems().setAll(postes);
                posteSelectionne = null;
                clearForm();
                updateStats();
            } else {
                new Alert(Alert.AlertType.WARNING, "Sélectionnez un poste à supprimer").show();
            }
        });
    }

    private Poste creerPoste() throws EmployeException {
        if (tfRole.getText().isEmpty()
                || taResponsabilite.getText().isEmpty()
                || tfSalaire.getText().isEmpty()) {
            throw new EmployeException("Tous les champs sont obligatoires");
        }

        double salaire;
        try {
            salaire = Double.parseDouble(tfSalaire.getText());
        } catch (NumberFormatException e) {
            throw new EmployeException("Le salaire doit être un nombre");
        }

        if (salaire <= 0) {
            throw new EmployeException("Le salaire doit être positif");
        }

        return new Poste(tfRole.getText(), taResponsabilite.getText(), salaire);
    }

    private void clearForm() {
        tfRole.clear();
        taResponsabilite.clear();
        tfSalaire.clear();
    }

    // Mettre à jour le diagramme en bâtons et le total postes
    private void updateStats() {
        // Total postes
        lblTotalPostes.setText(String.valueOf(postes.size()));

        // BarChart
        barChart.getData().clear();
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        for (Poste p : postes) {
            series.getData().add(new XYChart.Data<>(p.getRole(), p.getSalaireBase()));
        }
        barChart.getData().add(series);
    }





}
