package comp1140.ass2.gui;

import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.text.Font;
import javafx.scene.text.Text;


public class StartMenu extends Group {
    StartMenu(){
        Text titleText = new Text("SETTLERS OF CATAN");
        titleText.setLayoutX(600);
        titleText.setLayoutY(200);
        titleText.setFont(new Font(50));
        this.getChildren().add(titleText);

        Button playButton = new Button("Play");
        playButton.setMinHeight(30);
        playButton.setFont(new Font(20));
        playButton.setOnMouseClicked(mouseEvent -> {
            //Start GamePlay
        });


    }
}
