package comp1140.ass2.gui;

import javafx.scene.Group;

public class SceneManager extends Group {

    SceneManager(){
        super();
        startMenu();
    }


    void startMenu(){
        this.getChildren().clear();
        StartMenu startMenu = new StartMenu(this);
        this.getChildren().add(startMenu);
    }

    void startGame(){
        this.getChildren().clear();
        GamePlay g = new GamePlay(this, false);
        this.getChildren().add(g);
    }

    void startAIGame(){
        this.getChildren().clear();
        GamePlay g= new GamePlay(this, true);
        this.getChildren().add(g);
    }

    void startThreePlayer(){

    }


    void startFourPlayer(){

    }

    void gameOver(){
        this.getChildren().clear();

    }

}
