package comp1140.ass2.gui.elements;

import comp1140.ass2.GameState;
import javafx.scene.Group;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class TurnStatus extends Group{
    public TurnStatus(){
        this.setLayoutX(50);
        this.setLayoutY(20);
        build();
    }

    public void build(){
        this.getChildren().clear();
        Text turnText = new Text("Player " + GameState.getInstance().currentPlayer().getName() +"'s turn");
        turnText.setFont(new Font(20));
        this.getChildren().add(turnText);
    }
}
