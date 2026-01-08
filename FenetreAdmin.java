// fenetre principale
package vue.admin;

import javafx.scene.layout.Region;


//import javax.swing.plaf.synth.Region;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
//import javafx.scene.layout.Region;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import model.authentification.CompteUtilisateur;
import util.CircleClip;
import vue.admin.interfaces.VueAccueilAdmin;
import vue.admin.interfaces.VueContratsAdmin;
import vue.admin.interfaces.VueDepartementsAdmin;
import vue.admin.interfaces.VueEmployesAdmin;
import vue.admin.interfaces.VuePostesAdmin;
import vue.admin.interfaces.VueStatistiquesAdmin;
import javafx.scene.effect.ColorAdjust;

public class FenetreAdmin extends Stage {

    /* ===================== DONNÉES ===================== */
    private CompteUtilisateur compte;

    /* ===================== LAYOUTS PRINCIPAUX ===================== */
    private BorderPane root;
    private VBox navVerticale;
    private HBox barreHorizontale;
    private StackPane zoneContenu;
    private VueEmployesAdmin vueEmployesAdmin;

    // zone centrale où s'affiche les interfaces

   // bouton actifi pour le menu actif
    private Button boutonActif;

    private static final String STYLE_BOUTON_NORMAL =
        "-fx-background-color: rgba(255,255,255,0.1);" + // fond léger
        "-fx-text-fill: white;" +
        "-fx-font-size: 14px;" +
        "-fx-background-radius: 8;";

 
    private static final String STYLE_BOUTON_ACTIF =
        "-fx-background-color: rgba(255,255,255,0.25);" + // plus visible
        "-fx-text-fill: white;" +
        "-fx-font-size: 14px;" +
        "-fx-font-weight: bold;" +
        "-fx-background-radius: 8;" +
        "-fx-border-color: white;" +          // barre de sélection
        "-fx-border-width: 0 0 0 4;" +
        "-fx-border-radius: 8 0 0 8;";


    // etat du menu
    private boolean menuReduit = false;

    // couleurs
    private static final String BLEU_NAV = "#2F80ED";          // Bleu doux pour nav verticale
    private static final String FOND_CENTRAL = "#F4F6F9";     // Couleur du fond central
    private static final String BLANC = "#FFFFFF";            // Blanc pour textes et icônes

    public FenetreAdmin(CompteUtilisateur compte) {
        this.compte = compte;

        setTitle("Espace Administrateur");
        setWidth(1200);
        setHeight(700);
        setMaximized(true);

        // Initialisation du layout principal
        initialiserLayouts();
        creerZoneContenu();

        // Création des différentes sections
        creerNavVerticale();
        creerBarreHorizontale();
        


        // Définition de la scène
        Scene scene = new Scene(root);
        setScene(scene);
    }

    // Initialisation du layout racine (BorderPane)
    private void initialiserLayouts() {
        root = new BorderPane();
    }

    //Création de la barre de navigation verticale (à gauche)
     
