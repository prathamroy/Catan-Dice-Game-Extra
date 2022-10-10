package comp1140.ass2.gui;

import comp1140.ass2.GameState;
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
    private static final int WINDOW_WIDTH = 1200;
    private static final int WINDOW_HEIGHT = 700;

    private GameState gameState;

    @Override
    public void start(Stage stage) throws Exception {
        gameState = new GameState("W00WXW00X00");
        generateBoard();

        Scene scene = new Scene(this.root, WINDOW_WIDTH, WINDOW_HEIGHT);
        scene.setFill(Color.SANDYBROWN);
        stage.setScene(scene);
        stage.setTitle("Settlers of Catan");
        stage.show();

    }


    public void generateBoard(){
        int[] columns = new int[]{3,4,5,4,3};
        double hexHeight = 80;
        int id = 0;
        ArrayList<Piece> pieces = new ArrayList<>();
        for(int i = 0; i < 5; i++){
            for(int j = 0; j < columns[i]; j++){
                int startBuffer = Math.abs(5-columns[i]);
                double x = 200+ startBuffer*hexHeight/2*Math.sqrt(3) + hexHeight*Math.sqrt(3)*(j+1);
                double y = (i+1)*hexHeight*3/2;

                Piece p = new Piece(id, x,y);
                pieces.add(p);
                root.getChildren().add(p);
                p.toFront();

//                Hexagon h = new Hexagon( id,x,y);
//                root.getChildren().add(h);
//
//                for(int k =0; k<6; k++){
//                    Road r = new Road(x+80*Math.sin(k*Math.PI/3), y-80*Math.cos(k*Math.PI/3), 30+60*k);
//                    root.getChildren().add(r);
//                    r.toFront();
//                }
//                q.toFront();
//                p.toFront();
//                generateRoads(x, y, hexHeight);
                id++;
            }
        }
    }

    public void generateRoads(double x, double y, double distance){

    }
}
