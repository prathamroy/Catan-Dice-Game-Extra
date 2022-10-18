package comp1140.ass2.gui.elements;

import comp1140.ass2.CatanDiceExtra;
import comp1140.ass2.GameState;
import comp1140.ass2.gui.Game;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.control.Button;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public class ResourceBar extends Group{
    private boolean justRolled = false;
    private boolean tradeMode = false;

    private boolean swapMode = false;

    public ResourceBar(double x, double y){
        super();
        this.setLayoutX(x);
        this.setLayoutY(y);
        build();
    }


    public void build() {
        int k=0;
        LinkedHashMap<Character, Integer> resourceMap = GameState.getInstance().currentPlayer().getResources();
        for(Character resource : resourceMap.keySet()){
            ResourceTile tile = new ResourceTile(resource, 0, k*70, resourceMap.get(resource), (k==resourceMap.keySet().size()-1));
            this.getChildren().add(tile);
            k++;
        }
        ResourceRoller r = new ResourceRoller();
        r.setOnMouseClicked(mouseEvent -> {
            String action = "keep" + getSelectedResources();
            if(CatanDiceExtra.isActionValid(GameState.getInstance().toString(), action)){
                GameState.getInstance().applyAction(action);
                justRolled = true;
            }
        });
        this.getChildren().add(r);
        makeTradeButton();
    }

    public void rebuild(){
        ArrayList<Node> toRemove = new ArrayList<>();
        this.getChildren().forEach(node -> {
            if(node instanceof  ResourceTile){
                ResourceTile r= (ResourceTile) node;
                r.rebuild(justRolled, tradeMode, swapMode);
            }else if(node instanceof Button){
                toRemove.add(node);
            }else{
                if(!GameState.getInstance().isRollPhase()){
                    toRemove.add(node);
                }else{
                    ResourceRoller r = (ResourceRoller) node;
                    r.setOnMouseClicked(mouseEvent -> {
                        String action = "keep" + getSelectedResources();
                        if(CatanDiceExtra.isActionValid(GameState.getInstance().toString(), action)){
                            GameState.getInstance().applyAction(action);
                            justRolled = true;
                        }
                    });
                }
            }
        });
        if(justRolled){
            justRolled = false;
        }
        toRemove.forEach(node ->{this.getChildren().remove(node);});
        makeTradeButton();
    }


    private String getSelectedResources(){
        StringBuilder sb = new StringBuilder();
        for(Node n : this.getChildren()){
            if(n instanceof ResourceTile){
                ResourceTile t = (ResourceTile) n;
                sb.append(t.resourceString());
            }
        }
        return sb.toString();
    }

    private String getTradeResources(){
        StringBuilder sb = new StringBuilder();
        for(Node n : this.getChildren()){
            if(n instanceof ResourceTile){
                ResourceTile t = (ResourceTile) n;
                sb.append(t.tradeString());
            }
        }
        return sb.toString();
    }

    private void makeTradeButton(){
        if(GameState.getInstance().currentPlayer().getResources().get('m') < 2) return;
        Button tradeButton = new Button((tradeMode) ? "Done" : "Trade");
        tradeButton.setLayoutX(5);
        tradeButton.setLayoutY(-40);
        tradeButton.setOnMouseClicked(mouseEvent -> {
            if(tradeMode){
                String tradeResources = getTradeResources();
                tradeMode = false;
                if(tradeResources.length()==0 || tradeResources.length() > 2* GameState.getInstance().currentPlayer().getResources().get('m')){
                    rebuild();
                    return;
                }
                String action = "trade"+getTradeResources();
                if(CatanDiceExtra.isActionValid(GameState.getInstance().toString(), action)){
                    GameState.getInstance().applyAction(action);
                }
                rebuild();
            }else{
                tradeMode = true;
                tradeButton.setText("Done");
                rebuild();
            }
        });
        this.getChildren().add(tradeButton);
    }

}