    private void creerNavVerticale() {
        navVerticale = new VBox(20);
        navVerticale.setPadding(new Insets(20));
        navVerticale.setPrefWidth(200);
        navVerticale.setStyle("-fx-background-color: " + BLEU_NAV + ";");

        // profil admin en haut
        ImageView photoAdminVertical = new ImageView(
                new Image("file:resources/images/profil/024.jpg")
        );
        photoAdminVertical.setFitWidth(80);
        photoAdminVertical.setFitHeight(80);
        photoAdminVertical.setClip(new CircleClip(40));

        Label nomAdminVertical = new Label(compte.getNomUtilisateur());
        nomAdminVertical.setTextFill(Color.web(BLANC));
        nomAdminVertical.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        VBox blocProfilVertical = new VBox(10, photoAdminVertical, nomAdminVertical);
        blocProfilVertical.setAlignment(Pos.CENTER);

        // menu principale avec les options
        VBox menu = new VBox(15);
       // Bouton Accueil
        Button btnAccueil = creerBoutonMenu(
            "Accueil",
            "home.png",
            () -> afficherInterface(new VueAccueilAdmin(this , compte.getNomUtilisateur()))
        );

        // Bouton Employés
        Button btnEmployes = creerBoutonMenu(
            "Employés",
            "users.png",
            //() -> afficherInterface(new VueEmployesAdmin(this))
            () -> {
                vueEmployesAdmin = new VueEmployesAdmin(this);
                afficherInterface(vueEmployesAdmin);
            }
        );

         // Bouton Employés
        Button btnDepartement = creerBoutonMenu(
            "Départements",
            "building.png",
            () -> afficherInterface(new VueDepartementsAdmin(this))
        );

         // Bouton Employés
        Button btnPoste = creerBoutonMenu(
            "Postes",
            "briefcase.png",
            () -> afficherInterface(new VuePostesAdmin(this))
        );

         // Bouton Employés
        Button btnContrat = creerBoutonMenu(
            "Contrats",
            "clipboard.png",
            () -> afficherInterface(new VueContratsAdmin(this))
        );

         // Bouton Employés
        Button btnStatistiques = creerBoutonMenu(
            "Statistiques",
            "chart-line-up.png",
            () -> afficherInterface(new VueStatistiquesAdmin())

            
        );

           // Bouton Employés
        Button btnDeconnexion = creerBoutonMenu(
            "Déconnexion",
            "sign-out.png",
            () -> afficherInterface(new VueEmployesAdmin(this))

            
        );

        btnDeconnexion.setTranslateY(100) ;





        // Ajouter les boutons au menu
        menu.getChildren().addAll(btnAccueil, btnEmployes , btnDepartement , btnPoste , btnContrat , btnStatistiques , btnDeconnexion);
        menu.setTranslateY(20) ;

        // Interface affichée par défaut au lancement
        changerBoutonActif(btnAccueil);
        afficherInterface(new VueAccueilAdmin(this , compte.getNomUtilisateur()));


        VBox.setVgrow(menu, Priority.ALWAYS);
        

        navVerticale.getChildren().addAll(blocProfilVertical, menu);
        root.setLeft(navVerticale);
    }

    //Création de la barre horizontale supérieure
    private void creerBarreHorizontale() {
        barreHorizontale = new HBox(15);
        barreHorizontale.setPadding(new Insets(10, 20, 10, 20));
        barreHorizontale.setAlignment(Pos.CENTER_LEFT);
        barreHorizontale.setStyle("-fx-background-color: " + BLANC + ";");
        barreHorizontale.setEffect(new DropShadow(5, Color.LIGHTGRAY));
        
                // Réduire la hauteur
        barreHorizontale.setPrefHeight(50);  // hauteur préférée
        barreHorizontale.setMinHeight(50);   // hauteur minimale
        barreHorizontale.setMaxHeight(50);   // hauteur maximale
       


        // Ombre en bas
        DropShadow ombreBas = new DropShadow();
        ombreBas.setOffsetY(2);          // décalage vertical de l'ombre
        ombreBas.setColor(Color.rgb(0, 0, 0, 0.15)); // couleur noire avec 15% d'opacité
        ombreBas.setRadius(4);           // flou de l'ombre
        ombreBas.setSpread(0.1);         // étalement léger

        barreHorizontale.setEffect(ombreBas);


        // Bloc logo + nom entreprise 
        ImageView logo = new ImageView(new Image("file:resources/images/logo.png"));
        logo.setFitWidth(50);
        logo.setFitHeight(50);

        Label nomEntreprise = new Label("R-404 Tech");
        nomEntreprise.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        nomEntreprise.setTextFill(Color.web("#fff"));

        HBox blocLogo = new HBox(5, logo, nomEntreprise);
        blocLogo.setAlignment(Pos.CENTER_LEFT);
        blocLogo.setStyle("-fx-background-color: " + BLEU_NAV + "; -fx-padding: 5;");
        blocLogo.setTranslateX(-20);
        blocLogo.setMinHeight(50) ;
        blocLogo.setPrefWidth(200) ;


        // Bouton burger 
        Button btnBurger = new Button("");
        btnBurger.setStyle("-fx-background-color: transparent; -fx-font-size: 18px;");
        btnBurger.setCursor(Cursor.HAND);
        btnBurger.setOnAction(e -> reduireMenu());
        btnBurger.setTranslateX(-10) ;

        // Titre interface 
        Label titre = new Label("Accueil");
        titre.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        titre.setTranslateX(-10) ;

        // Barre de recherche 
        TextField recherche = new TextField();
        recherche.setPromptText("Rechercher...");

        recherche.textProperty().addListener((obs, oldText, newText) -> {
            if (vueEmployesAdmin != null) {
                vueEmployesAdmin.rechercherEmploye(newText);
            }
        });


        Button btnRecherche = new Button();
        btnRecherche.setGraphic(new ImageView(
                new Image("file:resources/icons/search.png")
        ));
        btnRecherche.setStyle("-fx-background-color: transparent;");
        btnRecherche.setCursor(Cursor.HAND);

        HBox boxRecherche = new HBox(recherche, btnRecherche);
        boxRecherche.setAlignment(Pos.CENTER);

        // Notifications 
        ImageView cloche = new ImageView(
                new Image("file:resources/icons/notification.png")
        );
        cloche.setFitWidth(20);
        cloche.setFitHeight(20);

        Label nbNotif = new Label("3");
        nbNotif.setStyle(
                "-fx-background-color: red; -fx-text-fill: white; -fx-font-size: 10px;" +
                "-fx-padding: 2 5 2 5; -fx-background-radius: 10;"
        );

        StackPane notifPane = new StackPane(cloche, nbNotif);
        StackPane.setAlignment(nbNotif, Pos.TOP_RIGHT);

        // Profil admin sur barre horizontale 
        Label nomAdminHorizontal = new Label(compte.getNomUtilisateur());
        nomAdminHorizontal.setStyle("-fx-font-weight: bold;");

        ImageView photoAdminHorizontal = new ImageView(
                new Image("file:resources/images/profil/024.jpg")
        );
        photoAdminHorizontal.setFitWidth(40);
        photoAdminHorizontal.setFitHeight(40);
        photoAdminHorizontal.setClip(new CircleClip(20));

        HBox profil = new HBox(10, nomAdminHorizontal, photoAdminHorizontal);
        profil.setAlignment(Pos.CENTER);
        profil.setCursor(Cursor.HAND);

        // Espace flexible 
        Region espace = new Region();
        HBox.setHgrow(espace, Priority.ALWAYS);

        // Assemblage barre horizontale
        barreHorizontale.getChildren().addAll(
                blocLogo, btnBurger, titre, espace, boxRecherche, notifPane, profil
        );

        root.setTop(barreHorizontale);
    }

