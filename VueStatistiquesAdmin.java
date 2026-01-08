package vue.admin.interfaces;

import javafx.geometry.Side;

import java.util.Map;

import javafx.scene.Node;


import dao.DepartEmployeDAO;
import dao.DepartementDAO;
import dao.EmployeDAO;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.chart.*;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
//import javax.swing.plaf.synth.Region;
import javafx.scene.shape.Circle;

import javafx.scene.layout.*;
import javafx.scene.paint.Color;

public class VueStatistiquesAdmin extends VBox {

    public VueStatistiquesAdmin() {
        int totalEmployes = EmployeDAO.charger().size();
        double masseSalariale = EmployeDAO.calculerMasseSalariale();
        String masseFormatee = formaterMontant(masseSalariale) + " FCFA";
        double salaireMoyen = EmployeDAO.calculerSalaireMoyen() ;
        String salaireMoyenFormate = formaterMontant(salaireMoyen) + " FCFA" ;
        String ageMoyen = EmployeDAO.calculerAgeMoyen() + " ans" ;

        //int totalEmployes = EmployeDAO.charger().size();
        int totalDeparts = DepartEmployeDAO.charger().size();

        double turnover = totalEmployes == 0 ? 0 :
            (double) totalDeparts / totalEmployes * 100;
        String turnoverFormate = turnover + " %" ;




        // configuration globale
        setSpacing(25);
        setPadding(new Insets(25));
        setStyle("-fx-background-color: #F4F6F9;");

        DropShadow shadow = new DropShadow(8, Color.rgb(0,0,0,0.15));

        // titre
        Label titre = new Label("Statistiques & Dashboard");
        titre.setStyle("-fx-font-size: 26px; -fx-font-weight: bold;");
        titre.setTextFill(Color.web("#2F80ED"));

        // hbox du haut
        HBox topStats = new HBox(20);
        topStats.setAlignment(Pos.CENTER);

        VBox blocTotalEmployes = creerBlocStat("Total employés", String.valueOf(totalEmployes), shadow);
        VBox blocMasseSalariale = creerBlocStat("Masse salariale", masseFormatee  , shadow);
        VBox blocTurnover = creerBlocStat("Turnover", turnoverFormate, shadow);
        VBox blocSalaireMoyen = creerBlocStat("Salaire moyen", salaireMoyenFormate , shadow);
        VBox blocAgeMoyen = creerBlocStat("Âge moyen", ageMoyen , shadow);

        blocTotalEmployes.setStyle("-fx-background-color : #42D3F2; -fx-background-radius: 12") ;
        blocMasseSalariale.setStyle("-fx-background-color : #FE9A37; -fx-background-radius: 12") ;
        blocTurnover.setStyle("-fx-background-color : #FF2056; -fx-background-radius: 12") ;
        blocSalaireMoyen.setStyle("-fx-background-color : #ED6AFF; -fx-background-radius: 12") ;
        blocAgeMoyen.setStyle("-fx-background-color : #2B7FFF; -fx-background-radius: 12") ;

        topStats.getChildren().addAll(
                blocTotalEmployes,
                blocMasseSalariale,
                blocTurnover,
                blocSalaireMoyen,
                blocAgeMoyen
        );

        // hobox du bas
        HBox chartsBox = new HBox(20);
        chartsBox.setAlignment(Pos.CENTER);

        /* ===== Camembert par département ===== */
        PieChart pieDepartement = new PieChart();
        Map<String, Integer> statsDep = EmployeDAO.statsParDepartement();

        for (Map.Entry<String, Integer> entry : statsDep.entrySet()) {
            pieDepartement.getData().add(
                new PieChart.Data(entry.getKey(), entry.getValue())
            );
        }


        pieDepartement.setTitle("Employés par département");
        pieDepartement.setLegendSide(Side.BOTTOM);
        pieDepartement.setLabelsVisible(false);
        pieDepartement.setClockwise(true);
        pieDepartement.setStartAngle(90);
        pieDepartement.setMinSize(320, 320);
        pieDepartement.setPrefSize(360, 360);
        pieDepartement.setMaxSize(380, 380);
        pieDepartement.setPrefWidth(400) ;
        pieDepartement.setPrefHeight(400) ;

        pieDepartement.setStyle("""
            -fx-pie-inner-radius: 60%;
        """);
        pieDepartement.getData().forEach(d -> {
            d.getNode().setStyle("""
                -fx-border-color: white;
                -fx-border-width: 2px;
            """);
        });


    

        // Cercle blanc au centre (effet donut)
        StackPane donutPane = new StackPane(pieDepartement);
        donutPane.setAlignment(Pos.CENTER);
        //donutPane.setTranslateX(20) ;
        //donutPane.setTranslateY(-100) ;

        // VRAI trou avec Circle
        Circle hole = new Circle();
        hole.setFill(Color.WHITE); // même couleur que le fond du bloc
        hole.setMouseTransparent(true);

        // le trou s'adapte automatiquement à la taille du camembert
        hole.radiusProperty().bind(
            pieDepartement.widthProperty().divide(5)
        );
        hole.setTranslateY(-25) ;

        donutPane.getChildren().add(hole);




        VBox blocDepartement = creerBlocGraphique(donutPane, shadow);






        // camembert par genre
        PieChart pieGenre = new PieChart();
        pieGenre.setTitle("Employés par genre");
        pieGenre.setLegendSide(Side.BOTTOM);
        pieGenre.setLabelsVisible(true); 
        pieGenre.setClockwise(true);
        pieGenre.setStartAngle(90);

        // données
        Map<String, Integer> statsGenre = EmployeDAO.statsParGenre();

        for (Map.Entry<String, Integer> entry : statsGenre.entrySet()) {
            pieGenre.getData().add(
                new PieChart.Data(entry.getKey(), entry.getValue())
            );
        }

        // tailles 
        pieGenre.setPrefSize(450, 450);
        pieGenre.setMinSize(450, 450);
        pieGenre.setMaxSize(450, 450);

        VBox blocGenre = creerBlocGraphique(pieGenre, shadow);





        // diagramme en batonet hirizontale pour 
        CategoryAxis yAxis = new CategoryAxis();
        NumberAxis xAxis = new NumberAxis();
        xAxis.setLabel("Nombre d'employés");

        BarChart<Number, String> barContrats =
                new BarChart<>(xAxis, yAxis);

        barContrats.setTitle("Répartition par contrat");
        barContrats.setLegendVisible(false);
        barContrats.setCategoryGap(5);
        barContrats.setBarGap(1);

        // données
        Map<String, Integer> statsContrats = EmployeDAO.statsParContrat();
        XYChart.Series<Number, String> serie = new XYChart.Series<>();

        for (Map.Entry<String, Integer> entry : statsContrats.entrySet()) {
            serie.getData().add(
                new XYChart.Data<>(entry.getValue(), entry.getKey())
            );
        }

        barContrats.getData().add(serie);
        // block graphique
        yAxis.setTickLabelFont(
            javafx.scene.text.Font.font("Arial", 16)
        );

        xAxis.setTickLabelFont(
            javafx.scene.text.Font.font("Arial", 14)
        );


        VBox blocContrats = creerBlocGraphique(barContrats, shadow);

        chartsBox.getChildren().addAll(blocDepartement, blocGenre, blocContrats);

        // ajout des block dans le container
        getChildren().addAll(titre, topStats, chartsBox);
    }

