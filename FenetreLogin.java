// fentre de login
package vue.login;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.scene.effect.ColorAdjust;

import model.authentification.CompteUtilisateur;
import model.authentification.GestionCompte;

import java.util.List;
import javax.swing.text.Position;


public class FenetreLogin extends Application {

    // Liste de tous les comptes chargés depuis le fichier comptes.dat
    private List<CompteUtilisateur> comptes;

    public static void main(String[] args) {
        launch(args); // Démarre l'application JavaFX
    }

    @Override
    public void start(Stage primaryStage) {

        // Charger les comptes depuis le fichier comptes.dat
        comptes = GestionCompte.chargerComptes();

        // image de fond
        Image bgImage = new Image("file:resources/images/fond_login_3.jpg");
        BackgroundImage bg = new BackgroundImage(bgImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, true, true));

        // StackPane permet de superposer les éléments (fond + bloc de connexion)
        StackPane root = new StackPane();
        root.setBackground(new Background(bg));

        // ====== BLOC VERRE (glassPane) ======
        VBox glassPane = new VBox(15);
        glassPane.setAlignment(Pos.CENTER);
        glassPane.setPadding(new Insets(30));
        glassPane.setPrefHeight(400); // hauteur fixe
        glassPane.setMinHeight(400);  // empêche de rétrécir
        glassPane.setMaxHeight(400);  // empêche d'agrandir
        glassPane.setPrefWidth(350);
        glassPane.setMinWidth(350);
        glassPane.setMaxWidth(350);


