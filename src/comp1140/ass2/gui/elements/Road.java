package comp1140.ass2.gui.elements;

import comp1140.ass2.GameState;
import comp1140.ass2.Player;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;
import javafx.scene.transform.Rotate;
import comp1140.ass2.CatanDiceExtra;

public class Road extends Rectangle {
    final String id;
    Road(String id, double x, double y, double rotation, String colour){
        super(0,0,80,10);
        final GameState gameState = GameState.getInstance();
        this.id = id;
        this.setLayoutX(x);
        this.setLayoutY(y);
        this.setFill(Paint.valueOf(colour));
        Rotate r = new Rotate(rotation, 0, 0);
        this.getTransforms().add(r);

        this.setOnMouseClicked(e -> {
            double clickX = e.getX();
            double clickY = e.getY();
            Player actingPlayer = gameState.currentPlayer();
            if(CatanDiceExtra.isActionValid(gameState.toString(), "build"+toString())){
                System.out.println("VALID ACTION");
                gameState.applyAction("build"+toString());
                this.setFill(ColourManager.colourFromName(actingPlayer.getName()));
//                Dialogue d= new Dialogue(clickX, clickY, "Confirm Build", "Would you like to build " + toString() + "?", toString());
//                this.getScene().getRoot().
            }
        });

    }



    @Override
    public String toString() {
        return "R"+id;
    }

}
