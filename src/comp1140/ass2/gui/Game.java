package comp1140.ass2.gui;

import comp1140.ass2.GameState;
import comp1140.ass2.Player;
import comp1140.ass2.gui.elements.Piece;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.ArrayList;

public class Game extends Application {
    // FIXME Task 11: implement a playable game
    private final Group root = new Group();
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
        //TODO: REMOVE AFTER FOR PRODUCTION
        scene.setOnKeyPressed(keyEvent -> {
            if(keyEvent.getCode() == KeyCode.Z){
                makeDebug(g);
            }
        });


        stage.setScene(scene);
        stage.setTitle("Settlers of Catan");
        stage.show();

    }

    public void switchScene(){

    }

    public void makeDebug(Group g){
        System.out.println("DEBUGGER");
        Group debugGroup = new Group();
        debugGroup.setLayoutX(1000);
        debugGroup.setLayoutY(600);

        TextField textField = new TextField();
        textField.setMinWidth(50);
        debugGroup.getChildren().add(textField);

        Button submitButton = new Button("Submit");
        submitButton.setLayoutX(60);
        submitButton.setOnMouseClicked(mouseEvent -> {
            GameState.getInstance().currentPlayer().setResources(GameState.getInstance().currentPlayer().stringToResources(textField.getText()));
        });
        debugGroup.getChildren().add(submitButton);
        g.getChildren().add(debugGroup);
    }
}
