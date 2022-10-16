package comp1140.ass2.gui;


import comp1140.ass2.GameState;
import gittest.A;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Point2D;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.shape.Polygon;
import java.util.ArrayList;



public class Viewer extends Application {

    private static final int VIEWER_WIDTH = 1200;
    private static final int VIEWER_HEIGHT = 700;

    private final Group root = new Group();
    private final Group controls = new Group();
    private TextField playerTextField;
    private TextField boardTextField;


    /**
     * Show the state of a (single player's) board in the window.
     *
     * @param boardState The string representation of the board state.
     */
    void displayState(String boardState) {
        final Group roadLayer = new Group();
        final Group settlementsLayer = new Group();
        GameState gameState = new GameState(boardState);
        int[] columns = new int[]{3,4,5,4,3};
        double hexHeight = 80;
        int id = 0;
        for(int i = 0; i < 5; i++){
            for(int j = 0; j < columns[i]; j++){
                int startBuffer = Math.abs(5-columns[i]);
                double x = 200+ startBuffer*hexHeight/2*Math.sqrt(3) + hexHeight*Math.sqrt(3)*(j+1);
                double y = (i+1)*hexHeight*3/2;

                Piece p = new Piece(id, x,y, roadLayer, settlementsLayer, gameState);
                root.getChildren().add(p);
                id++;
            }
        }
        root.getChildren().add(roadLayer);
        roadLayer.toFront();

        root.getChildren().add(settlementsLayer);
        settlementsLayer.toFront();

        Castles castles = new Castles(gameState);
        root.getChildren().add(castles);
        castles.toFront();

        ResourceBar b = new ResourceBar(50, 140, gameState);
        root.getChildren().add(b);
    }
    /**
     * Create a basic text field for input and a refresh button.
     */
    private void makeControls() {
        Label boardLabel = new Label("Board State:");
        boardTextField = new TextField();
        boardTextField.setPrefWidth(500);
        Button button = new Button("Show");
        button.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                displayState(boardTextField.getText());
            }
        });
        HBox hb = new HBox();
        hb.getChildren().addAll(boardLabel, boardTextField, button);
        hb.setSpacing(10);
        controls.getChildren().add(hb);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        primaryStage.setTitle("Board State Viewer");
        Scene scene = new Scene(root, VIEWER_WIDTH, VIEWER_HEIGHT);
        scene.setFill(Color.SANDYBROWN);

        root.getChildren().add(controls);
        makeControls();

        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