        glassPane.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.3);" + // semi-transparent
                "-fx-background-radius: 15;" +
                "-fx-border-color: white;" +
                "-fx-border-radius: 15;" +
                "-fx-border-width: 2;"
        );

        // ====== TITRE LOGIN ======
        Label title = new Label("LOGIN");
        title.setFont(new Font("Arial Bold", 28));
        title.setTextFill(Color.WHITE);

        title.setTranslateY(-50); // haut

        // ====== CHAMP USERNAME ======
        HBox userBox = new HBox(10);
        userBox.setAlignment(Pos.CENTER_LEFT);
        userBox.setTranslateY(-10); // haut

        

        // Icône utilisateur
        ImageView userIcon = new ImageView(new Image("file:resources/icons/user.png"));
        userIcon.setTranslateX(15) ;
        ColorAdjust colorAdjustuser = new ColorAdjust();
        colorAdjustuser.setBrightness(1.0); // rend blanc si icône noire
        userIcon.setEffect(colorAdjustuser);
        userIcon.setFitHeight(20);
        userIcon.setFitWidth(20);
        
        

        // Champ texte pour l'email / username
        TextField tfUser = new TextField();
        tfUser.setPromptText("Username");
        tfUser.setStyle( "-fx-background-color: transparent;" +
                        "-fx-border-width: 0 0 2 0;" +
                        "-fx-border-color: white;" +
                        "-fx-text-fill: white;" +
                        "-fx-prompt-text-fill: rgba(255,255,255,0.6);");
        tfUser.setPrefWidth(220);
        tfUser.setTranslateX(10) ;

        userBox.getChildren().addAll(userIcon, tfUser);

        // ====== CHAMP PASSWORD ======
        ImageView lockIcon = new ImageView(new Image("file:resources/icons/lock.png"));
        lockIcon.setTranslateX(8);
        
        ColorAdjust colorAdjustlock = new ColorAdjust();
        colorAdjustlock.setBrightness(1.0); // rend blanc si icône noire
        lockIcon.setEffect(colorAdjustlock);
        lockIcon.setFitHeight(20);
        lockIcon.setFitWidth(20);
        // Champ masqué
        PasswordField pfPassword = new PasswordField();
        pfPassword.setPromptText("Mot de passe");
        pfPassword.setStyle( "-fx-background-color: transparent;" +
                            "-fx-border-width: 0 0 2 0;" +
                            "-fx-border-color: white;" +
                            "-fx-text-fill: white;" +
                            "-fx-prompt-text-fill: rgba(255,255,255,0.6);");
        pfPassword.setPrefWidth(220);
        pfPassword.setTranslateX(10);
        

        // Champ texte visible pour basculer avec œil
        TextField tfPasswordVisible = new TextField();
        tfPasswordVisible.setPromptText("Mot de passe");
        tfPasswordVisible.setManaged(false);
        tfPasswordVisible.setVisible(false);
        tfPasswordVisible.setPrefWidth(220);
        tfPasswordVisible.setTranslateX(10);  // droite
        tfPasswordVisible.setStyle( "-fx-background-color: transparent;" +
                            "-fx-border-width: 0 0 2 0;" +
                            "-fx-border-color: white;" +
                            "-fx-text-fill: white;" +
                            "-fx-prompt-text-fill: rgba(255,255,255,0.6);");

        // Icône œil
        ImageView eyeIcon = new ImageView(new Image("file:resources/icons/eye.png"));
        eyeIcon.setTranslateX(-15);  
        // Appliquer une couleur blanche
        ColorAdjust colorAdjusteye = new ColorAdjust();
        colorAdjusteye.setBrightness(1.0); // rend blanc si icône noire
        eyeIcon.setEffect(colorAdjusteye);
        eyeIcon.setFitHeight(20);
        eyeIcon.setFitWidth(20);

        // Action clic pour basculer visibilité mot de passe
        eyeIcon.setOnMouseClicked(e -> {
            if (pfPassword.isVisible()) {
                tfPasswordVisible.setText(pfPassword.getText());
                pfPassword.setVisible(false);
                pfPassword.setManaged(false);
                tfPasswordVisible.setVisible(true);
                tfPasswordVisible.setManaged(true);
                
                
            } else {
                pfPassword.setText(tfPasswordVisible.getText());
                pfPassword.setVisible(true);
                pfPassword.setManaged(true);
                tfPasswordVisible.setVisible(false);
                tfPasswordVisible.setManaged(false);
            }
        });

        // Superposer les champs mot de passe
        StackPane passwordStack = new StackPane();
        passwordStack.getChildren().addAll(pfPassword, tfPasswordVisible);
        

        // Ajouter icône œil à droite
        HBox passBox = new HBox(lockIcon ,passwordStack, eyeIcon);
        passBox.setAlignment(Pos.CENTER);
        passBox.setSpacing(5);

        // ====== OPTIONS ======
        HBox optionsBox = new HBox(20);
        optionsBox.setAlignment(Pos.CENTER);
        optionsBox.setTranslateY(10);

        CheckBox rememberMe = new CheckBox("Se souvenir de moi");
        rememberMe.setTextFill(Color.WHITE);

        Label sessionUnique = new Label("Session unique");
        sessionUnique.setTextFill(Color.WHITE);
        sessionUnique.setStyle("-fx-underline: true;");

        optionsBox.getChildren().addAll(rememberMe, sessionUnique);

        // ====== BOUTON LOGIN ======
        Button btnLogin = new Button("Se connecter");
        btnLogin.setPrefWidth(250);
        btnLogin.setStyle("-fx-background-radius: 5; -fx-background-color: white; -fx-text-fill: black; -fx-height:50px");
        btnLogin.setTranslateY(20);

        Label lblForgot = new Label("Mot de passe oublié ?");
        lblForgot.setTextFill(Color.WHITE);
        lblForgot.setStyle("-fx-underline: true;");
        lblForgot.setTranslateY(30);

        // Action bouton login
        btnLogin.setOnAction(e -> {
            String username = tfUser.getText().trim();
            String password = pfPassword.isVisible() ? pfPassword.getText() : tfPasswordVisible.getText();

            CompteUtilisateur compte = GestionCompte.verifierLogin(comptes, username, password);
            if (compte != null) {
                ouvrirFenetreRole(compte);
                primaryStage.close();
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Nom utilisateur ou mot de passe incorrect !");
                alert.showAndWait();
            }
        });

        // Ajouter tous les éléments au bloc verre
        glassPane.getChildren().addAll(title, userBox, passBox, optionsBox, btnLogin, lblForgot);

        // Ajouter bloc au root
        root.getChildren().add(glassPane);

        // Scene principale
        Scene scene = new Scene(root, 1200, 600);
        primaryStage.setScene(scene);
        primaryStage.setResizable(false); // empêche l'utilisateur de modifier la taille
        primaryStage.setTitle("Login - Gestion des employés");
        primaryStage.show();
    }

    private void ouvrirFenetreRole(CompteUtilisateur compte) {
        String role = compte.getRole();
        switch (role) {
            case "ADMIN":
                new vue.admin.FenetreAdmin(compte).show();
                break;
            case "RH":
                new vue.rh.FenetreRH(compte).show();
                break;
            case "MANAGER":
                new vue.manager.FenetreManager(compte).show();
                break;
            default:
                System.out.println("Rôle inconnu !");
        }
    }
}
