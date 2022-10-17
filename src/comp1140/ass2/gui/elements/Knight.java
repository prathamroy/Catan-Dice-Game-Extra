package comp1140.ass2.gui.elements;

import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;


public class Knight extends ImageView {
    private final int id;
    private final char owner;

    private final boolean isUsed;

    Knight(int id,  char owner, boolean isUsed){
        super(new Image("file:assets/knight.png"));
        this.id = id;
        this.isUsed = isUsed;
        this.owner = owner;
        this.setLayoutX(0);
        this.setLayoutY(0);
        this.setTranslateX(-20);
        this.setPreserveRatio(true);
        this.setFitWidth(40);
        ColorAdjust adjustment = new ColorAdjust();


        if(owner == 'w'){
            if(isUsed){
                adjustment.setHue(225);
                adjustment.setSaturation(50);
            }else{
                adjustment.setHue(240);
                adjustment.setSaturation(100);
            }
        }else{
            if(isUsed){
                adjustment.setHue(0);
                adjustment.setSaturation(62);
            }else{
                adjustment.setHue(0);
                adjustment.setSaturation(100);
            }
        }
        this.setEffect(adjustment);
    }

    @Override
    public String toString() {
        return "K" + ((id >=10) ? id : "0" + id);
    }
}
