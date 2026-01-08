package vue.manager;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.authentification.CompteUtilisateur;

public class FenetreManager extends Stage {

    public FenetreManager(CompteUtilisateur compte) {
        setTitle("Espace Manager - " + compte.getNomUtilisateur());
        setWidth(400);
        setHeight(200);

        VBox root = new VBox(20);
        root.getChildren().add(new Label("Bienvenue Manager : " + compte.getNomUtilisateur()));

        Scene scene = new Scene(root);
        setScene(scene);
    }
}
