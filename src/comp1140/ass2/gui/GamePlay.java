package comp1140.ass2.gui;

import comp1140.ass2.GameState;
import javafx.scene.Group;
import javafx.scene.Scene;

public class GamePlay extends Group{
    final GameState gameState = GameState.getInstance();
    GamePlay(){
        super();
        makeBoard();
    }

    void makeBoard(){

    }
}