    // methode pour la cration des block statisqtique
    private VBox creerBlocStat(String titre, String valeur, DropShadow shadow) {
        Label lblValeur = new Label(valeur);
        lblValeur.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill : #fff");

        Label lblTitre = new Label(titre);
        lblTitre.setTextFill(Color.WHITE);
        lblTitre.setStyle("-fx-font-size: 20px;") ;

        VBox bloc = new VBox(10, lblValeur, lblTitre);
        bloc.setAlignment(Pos.CENTER);
        bloc.setPrefSize(200, 150);
        bloc.setPadding(new Insets(15));
        bloc.setStyle("-fx-background-radius: 12;");
        bloc.setPrefWidth(250) ;
        bloc.setPrefHeight(190) ;
        bloc.setEffect(shadow);

        return bloc;
    }

    // methode pour la creation des block graphiques
    private VBox creerBlocGraphique(Node graphique, DropShadow shadow) {
        VBox bloc = new VBox(graphique);
        bloc.setPadding(new Insets(15));
        bloc.setPrefSize(450, 400);
        bloc.setStyle("-fx-background-color: white; -fx-background-radius: 12;");
        bloc.setEffect(shadow);
        VBox.setVgrow(graphique, Priority.ALWAYS);
        return bloc;
    }



    private String formaterMontant(double montant) {

        if (montant >= 1_000_000_000) {
            return String.format("%.1fB", montant / 1_000_000_000);
        }

        if (montant >= 1_000_000) {
            return String.format("%.1fM", montant / 1_000_000);
        }

        if (montant >= 1_000) {
            return String.format("%.1fK", montant / 1_000);
        }

        return String.valueOf((long) montant);
    }

}
