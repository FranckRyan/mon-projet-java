// interface pour la gestion des departements
package vue.admin.interfaces;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.control.cell.PropertyValueFactory;

import vue.admin.FenetreAdmin;
import model.employe.Employe;
import dao.EmployeDAO;
import model.organisation.Departement;
import vue.admin.interfaces.VueAccueilAdmin;
import dao.DepartementDAO;
import exception.EmployeException;

import java.util.List;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;

//import javafx.scene.control.TableView;
//import javafx.scene.control.TableColumn;


public class VueDepartementsAdmin extends VBox {

    private FenetreAdmin fenetreAdmin;
    private TableView<Departement> tableDepartements;
    private TableView<Employe> tableEmployes;
    private List<Departement> departements;
    private Departement departementSelectionne = null;
    private Label lblTotalDepartements;
    private BarChart<String, Number> chart;
    private XYChart.Series<String, Number> series;


    public VueDepartementsAdmin(FenetreAdmin fenetreAdmin) {
        this.fenetreAdmin = fenetreAdmin;

        // configuration globale
        setSpacing(20);
        setPadding(new Insets(20));
        setStyle("-fx-background-color:#F4F6F9;");
        DropShadow shadow = new DropShadow(8, Color.rgb(0,0,0,0.15));

        // header
        ImageView backIcon = new ImageView(new Image("file:resources/icons/arrow-circle-left.png"));
        backIcon.setFitWidth(30);
        backIcon.setFitHeight(30);

        StackPane btnRetour = new StackPane(backIcon);
        btnRetour.setPrefSize(50,50);
        btnRetour.setStyle("-fx-background-color:white; -fx-background-radius:25;");
        btnRetour.setCursor(Cursor.HAND);
        btnRetour.setEffect(shadow);
        btnRetour.setOnMouseClicked(e ->
                fenetreAdmin.afficherInterface(new VueAccueilAdmin(fenetreAdmin,"Admin"))
        );

        Label titre = new Label("Gestion des Départements");
        titre.setStyle("-fx-font-size:26px; -fx-font-weight:bold;");
        HBox header = new HBox(15, btnRetour, titre);
        header.setAlignment(Pos.CENTER_LEFT);

        // premier hbox
        HBox topContainer = new HBox(20);
        HBox.setHgrow(topContainer, Priority.ALWAYS);

        // -- Diagramme (exemple) --
        /*CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        BarChart<String,Number> chart = new BarChart<>(xAxis,yAxis);
        chart.setLegendVisible(false);

        XYChart.Series<String,Number> data = new XYChart.Series<>();
        data.getData().add(new XYChart.Data<>("Dept A", 5));
        data.getData().add(new XYChart.Data<>("Dept B", 8));
        data.getData().add(new XYChart.Data<>("Dept C", 3));
        chart.getData().add(data);

        VBox chartBlock = new VBox(new Label("Statistiques (exemple)"), chart);
        chartBlock.setPadding(new Insets(15));
        chartBlock.setStyle("-fx-background-color:white; -fx-background-radius:12;");
        chartBlock.setEffect(shadow);
        VBox.setVgrow(chart, Priority.ALWAYS);
        HBox.setHgrow(chartBlock, Priority.ALWAYS);*/


        // tableau des employes
        tableEmployes = new TableView<>();
        TableColumn<Employe,String> colMat = new TableColumn<>("Matricule");
        colMat.setCellValueFactory(new PropertyValueFactory<>("matricule"));
        TableColumn<Employe,String> colNom = new TableColumn<>("Nom");
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        TableColumn<Employe,String> colPrenom = new TableColumn<>("Prénom");
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        TableColumn<Employe,String> colPoste = new TableColumn<>("Poste");

        //  Correction : protection contre les postes null 
        colPoste.setCellValueFactory(cellData -> {
            Employe emp = cellData.getValue();
            String role = (emp.getPoste() != null) ? emp.getPoste().getRole() : "NON DEFINI";
            return new javafx.beans.property.SimpleStringProperty(role);
        });



        tableEmployes.getColumns().addAll(colMat, colNom, colPrenom, colPoste);

        VBox employesBlock = new VBox(new Label("Employés du département"), tableEmployes);
        employesBlock.setPadding(new Insets(15));
        employesBlock.setStyle("-fx-background-color:white; -fx-background-radius:12;");
        employesBlock.setEffect(shadow);
        VBox.setVgrow(tableEmployes, Priority.ALWAYS);
        HBox.setHgrow(employesBlock, Priority.ALWAYS);


        // Total départements 
        lblTotalDepartements = new Label("0");
        lblTotalDepartements.setStyle("-fx-font-size:36px; -fx-font-weight:bold; -fx-text-fill : #fff");
        Label lblTxt = new Label("Total départements");
        lblTxt.setTextFill(Color.WHITE);

        VBox totalBlock = new VBox(10, lblTotalDepartements, lblTxt);
        totalBlock.setAlignment(Pos.CENTER);
        totalBlock.setPrefWidth(220);
        totalBlock.setStyle("-fx-background-color:#FF2056; -fx-background-radius:12;");
        totalBlock.setEffect(shadow);
        VBox diagrammeBlock = creerDiagramme();
        topContainer.getChildren().addAll(diagrammeBlock, employesBlock, totalBlock);

        // deuxieme hbox
        HBox bottomContainer = new HBox(20);
        HBox.setHgrow(bottomContainer, Priority.ALWAYS);

        // formulaire pour enregistrer un department
        TextField tfNom = new TextField();
        TextArea taDesc = new TextArea();
        taDesc.setPrefRowCount(3);

        ComboBox<String> cbResponsable = new ComboBox<>();
        List<Employe> managers = EmployeDAO.chargerManagers();
        for(Employe m : managers){
            cbResponsable.getItems().add(m.getNomComplet());
        }

        Button btnSave = new Button("Enregistrer");
        Button btnModify = new Button("Modifier");
        Button btnDelete = new Button("Supprimer");

        btnSave.setStyle("-fx-background-color:#2F80ED; -fx-text-fill:white;");
        btnModify.setStyle("-fx-background-color:#F2994A; -fx-text-fill:white;");
        btnDelete.setStyle("-fx-background-color:#EB5757; -fx-text-fill:white;");

        HBox actions = new HBox(10, btnSave, btnModify, btnDelete);
        actions.setAlignment(Pos.CENTER_RIGHT);

        VBox formBlock = new VBox(10,
                new Label("Formulaire Département"),
                new Label("Nom"), tfNom,
                new Label("Responsable"), cbResponsable,
                new Label("Description"), taDesc,
                actions
        );
        formBlock.setPadding(new Insets(15));
        formBlock.setPrefWidth(320);
        formBlock.setStyle("-fx-background-color:white; -fx-background-radius:12;");
        formBlock.setEffect(shadow);

        // tableau qui liste les departements
        tableDepartements = new TableView<>();
        TableColumn<Departement,String> colNomDep = new TableColumn<>("Nom");
        colNomDep.setCellValueFactory(new PropertyValueFactory<>("nom"));
        TableColumn<Departement,String> colResp = new TableColumn<>("Responsable");
        colResp.setCellValueFactory(new PropertyValueFactory<>("responsable"));
        TableColumn<Departement,String> colDesc = new TableColumn<>("Description");     
        colDesc.setCellValueFactory(new PropertyValueFactory<>("description"));
        tableDepartements.getColumns().addAll(colNomDep, colResp, colDesc);

        VBox tableDepBlock = new VBox(new Label("Liste des départements"), tableDepartements);
        tableDepBlock.setPadding(new Insets(15));
        tableDepBlock.setStyle("-fx-background-color:white; -fx-background-radius:12;");
        tableDepBlock.setEffect(shadow);
        VBox.setVgrow(tableDepartements, Priority.ALWAYS);
        HBox.setHgrow(tableDepBlock, Priority.ALWAYS);

        bottomContainer.getChildren().addAll(formBlock, tableDepBlock);

        // ajout des sous blocks dans le container
        getChildren().addAll(header, topContainer, bottomContainer);

        // donnees
        departements = DepartementDAO.charger();
        if(departements != null){
            tableDepartements.getItems().setAll(departements);
            lblTotalDepartements.setText(String.valueOf(departements.size()));
        }
        rafraichirDiagramme();


        // selection du departement dans le tableau 
        tableDepartements.getSelectionModel().selectedItemProperty().addListener((o, oldV, newV) -> {
            departementSelectionne = newV;

            if (newV != null) {
                List<Employe> emps = EmployeDAO.chargerParDepartement(newV);
                tableEmployes.getItems().setAll(emps);
            } else {
                tableEmployes.getItems().clear();
            }
        });


        // actions bouton
        btnSave.setOnAction(e -> {
            try{
                Departement d = creerDepartement(tfNom, cbResponsable, taDesc);
                if(departementSelectionne != null){
                    int index = departements.indexOf(departementSelectionne);
                    departements.set(index,d);
                    departementSelectionne = null;
                } else {
                    departements.add(d);
                }
                DepartementDAO.sauvegarder(departements);
                tableDepartements.getItems().setAll(departements);
                clearForm(tfNom,cbResponsable,taDesc);
                lblTotalDepartements.setText(String.valueOf(departements.size()));
                rafraichirDiagramme();

            } catch(EmployeException ex){
                new Alert(Alert.AlertType.ERROR, ex.getMessage()).show();
            }
        });

        btnModify.setOnAction(e -> {
            if(departementSelectionne != null){
                tfNom.setText(departementSelectionne.getNom());
                taDesc.setText(departementSelectionne.getDescription());
                String resp = departementSelectionne.getResponsable()!=null? departementSelectionne.getResponsable():"NON DEFINI";
                cbResponsable.setValue(resp);
                rafraichirDiagramme();

            } else {
                new Alert(Alert.AlertType.WARNING,"Sélectionnez un département à modifier").show();
            }
        });

        btnDelete.setOnAction(e -> {
            if(departementSelectionne != null){
                departements.remove(departementSelectionne);
                DepartementDAO.sauvegarder(departements);
                tableDepartements.getItems().setAll(departements);
                departementSelectionne=null;
                clearForm(tfNom,cbResponsable,taDesc);
                tableEmployes.getItems().clear();
                lblTotalDepartements.setText(String.valueOf(departements.size()));
                rafraichirDiagramme();

            } else {
                new Alert(Alert.AlertType.WARNING,"Sélectionnez un département à supprimer").show();
            }
        });
    }

