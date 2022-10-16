package comp1140.ass2.gui.elements;

import comp1140.ass2.Building;
import comp1140.ass2.GameState;
import javafx.scene.Group;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;

public class Castles extends Group {
    public Castles(GameState g){
        double[] locs = new double[]{250, 100, 950, 100, 250, 600, 950, 600};
        for(int i = 0; i < 4; i++){
            String colour = "WHITE";
            if(g.getX().hasBuilding(Building.BuildingType.CASTLE, i)){
                colour = "RED";
                //RED
            }else if(g.getW().hasBuilding(Building.BuildingType.CASTLE, i)){
                colour = "BLUE";
                //BLUE
            }
            Castle c = new Castle(locs[2*i], locs[2*i+1], colour);
            this.getChildren().add(c);
        }
    }

    class Castle extends ImageView{
        Castle(double x, double y, String colour){
            super(new Image("file:assets/castle.png"));
            this.setX(x);
            this.setY(y);
            this.setTranslateX(-40);
            this.setTranslateY(-40);
            this.setPreserveRatio(true);
            this.setFitWidth(80);
            if(!colour.equals("WHITE")){
                setTint(colour);
            }
        }

        void setTint(String colour){
            ColorAdjust adjust = new ColorAdjust();
            if(colour.equals("BLUE")){
                adjust.setHue(240);
                adjust.setSaturation(100);
            }else{
                adjust.setHue(0);
                adjust.setSaturation(100);
            }
            this.setEffect(adjust);
        }
    }

}
