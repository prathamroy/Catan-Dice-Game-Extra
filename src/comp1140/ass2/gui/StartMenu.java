package comp1140.ass2.gui;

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
            s.startAIGame();
        });
        this.getChildren().add(playAIButton);


    }
}
