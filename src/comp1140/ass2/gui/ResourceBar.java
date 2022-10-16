package comp1140.ass2.gui;

import comp1140.ass2.GameState;
import comp1140.ass2.Player;
import javafx.scene.Group;

import java.util.LinkedHashMap;

public class ResourceBar extends Group{

    final GameState gameState;

    ResourceBar(double x, double y, GameState g){
        super();
        this.setLayoutX(x);
        this.setLayoutY(y);
        gameState =g;
        rebuild();
    }


    public void rebuild() {
        int k=0;
        LinkedHashMap<Character, Integer> resourceMap = gameState.currentPlayer().getResources();
        for(Character resource : resourceMap.keySet()){
            ResourceTile tile = new ResourceTile(resource, 0, k*70, resourceMap.get(resource), (k==resourceMap.keySet().size()-1));
            this.getChildren().add(tile);
            k++;
        }
    }


}
