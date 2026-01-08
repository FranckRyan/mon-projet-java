// interface accueil administrateur
package vue.admin.interfaces;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.effect.ColorInput;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import vue.admin.FenetreAdmin;



public class VueAccueilAdmin extends VBox {
    private FenetreAdmin fenetreAdmin;

    public VueAccueilAdmin(FenetreAdmin fenetreAdmin, String username) {
        this.fenetreAdmin = fenetreAdmin;
        setSpacing(30);           // espacement vertical entre les blocks
        setPadding(new Insets(20));
        setStyle("-fx-background-color: #F4F6F9;"); // fond de la zone centrale

        // premier block block horizontale
        HBox premierBlock = new HBox(20);  // espacement horizontal
        premierBlock.setStyle("-fx-background-color: white; -fx-background-radius: 15;");
        premierBlock.setPadding(new Insets(20));
        premierBlock.setPrefHeight(250);
        premierBlock.setAlignment(Pos.CENTER_LEFT);
        premierBlock.setMaxWidth(Double.MAX_VALUE);

        // ombre du block
        DropShadow shadow = new DropShadow();
        shadow.setRadius(15);           // flou de l’ombre
        shadow.setOffsetX(0);           // pas de décalage horizontal
        shadow.setOffsetY(5);           // ombre vers le bas
        shadow.setColor(Color.rgb(0, 0, 0, 0.25)); // ombre douce

        premierBlock.setEffect(shadow);





        // Left side : message de bienvenue
        VBox leftMessage = new VBox(10);
        Label bienvenue = new Label("Bienvenue " + username);
        bienvenue.setStyle("-fx-font-size: 24px; -fx-font-weight: bold ; -fx-text-fill: #2F80ED; ");
        Label slogan = new Label("Votre page d'accueil est votre allié : elle vous indique les tâches à accomplir pour gérer votre entreprise.");
        slogan.setWrapText(true);
        slogan.setStyle("-fx-font-size: 14px; -fx-text-fill: #555555;");

        leftMessage.getChildren().addAll(bienvenue, slogan);

        // Right side : cercles et image
        StackPane rightCircles = new StackPane();

        // Grand cercle
        Circle grand = new Circle(90, Color.web("#DBEAFE"));
        // Cercle intermédiaire
        Circle moyen = new Circle(70, Color.web("#8EC5FF"));
        // Petit cercle
        Circle petit = new Circle(50, Color.web("#2F80ED"));

        // Ajouter les cercles dans l'ordre
        rightCircles.getChildren().addAll(grand, moyen, petit);

        // Image au dessus des cercles
        ImageView image = new ImageView(new Image("file:resources/images/icone.png"));
        image.setFitWidth(150);
        image.setFitHeight(150);
        StackPane.setAlignment(image, Pos.TOP_CENTER);
        StackPane.setMargin(image, new Insets(0,0,0,0));

        rightCircles.getChildren().add(image);

        premierBlock.getChildren().addAll(leftMessage, rightCircles);
        HBox.setHgrow(leftMessage, Priority.ALWAYS);

        // second block
        VBox secondBlockContainer = new VBox(10);

        Label titreNotif = new Label("Notifications");
        titreNotif.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #2F80ED;");

        HBox secondBlock = new HBox(20);
        secondBlock.setStyle("-fx-background-color: white; -fx-background-radius: 15;");
        secondBlock.setPadding(new Insets(20));
        secondBlock.setAlignment(Pos.CENTER_LEFT);
        secondBlock.setPrefHeight(120);
        secondBlock.setMaxWidth(Double.MAX_VALUE);


        //ombre du block
        secondBlock.setEffect(shadow);

        // Left : icône + titre + message
        VBox leftSecond = new VBox(5);
        ImageView icone = new ImageView(new Image("file:resources/icons/notification.png"));
        icone.setFitWidth(40);
        icone.setFitHeight(40);
        // ColorAdjust pour modifier couleur
        ColorAdjust colorAdjust = new ColorAdjust();
        colorAdjust.setBrightness(0); // garde la luminosité normale
        colorAdjust.setHue(0.6); // valeur entre -1 et 1 pour la teinte
        icone.setEffect(colorAdjust);
                

        Label titre = new Label("Titre notification");
        titre.setStyle("-fx-font-weight: bold; -fx-font-size: 16px;");
        Label message = new Label("Voici un message de notification.");
        message.setWrapText(true);

        leftSecond.getChildren().addAll(icone, titre, message);

        // Right : bouton "Gérer"
        Button btnGerer = new Button("Gérer");
        btnGerer.setStyle("-fx-background-color: #2F80ED; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8;");
        btnGerer.setCursor(javafx.scene.Cursor.HAND);
        btnGerer.setEffect(new DropShadow(5, Color.GRAY));
        HBox.setHgrow(leftSecond, Priority.ALWAYS);
        secondBlock.getChildren().addAll(leftSecond, btnGerer);

        secondBlockContainer.getChildren().addAll(titreNotif, secondBlock);

        // troisieme block
        VBox actionsContainer = new VBox(10);

        Label titreActions = new Label("Vos actions");
        titreActions.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #2F80ED;");

        Label messageActions = new Label("Que souhaitez-vous faire ?");
        messageActions.setStyle("-fx-text-fill: #555555;");

        GridPane gridActions = new GridPane();
        gridActions.setHgap(50);
        gridActions.setVgap(20);

        String[] titresBoutons = {"Gestion des Employés", "Gestion des Postes", "Gestion des Départements", "Gestion Contrats", "Statistiques et Dashboard", "Paramètres"};
        String[] iconesBoutons = {"users.png", "briefcase.png", "building.png", "clipboard.png", "chart-line-up.png", "gear.png"};
        String[] couleurs = {
                            "#05DF72", // bleu clair
                            "#FF8904", // vert clair
                            "#C27AFF", // orange clair
                            "#42D3F2", // rose clair
                            "#EC253F", // violet clair
                            "#57534D"  // cyan clair
                        };


        for (int i = 0; i < 6; i++) {
            final int index = i; 
            VBox boutonBlock = new VBox(5);
            boutonBlock.setAlignment(Pos.CENTER);
            boutonBlock.setPadding(new Insets(10));
            boutonBlock.setStyle(
                                "-fx-background-color: " + couleurs[i] + ";" +
                                "-fx-background-radius: 15;"
                            );
            

            boutonBlock.setCursor(javafx.scene.Cursor.HAND);
            boutonBlock.setEffect(new DropShadow(5, Color.GRAY));
            boutonBlock.setPrefWidth(400);
            



            ImageView ic = new ImageView(new Image("file:resources/icons/" + iconesBoutons[i]));
            ic.setFitWidth(40);
            ic.setFitHeight(40);
            ColorAdjust blanc = new ColorAdjust();
            blanc.setBrightness(1.0);
            ic.setEffect(blanc);

            Label lbl = new Label(titresBoutons[i]);
            lbl.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");

            boutonBlock.getChildren().addAll(ic, lbl);

            int row = i / 3;
            int col = i % 3;
            gridActions.add(boutonBlock, col, row);
            boutonBlock.setOnMouseEntered(e ->
            boutonBlock.setStyle(
                "-fx-background-color: derive(" + couleurs[index] + ", -10%);" +
                "-fx-background-radius: 15;"
                )
            );

            boutonBlock.setOnMouseExited(e ->
                boutonBlock.setStyle(
                    "-fx-background-color: " + couleurs[index] + ";" +
                    "-fx-background-radius: 15;"
                )
            );

            // ici on ajoute le clic pour ouvrir le formulaire
           if(titresBoutons[i].equals("Gestion des Employés")) {
                boutonBlock.setOnMouseClicked(e -> {
                    // On affiche le formulaire DANS la zone centrale
                    fenetreAdmin.afficherInterface(new VueEmployeFormulaire(fenetreAdmin));
                });
            }
        }

        actionsContainer.getChildren().addAll(titreActions, messageActions, gridActions);

        // ajouter tpus les block dans le container
        getChildren().addAll(premierBlock, secondBlockContainer, actionsContainer);

    }
}
