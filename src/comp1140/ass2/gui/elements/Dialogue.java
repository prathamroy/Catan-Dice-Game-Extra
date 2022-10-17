package comp1140.ass2.gui.elements;

import comp1140.ass2.GameState;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

import java.util.List;

public class Dialogue extends Group {
    Dialogue(double x, double y, String title, String content, String action){
        super();
        this.setLayoutX(x);
        this.setLayoutY(y);
        Rectangle background = new Rectangle(0,0,200,100);
        background.setFill(Paint.valueOf("DARKGREY"));
        this.getChildren().add(background);
        background.toBack();

        Text titleText = new Text(title);
        titleText.setLayoutX(5);
        titleText.setLayoutY(10);
        titleText.setFont(new Font(20));

        Text contentText = new Text(content);

        Button confirmButton = new Button("Confirm");
        confirmButton.setLayoutX(150);
        confirmButton.setLayoutY(80);
        confirmButton.setOnMouseClicked(event ->{
            GameState.getInstance().applyAction(action);
        });

        Button cancelButton = new Button("Cancel");
        cancelButton.setLayoutX(170);
        cancelButton.setLayoutY(80);
        cancelButton.setOnMouseClicked(event ->{
            this.getChildren().clear();
        });

        this.getChildren().addAll(List.of(titleText, contentText, confirmButton, cancelButton));

    }
}
