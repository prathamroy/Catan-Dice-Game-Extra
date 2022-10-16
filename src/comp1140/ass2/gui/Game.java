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
        GamePlay g = new GamePlay();
        Scene scene = new Scene(g, WINDOW_WIDTH, WINDOW_HEIGHT);
        scene.setFill(Color.SANDYBROWN);
        stage.setScene(scene);
        stage.setTitle("Settlers of Catan");
        stage.show();

    }
}
