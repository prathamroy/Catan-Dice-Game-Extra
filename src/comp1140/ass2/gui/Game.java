package comp1140.ass2.gui;

import comp1140.ass2.GameState;
import comp1140.ass2.Player;
import javafx.application.Application;
import javafx.geometry.Point2D;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;

import java.util.ArrayList;

public class Game extends Application {
    // FIXME Task 11: implement a playable game
    private final Group root = new Group();

    private final Group roadLayer = new Group();

    private final Group bottomLayer = new Group();
    private static final int WINDOW_WIDTH = 1200;
    private static final int WINDOW_HEIGHT = 700;

    private GameState gameState;
    private Player p;
    private ArrayList<Piece> pieces;


    @Override
    public void start(Stage stage) throws Exception {
        gameState = new GameState("W00WXW00X00");
        p = gameState.currentPlayer();
        pieces = new ArrayList<>();
        generateBoard();

        Scene scene = new Scene(this.root, WINDOW_WIDTH, WINDOW_HEIGHT);
        scene.setFill(Color.SANDYBROWN);
        stage.setScene(scene);
        stage.setTitle("Settlers of Catan");
        stage.show();

    }


    public void generateBoard(){
//        int[] columns = new int[]{3,4,5,4,3};
//        double hexHeight = 80;
//        int id = 0;
//        for(int i = 0; i < 5; i++){
//            for(int j = 0; j < columns[i]; j++){
//                int startBuffer = Math.abs(5-columns[i]);
//                double x = 200+ startBuffer*hexHeight/2*Math.sqrt(3) + hexHeight*Math.sqrt(3)*(j+1);
//                double y = (i+1)*hexHeight*3/2;
//
//                Piece p = new Piece(id, x,y, new Group(), gameState, );
//                pieces.add(p);
//                root.getChildren().add(p);
//                id++;
//            }
//        }
    }

    void updateBoard(){
        for(Piece p : pieces){
            p.update(this.gameState);
        }
    }
    void changeTurn(){

    }
}
