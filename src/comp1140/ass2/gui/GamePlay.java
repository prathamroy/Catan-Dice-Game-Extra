package comp1140.ass2.gui;

import comp1140.ass2.GameState;
import comp1140.ass2.gui.elements.Castles;
import comp1140.ass2.gui.elements.Piece;
import comp1140.ass2.gui.elements.ResourceBar;
import javafx.scene.Group;

public class GamePlay extends Group{
    final GameState gameState = GameState.getInstance();
    private final Group roadLayer = new Group();
    private final Group settlementsLayer = new Group();
    GamePlay(){
        super();
        makeBoard();
    }

    void makeBoard(){
        int[] columns = new int[]{3,4,5,4,3};
        double hexHeight = 80;
        int id = 0;
        for(int i = 0; i < 5; i++){
            for(int j = 0; j < columns[i]; j++){
                int startBuffer = Math.abs(5-columns[i]);
                double x = 200+ startBuffer*hexHeight/2*Math.sqrt(3) + hexHeight*Math.sqrt(3)*(j+1);
                double y = (i+1)*hexHeight*3/2;
                Piece p = new Piece(id, x,y, roadLayer, settlementsLayer);
                this.getChildren().add(p);
                id++;
            }
        }
        this.getChildren().add(roadLayer);
        roadLayer.toFront();

        this.getChildren().add(settlementsLayer);
        settlementsLayer.toFront();

        Castles castles = new Castles(gameState);
        this.getChildren().add(castles);
        castles.toFront();

        ResourceBar b = new ResourceBar(50, 140, gameState);
        this.getChildren().add(b);


    }
}
