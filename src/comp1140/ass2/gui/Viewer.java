package comp1140.ass2.gui;


import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.scene.shape.Polygon;
import java.awt.*;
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
        class Hexagon extends Polygon {
            double startX, startY;
            private static final double HEX_HEIGHT = 100;
            private static final double HEX_WIDTH = (int) (HEX_HEIGHT * Math.sqrt(3) / 2);

            Hexagon(double startX, double startY) {
                this.startX = startX;
                this.startY = startY;
                this.setLayoutX(startX);
                this.setLayoutY(startY);
                this.addHexagonPoints();
            }
            private void addHexagonPoints() {
                double sideLength = HEX_HEIGHT * 3 / 5;
                double bearing = 0;
                for (int i = 0; i < 3; i++) {
                    double x = Math.cos(Math.PI / 18 * bearing) * sideLength;
                    double y = Math.sin(Math.PI / 18 * bearing) * sideLength;
                    this.getPoints().add(x);
                    this.getPoints().add(y);
                    bearing += 6;
                }
            }
        }
            ArrayList<Hexagon> tGrid = new ArrayList<>();
            for (int i = 0;i< 3; i++){
                for (int j = 0; j < i + 3; j++) {
                    tGrid.add(new Hexagon(i, j));
                }
            }
            for (int l = 0;l< 3; l++){
                for (int m = 4; m >= 0+l; m+=-1) {
                    tGrid.add(new Hexagon(l, m));
                }
            }
            for (int n = 0; n <=23; n++){
                tGrid.get(n).setRotate(72);
            }
            for (int k = 0; k<=23; k++){
                root.getChildren().add(tGrid.get(k));
            }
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

        root.getChildren().add(controls);
        makeControls();

        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
