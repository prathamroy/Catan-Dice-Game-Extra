package comp1140.ass2.gui.elements;

import comp1140.ass2.Building;
import comp1140.ass2.CatanDiceExtra;
import comp1140.ass2.GameState;
import comp1140.ass2.Player;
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

    Character[] swapArray = new Character[2];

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
            ResourceTile tile = new ResourceTile(resource, 0, k*70, resourceMap.get(resource), this);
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
        makeSwapButton();
    }

    public void rebuild(){
        ArrayList<Node> toRemove = new ArrayList<>();
        this.getChildren().forEach(node -> {
            if(node instanceof  ResourceTile){
                ResourceTile r= (ResourceTile) node;
                r.rebuild(justRolled, tradeMode, swapMode, swapArray);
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
        makeSwapButton();
    }


    private String getSelectedResources(){
        StringBuilder sb = new StringBuilder();
        for(Node n : this.getChildren()){
            //TODO: Add check for number of resources.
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

    private void getSwapResources(){
        StringBuilder sb = new StringBuilder();
        for(Node n : this.getChildren()){
            if(n instanceof ResourceTile){
                ResourceTile t = (ResourceTile) n;
                sb.append(t.swapCharacter());
            }
        }
        swapArray[0] = sb.charAt(0);
        swapArray[1] = sb.charAt(1);
    }

    public void applySwapDrop(Character c, double x, double y){
        ResourceTile tile = getNearest(x,y);
        Character resource = tile.getResource();
        String swapAction = new StringBuilder().append("swap").append(c).append(resource).toString();
        if(CatanDiceExtra.isActionValid(GameState.getInstance().toString(), swapAction)){
            GameState.getInstance().applyAction(swapAction);
            System.out.println("VALID SWAP");
        }
        rebuild();
    }

    ResourceTile getNearest(double x, double y){
        ResourceTile nearest = null;
        double smallestDistance = Double.MAX_VALUE;
        for(Node n : this.getChildren()){
            if(n instanceof ResourceTile){
                ResourceTile r = (ResourceTile) n;
                double tileDistance = r.distance(x,y);
                if(tileDistance < smallestDistance){
                    nearest = r;
                    smallestDistance = tileDistance;
                }
            }
        }
        return nearest;
    }

    private void makeSwapButton(){
        Player currentPlayer = GameState.getInstance().currentPlayer();
        if(currentPlayer.resourcesToString().length() == 0 || !currentPlayer.hasBuilding(Building.BuildingType.UKNIGHT)) return;
        Button swapButton = new Button((swapMode) ? "Cancel" : "Swap");
        swapButton.setLayoutX(5);
        swapButton.setLayoutY(-75);
        swapButton.setOnMouseClicked(mouseEvent -> {
            if(swapMode){
                swapMode = false;
            }else{
                swapMode = true;
            }
            rebuild();
        });
        this.getChildren().add(swapButton);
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