    // methode créer department mais coté,frontend
    private Departement creerDepartement(TextField tfNom, ComboBox<String> cbResp, TextArea taDesc) throws EmployeException {
        if(tfNom.getText().isEmpty() || taDesc.getText().isEmpty()){
            throw new EmployeException("Nom et description obligatoires");
        }
        String resp = (cbResp.getValue()==null || cbResp.getValue().isEmpty())?"NON DEFINI":cbResp.getValue();
        Departement d = new Departement(tfNom.getText(), null, taDesc.getText());
        d.setResponsable(resp);
        return d;
    }

    private void clearForm(TextField tfNom, ComboBox<String> cbResp, TextArea taDesc){
        tfNom.clear();
        cbResp.setValue(null);
        taDesc.clear();
    }




    private VBox creerDiagramme() {

        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Départements");

        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Nombre d'employés");

        chart = new BarChart<>(xAxis, yAxis);
        chart.setLegendVisible(false);
        chart.setAnimated(false);

        series = new XYChart.Series<>();
        chart.getData().add(series);

        VBox box = new VBox(10, new Label("Statistiques des départements"), chart);
        box.setPadding(new Insets(15));
        box.setStyle("-fx-background-color:white; -fx-background-radius:12;");
        VBox.setVgrow(chart, Priority.ALWAYS);

        return box;
    }



    private void rafraichirDiagramme() {

        series.getData().clear();

        List<Departement> departements = DepartementDAO.charger();

        for (Departement dep : departements) {

            int nbEmployes = EmployeDAO.compterParDepartement(dep);

            series.getData().add(
                new XYChart.Data<>(dep.getNom(), nbEmployes)
            );
        }
    }


}
