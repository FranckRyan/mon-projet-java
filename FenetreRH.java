package vue.rh;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.authentification.CompteUtilisateur;

public class FenetreRH extends Stage {

    public FenetreRH(CompteUtilisateur compte) {
        setTitle("Espace RH - " + compte.getNomUtilisateur());
        setWidth(400);
        setHeight(200);

        VBox root = new VBox(20);
        root.getChildren().add(new Label("Bienvenue RH : " + compte.getNomUtilisateur()));

        Scene scene = new Scene(root);
        setScene(scene);
    }
}
