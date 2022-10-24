package comp1140.ass2.gui;

import comp1140.ass2.AI;
import comp1140.ass2.GameState;
import comp1140.ass2.SaveManager;
import comp1140.ass2.gui.elements.*;
import javafx.scene.Group;

import javafx.scene.control.Button;

import javafx.scene.text.Font;

import java.util.List;
import java.util.Objects;


public class GamePlay extends Group{

    final GameState gameState = GameState.getInstance();
    private final Group roadLayer = new Group();
    private final Group settlementsLayer = new Group();
    private boolean isAi = false;
    private ResourceBar r;
    GamePlay(SceneManager s ,boolean isAI){
        super();
        makeBoard();
        makeResourceBar();
        makePlayerInfo();
        makeSaveButton();
        this.isAi = isAI;


        TurnStatus turnStatus = new TurnStatus();
        this.getChildren().add(turnStatus);

        Button nextTurn = nextTurnButton();

        this.setOnMouseClicked(e -> {
            if(gameState.gameIsOver()){
                gameOver();
                return;
            }
                turnStatus.build();
                r.rebuild();
            if(!gameState.isRollPhase() && !this.getChildren().contains(nextTurn)){
                this.getChildren().add(nextTurn);
            }else if(gameState.isRollPhase()){
                this.getChildren().remove(nextTurn);
            }
        });

        this.setOnMouseReleased(e->{
            if(gameState.gameIsOver()){
                s.gameOver();
                return;
            }
            turnStatus.build();
            r.rebuild();
            if(!gameState.isRollPhase() && !this.getChildren().contains(nextTurn)){
                this.getChildren().add(nextTurn);
            }else if(gameState.isRollPhase()){
                this.getChildren().remove(nextTurn);
            }
        });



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

        Castles castles = new Castles();
        this.getChildren().add(castles);
        castles.toFront();
    }
    void makePlayerInfo(){
        PlayerInfo p1 = new PlayerInfo(gameState.getW());
        p1.setLayoutX(1000);
        p1.setLayoutY(100);
        PlayerInfo p2 = new PlayerInfo(gameState.getX());
        p2.setLayoutX(1000);
        p2.setLayoutY(250);

        this.getChildren().addAll(List.of(p1, p2));
    }

    void makeResourceBar(){
        r = new ResourceBar(50, 140);
        this.getChildren().add(r);
    }

    Button nextTurnButton(){
        Button nextTurn = new Button("End Turn");
        nextTurn.setLayoutX(1000);
        nextTurn.setLayoutY(20);
        nextTurn.setMinHeight(20);
        nextTurn.setFont(new Font(30));
        nextTurn.setOnMouseClicked(mouseEvent -> {
            gameState.nextTurn();
            this.getChildren().clear();
            if(isAi && gameState.currentPlayer().getName() == 'X'){
                AI ai = new AI(gameState);
                Object[] seq =  ai.generateActionSeqEV().toArray();
                gameState.applyActionSequence((String[]) seq);
                gameState.nextTurn();
            }
            makeResourceBar();
            makeBoard();
            makePlayerInfo();
            makeSaveButton();

            TurnStatus turnStatus = new TurnStatus();
            this.getChildren().add(turnStatus);

            this.setOnMouseClicked(e -> {
                turnStatus.build();
                r.rebuild();
                if(!gameState.isRollPhase() && !this.getChildren().contains(nextTurn)){
                    this.getChildren().add(nextTurn);
                }else if(gameState.isRollPhase()){
                    this.getChildren().remove(nextTurn);
                }
            });
        });
        return nextTurn;
    }

    public void makeSaveButton(){
        Button saveButton = new Button("Save Game");
        saveButton.setLayoutX(1100);
        saveButton.setLayoutY(650);
        saveButton.setOnMouseClicked(mouseEvent -> {
            SaveManager.save(GameState.getInstance());
        });
        this.getChildren().add(saveButton);
    }

    public void gameOver(){
        this.getChildren().clear();
    }
}
