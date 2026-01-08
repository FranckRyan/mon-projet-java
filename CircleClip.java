// classe qui permet de créé le style circulaire pour les photos de profils
package util;

import javafx.scene.shape.Circle;

public class CircleClip extends Circle {

    public CircleClip(double rayon) {
        // Centre X = rayon, Centre Y = rayon, Rayon = rayon
        super(rayon, rayon, rayon);
    }
}
