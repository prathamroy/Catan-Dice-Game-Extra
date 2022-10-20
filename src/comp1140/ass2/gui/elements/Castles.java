package comp1140.ass2.gui.elements;

import comp1140.ass2.Building;
import comp1140.ass2.CatanDiceExtra;
import comp1140.ass2.GameState;
import comp1140.ass2.Player;
import javafx.scene.Group;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;

public class Castles extends Group {
    final GameState gameState = GameState.getInstance();
    public Castles(){
        double[] locsX = new double[]{950, 950, 250, 250};
        double[] locsY = new double[]{100, 600, 600, 100};

        for(int i = 0; i < 4; i++){
            String colour = "WHITE";
            if(gameState.getX().hasBuilding(Building.BuildingType.CASTLE, i)){
                colour = "RED";
                //RED
            }else if(gameState.getW().hasBuilding(Building.BuildingType.CASTLE, i)){
                colour = "BLUE";
                //BLUE
            }
            Castle c = new Castle(Integer.toString(i), locsX[i], locsY[i], colour);
            this.getChildren().add(c);
        }
    }

    class Castle extends ImageView{
        final String id;
        Castle(String id, double x, double y, String colour){
            super(new Image("file:assets/castle.png"));
            this.id = id;
            this.setX(x);
            this.setY(y);
            this.setTranslateX(-40);
            this.setTranslateY(-40);
            this.setPreserveRatio(true);
            this.setFitWidth(80);
            if(!colour.equals("WHITE")){
                setTint(colour);
            }
            this.setOnMouseClicked(e -> {
                double clickX = e.getX();
                double clickY = e.getY();
                Player actingPlayer = gameState.currentPlayer();
                if(CatanDiceExtra.isActionValid(gameState.toString(), "build"+toString())){
                    System.out.println("VALID ACTION");
                    gameState.applyAction("build"+toString());
                    if (gameState.currentPlayer().getName() == 'W') {
                        this.setTint("BLUE");
                    } else {
                        this.setTint("RED");
                    }
                }
            });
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

        @Override
        public String toString() {
            return "C"+id;
        }
    }

}
