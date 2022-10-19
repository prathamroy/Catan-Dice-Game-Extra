package comp1140.ass2.gui.elements;

import comp1140.ass2.GameState;
import comp1140.ass2.Player;
import javafx.scene.Group;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class PlayerInfo extends Group {

    public PlayerInfo(Player p){

        Rectangle background = new Rectangle(200, 100, Paint.valueOf("DARKGREY"));
        this.getChildren().add(background);
        background.toBack();

        Text titleText = new Text("Player " + p.getName());
        titleText.setFont(new Font(20));
        titleText.setLayoutX(10);
        titleText.setLayoutY(20);
        this.getChildren().add(titleText);
        Text pointsText = new Text("Points: " + p.getPoints());
        pointsText.setLayoutX(10);
        pointsText.setLayoutY(40);
        pointsText.setFont(new Font(15));
        this.getChildren().add(pointsText);
        if(p.isLongestRoad() && p.isLargestArmy()){
            Text longestRoad = new Text("Longest Road");
            longestRoad.setLayoutX(10);
            longestRoad.setLayoutY(60);
            this.getChildren().add(longestRoad);
            Text largestArmy = new Text("Largest Army");
            largestArmy.setLayoutX(10);
            largestArmy.setLayoutY(80);
            this.getChildren().add(largestArmy);
        }else if(p.isLongestRoad()){
            Text longestRoad = new Text("Longest Road");
            longestRoad.setLayoutX(10);
            longestRoad.setLayoutY(60);
            this.getChildren().add(longestRoad);
        }else if(p.isLargestArmy()){
            Text largestArmy = new Text("Largest Army");
            largestArmy.setLayoutX(10);
            largestArmy.setLayoutY(60);
            this.getChildren().add(largestArmy);
        }
    }



}
