package comp1140.ass2.gui.elements;

import comp1140.ass2.GameState;
import comp1140.ass2.Player;
import javafx.scene.Group;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;

public class PlayerInfo extends Group {

    PlayerInfo(Player p){
        GameState gameState = GameState.getInstance();

        Rectangle background = new Rectangle(200, 200, Paint.valueOf("DARKGREY"));

        Text titleText = new Text("Player " + p.getName());

        Text pointsText = new Text("Points: " + p.getPoints());
        if(p.isLongestRoad() && p.isLargestArmy()){
            Text longestRoad = new Text("Longest Road");
            Text largestArmy = new Text("Largest Army");
        }else if(p.isLongestRoad()){

        }else if(p.isLargestArmy()){
        }
    }



}
