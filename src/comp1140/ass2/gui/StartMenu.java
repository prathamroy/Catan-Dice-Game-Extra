package comp1140.ass2.gui;

import comp1140.ass2.GameState;
import comp1140.ass2.SaveManager;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;


public class StartMenu extends Group {
    StartMenu(SceneManager s){
        Text titleText = new Text("SETTLERS OF CATAN");
        titleText.setTextAlignment(TextAlignment.CENTER);

        titleText.setFont(new Font(50));
        titleText.setLayoutX(400);
        titleText.setLayoutY(200);
        this.getChildren().add(titleText);

        Button playButton = new Button("Play");
        playButton.setFont(new Font(40));
        playButton.setLayoutX(550);
        playButton.setLayoutY(300);
        playButton.setOnMouseClicked(mouseEvent -> {
            //Start GamePlay
            s.startGame();
        });
        this.getChildren().add(playButton);
        Button playAIButton = new Button("Play vs AI");
        playAIButton.setFont(new Font(40));
        playAIButton.setMinWidth(100);
        playAIButton.setLayoutX(515);
        playAIButton.setLayoutY(400);
        playAIButton.setOnMouseClicked(mouseEvent -> {
            //Start GamePlay
            System.out.println("AI doesn't work :(");
        });
        this.getChildren().add(playAIButton);
        Button playFromSaveButton = new Button("Play from Save");
        playFromSaveButton.setFont(new Font(40));
        playFromSaveButton.setMinWidth(100);
        playFromSaveButton.setLayoutX(515);
        playFromSaveButton.setLayoutY(500);
        playFromSaveButton.setOnMouseClicked(mouseEvent -> {
            //Start GamePlay
            GameState.getInstance().load(SaveManager.loadSave(), false);
            s.startGame();
        });
        this.getChildren().add(playFromSaveButton);
    }
}
