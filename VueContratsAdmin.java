// interface pour l'espace de gestion des contrats
package vue.admin.interfaces;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Side;
import javafx.scene.Cursor;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.beans.property.SimpleStringProperty;


import vue.admin.FenetreAdmin;
import model.organisation.Contrat; // classe Contrat
import model.employe.Employe;
import vue.admin.interfaces.VueAccueilAdmin;
import dao.ContratDAO; // DAO pour lecture/écriture contrats
import dao.EmployeDAO;
import exception.EmployeException;

import java.time.LocalDate;
import java.util.List;

import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;

//import javafx.scene.control.TableView;
//import javafx.scene.control.TableColumn;

public class VueContratsAdmin extends VBox {

    private FenetreAdmin fenetreAdmin;

    private TableView<Contrat> tableContrats;
    private List<Contrat> contrats;

    private BarChart<String, Number> barChart;
    private Label lblTotalContrats;

    private TableView<Employe> tableEmployesParContrat;
    
    private VBox tableBlockEmployes; 

    private Contrat contratSelectionne = null;

    public VueContratsAdmin(FenetreAdmin fenetreAdmin) {
        this.fenetreAdmin = fenetreAdmin;
        

        setSpacing(20);
        setPadding(new Insets(20));
        setStyle("-fx-background-color: #F4F6F9;");
        DropShadow shadow = new DropShadow(8, Color.rgb(0,0,0,0.15));

        // header
        ImageView backIcon = new ImageView(new Image("file:resources/icons/arrow-circle-left.png"));
        backIcon.setFitWidth(30);
        backIcon.setFitHeight(30);

        StackPane btnRetour = new StackPane(backIcon);
        btnRetour.setPrefSize(50,50);
        btnRetour.setStyle("-fx-background-color: white; -fx-background-radius: 25;");
        btnRetour.setCursor(Cursor.HAND);
        btnRetour.setEffect(shadow);
        btnRetour.setOnMouseClicked(e ->
                fenetreAdmin.afficherInterface(new VueAccueilAdmin(fenetreAdmin, "Admin"))
        );

        Label titre = new Label("Gestion des Contrats");
        titre.setStyle("-fx-font-size: 26px; -fx-font-weight: bold;");

        HBox header = new HBox(15, btnRetour, titre);
        header.setAlignment(Pos.CENTER_LEFT);

        // statistiques
        HBox statsContainer = new HBox(20);


         // tables employes
        tableEmployesParContrat = new TableView<>();

        TableColumn<Employe, String> colMat = new TableColumn<>("Matricule");
        colMat.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getMatricule()));

        TableColumn<Employe, String> colNom = new TableColumn<>("Nom");
        colNom.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNom()));

        TableColumn<Employe, String> colPrenom = new TableColumn<>("Prénom");
        colPrenom.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getPrenom()));

        TableColumn<Employe, String> colPoste = new TableColumn<>("Poste");
        colPoste.setCellValueFactory(d -> new SimpleStringProperty(
            d.getValue().getPoste() != null ? d.getValue().getPoste().getRole() : ""
        ));

        TableColumn<Employe, String> colDepart = new TableColumn<>("Département");
        colDepart.setCellValueFactory(d -> new SimpleStringProperty(
            d.getValue().getDepartement() != null ? d.getValue().getDepartement().getNom() : ""
        ));

        tableEmployesParContrat.getColumns().addAll(colMat, colNom, colPrenom, colPoste, colDepart);

        tableEmployesParContrat.setPrefSize(320, 320);

        VBox tableEmployesBlock = new VBox(10, new Label("Employés de ce contrat"), tableEmployesParContrat);
        tableEmployesBlock.setPadding(new Insets(15));
        tableEmployesBlock.setStyle("-fx-background-color: white; -fx-background-radius: 12;");
        tableEmployesBlock.setPrefWidth(600) ;
        tableEmployesBlock.setEffect(shadow);
        



        // BarChart (salaire de base par type de contrat)
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Salaire de base (FCFA)");
        barChart = new BarChart<>(xAxis, yAxis);
        barChart.setTitle("Salaire par type");
        barChart.setLegendVisible(false);
        barChart.setPrefSize(400,320);
        VBox barBlock = new VBox(barChart);
        barBlock.setPadding(new Insets(10));
        barBlock.setStyle("-fx-background-color: white; -fx-background-radius: 12;");
        barBlock.setEffect(shadow);

        // Total de contrats
        lblTotalContrats = new Label("0");
        lblTotalContrats.setStyle("-fx-font-size: 36px; -fx-font-weight: bold; -fx-text-fill : #fff");
        Label lblTotalTxt = new Label("Total contrats");
        lblTotalTxt.setTextFill(Color.WHITE);
        VBox totalBlock = new VBox(10, lblTotalContrats, lblTotalTxt);
        totalBlock.setAlignment(Pos.CENTER);
        totalBlock.setPrefWidth(150);
        totalBlock.setStyle("-fx-background-color: #51A2FF; -fx-background-radius: 12;");
        totalBlock.setEffect(shadow);

        statsContainer.getChildren().addAll(tableEmployesBlock, barBlock, totalBlock);

        // formulaire et tableau pour afficher les contrats
        HBox contenuBas = new HBox(20);

        // Formulaire
        Label formTitre = new Label("Ajouter un contrat");
        formTitre.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        // Champ texte pour le type
        TextField tfType = new TextField();

        DatePicker dpDebut = new DatePicker();
        DatePicker dpFin = new DatePicker();
        TextField tfSalaire = new TextField();

        Button btnSave = new Button("Enregistrer");
        btnSave.setStyle("-fx-background-color: #2F80ED; -fx-text-fill: white;");
        Button btnModify = new Button("Modifier");
        btnModify.setStyle("-fx-background-color: #F2994A; -fx-text-fill: white;");
        Button btnDelete = new Button("Supprimer");
        btnDelete.setStyle("-fx-background-color: #EB5757; -fx-text-fill: white;");

        HBox actions = new HBox(10, btnSave, btnModify, btnDelete);
        actions.setAlignment(Pos.CENTER_RIGHT);

        VBox formBlock = new VBox(10,
                formTitre,
                new Label("Type"), tfType,
                new Label("Date début"), dpDebut,
                new Label("Date fin"), dpFin,
                new Label("Salaire de base"), tfSalaire,
                actions
        );
        formBlock.setPadding(new Insets(15));
        formBlock.setPrefWidth(320);
        formBlock.setStyle("-fx-background-color: white; -fx-background-radius: 12;");
        formBlock.setEffect(shadow);

        // Tableau pour afficher les contrats
        tableContrats = new TableView<>();
        TableColumn<Contrat,String> colType = new TableColumn<>("Type");
        colType.setCellValueFactory(new PropertyValueFactory<>("type"));

        TableColumn<Contrat, LocalDate> colDebut = new TableColumn<>("Début");
        colDebut.setCellValueFactory(new PropertyValueFactory<>("dateDebut"));

        TableColumn<Contrat, LocalDate> colFin = new TableColumn<>("Fin");
        colFin.setCellValueFactory(new PropertyValueFactory<>("dateFin"));

        TableColumn<Contrat, Double> colSalaire = new TableColumn<>("Salaire");
        colSalaire.setCellValueFactory(new PropertyValueFactory<>("salaire"));

        tableContrats.getColumns().addAll(colType,colDebut,colFin,colSalaire);
        VBox tableBlock = new VBox(10, new Label("Détails contrats"), tableContrats);
        tableBlock.setPadding(new Insets(15));
        tableBlock.setStyle("-fx-background-color: white; -fx-background-radius: 12;");
        tableBlock.setEffect(shadow);
        HBox.setHgrow(tableBlock, Priority.ALWAYS);

        contenuBas.getChildren().addAll(formBlock, tableBlock);

        getChildren().addAll(header, statsContainer, contenuBas);

        // charger les contrats dans le tableau
        contrats = ContratDAO.charger();
        if(contrats != null) {
            tableContrats.getItems().setAll(contrats);
        }
        updateStats();

       // chargement de tous les employes pour afficher selon le contrats le  contrats
        List<Employe> tousEmployes = EmployeDAO.charger();

        // afficher les employes correspondant au contrat sur lequel on a cliqué
        tableContrats.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            contratSelectionne = newSel;

            if (contratSelectionne == null) {
                tableEmployesParContrat.getItems().clear();
                return;
            }

            // Charger tous les employés
            List<Employe> tous = EmployeDAO.charger();

            // Filtrer par type de contrat
            List<Employe> filtres = tous.stream()
                .filter(emp ->
                    emp.getContrat() != null &&
                    emp.getContrat().getType() != null &&
                    emp.getContrat().getType().equalsIgnoreCase(contratSelectionne.getType())
                )
                .toList();

            tableEmployesParContrat.getItems().setAll(filtres);
        });



        // actions bouton
        btnSave.setOnAction(e->{
            try{
                Contrat c = creerContrat(tfType,dpDebut,dpFin,tfSalaire);
                if(contratSelectionne!=null){
                    int index = contrats.indexOf(contratSelectionne);
                    contrats.set(index,c);
                    contratSelectionne=null;
                }else{
                    contrats.add(c);
                }
                ContratDAO.sauvegarder(contrats);
                tableContrats.getItems().setAll(contrats);
                clearForm(tfType,dpDebut,dpFin,tfSalaire);
                updateStats();
            }catch(EmployeException ex){
                new Alert(Alert.AlertType.ERROR,ex.getMessage()).show();
            }
        });

        btnModify.setOnAction(e->{
            if(contratSelectionne!=null){
                tfType.setText(contratSelectionne.getType());
                dpDebut.setValue(contratSelectionne.getDateDebut());
                dpFin.setValue(contratSelectionne.getDateFin());
                tfSalaire.setText(String.valueOf(contratSelectionne.getSalaire()));
            }else{
                new Alert(Alert.AlertType.WARNING,"Sélectionnez un contrat à modifier").show();
            }
        });

        btnDelete.setOnAction(e->{
            if(contratSelectionne!=null){
                contrats.remove(contratSelectionne);
                ContratDAO.sauvegarder(contrats);
                tableContrats.getItems().setAll(contrats);
                contratSelectionne=null;
                clearForm(tfType,dpDebut,dpFin,tfSalaire);
                updateStats();
            }else{
                new Alert(Alert.AlertType.WARNING,"Sélectionnez un contrat à supprimer").show();
            }
        });
    }

    private Contrat creerContrat(TextField tfType, DatePicker dpDebut, DatePicker dpFin, TextField tfSalaire) throws EmployeException {
        if(tfType.getText().isEmpty() || dpDebut.getValue()==null || dpFin.getValue()==null || tfSalaire.getText().isEmpty()){
            throw new EmployeException("Tous les champs sont obligatoires");
        }
        double salaire;
        try{
            salaire = Double.parseDouble(tfSalaire.getText());
        }catch(NumberFormatException e){
            throw new EmployeException("Le salaire doit être un nombre");
        }
        if(salaire<=0) throw new EmployeException("Salaire doit être positif");
        return new Contrat(tfType.getText(), dpDebut.getValue(), dpFin.getValue(), salaire);
    }

    private void clearForm(TextField tfType, DatePicker dpDebut, DatePicker dpFin, TextField tfSalaire){
        tfType.clear();
        dpDebut.setValue(null);
        dpFin.setValue(null);
        tfSalaire.clear();
    }

    private void updateStats(){
        // Total contrats
        lblTotalContrats.setText(String.valueOf(contrats.size()));

        // BarChart salaire par type
        barChart.getData().clear();
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        for(Contrat c: contrats){
            series.getData().add(new XYChart.Data<>(c.getType(), c.getSalaire()));
        }
        barChart.getData().add(series);
    }
}
