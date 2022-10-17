package comp1140.ass2.gui.elements;

import comp1140.ass2.CatanDiceExtra;
import comp1140.ass2.GameState;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class ResourceRoller extends ImageView {

    ResourceRoller(){
        super(new Image("file:assets/dice.png"));
        this.setLayoutX(50);
        this.setLayoutY(440);
        this.setPreserveRatio(true);
        this.setFitHeight(80);
        this.setTranslateX(-60);

    }
}