    // zone centrale dynamique


    // Crée la zone centrale du layout

    private void creerZoneContenu() {

        zoneContenu = new StackPane();

        // Couleur de fond de la zone centrale
        zoneContenu.setStyle(
            "-fx-background-color: #F4F6F8;"
        );

        // Marge interne
        zoneContenu.setPadding(new Insets(20));
        root.setCenter(zoneContenu);
    }

    public void afficherInterface(javafx.scene.Node vue) {
        zoneContenu.getChildren().clear();
        zoneContenu.getChildren().add(vue);
    }



    private Button creerBoutonMenu(String texte, String icone, Runnable action) {

        // Création de l'icône 
        ImageView icon = new ImageView(
            new Image("file:resources/icons/" + icone)
        );
        icon.setFitWidth(20);
        icon.setFitHeight(20);

        // Rendre l'icône blanche (utile si l'image est noire)
        ColorAdjust colorAdjust = new ColorAdjust();
        colorAdjust.setBrightness(1.0);
        icon.setEffect(colorAdjust);

        // Création du bouton
        Button btn = new Button(texte, icon);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setCursor(Cursor.HAND);

        // Style initial : bouton non actif
        btn.setStyle(STYLE_BOUTON_NORMAL);

        // Action au clic
        btn.setOnAction(e -> {

            // Met à jour le bouton actif visuellement
            changerBoutonActif(btn);

            // Exécute l'action associée (changer l'interface)
            action.run();
        });

        return btn;
    }


    private void reduireMenu() {
        //menuReduit = !menuReduit;
        //navVerticale.setPrefWidth(menuReduit ? 80 : 250);
        
    }

    private void changerBoutonActif(Button nouveauBouton) {

        // Si un bouton était déjà actif, on lui remet le style normal
        if (boutonActif != null) {
            boutonActif.setStyle(STYLE_BOUTON_NORMAL);
        }

        // Appliquer le style "actif" au bouton cliqué
        nouveauBouton.setStyle(STYLE_BOUTON_ACTIF);

        // Mémoriser ce bouton comme étant le bouton actif
        boutonActif = nouveauBouton;
    }

}
