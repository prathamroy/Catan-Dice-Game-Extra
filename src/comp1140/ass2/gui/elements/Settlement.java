package comp1140.ass2.gui.elements;

import comp1140.ass2.Building;
import comp1140.ass2.CatanDiceExtra;
import comp1140.ass2.GameState;
import javafx.scene.Group;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Settlement extends Group {

    enum SettlementType {CITY, SETTLEMENT};

    boolean isUpgraded = false;

    private boolean isBought = false;

    private int id;

    private Character owner;

    SettlementType type;

    Settlement(double x, double y, int id, SettlementType t, Character owner, boolean isUpgraded){
        super();
        this.setLayoutX(x);
        this.setLayoutY(y);
        this.id = id;
        this.type = t;
        this.isUpgraded = isUpgraded;
        this.owner = owner;

        makeIcons();
        this.setOnMouseClicked(e ->{
            String action = "build" + this;
            Character actingPlayer = String.valueOf(GameState.getInstance().currentPlayer().getName()).toLowerCase().toCharArray()[0];
            if(CatanDiceExtra.isActionValid(GameState.getInstance().toString(), action)){
                GameState.getInstance().applyAction(action);
                isBought = true;
                this.owner = actingPlayer;
                if(type == SettlementType.CITY && GameState.getInstance().currentPlayer().hasBuilding(Building.BuildingType.CITY, id)){
                    this.isUpgraded = true;
                }
                this.getChildren().clear();
                makeIcons();
            }
        });
    }

    void makeIcons(){
        ImageView settlement = new ImageView(new Image("file:assets/settlement.png"));
        settlement.setPreserveRatio(true);
        settlement.setFitHeight(40);
        if(type == SettlementType.SETTLEMENT){
            settlement.setTranslateX(-20);
            settlement.setTranslateY(-20);
            settlement.setEffect(applyTint());
        }else{
            ImageView city = new ImageView(new Image("file:assets/city.png"));
            city.setPreserveRatio(true);
            city.setFitHeight(40);
            city.setTranslateX(-5);
            city.setTranslateY(-22);
            if(isUpgraded){
                city.setEffect(applyTint());
            }
            settlement.setTranslateX(-35);
            settlement.setTranslateY(-20);
            settlement.setEffect(applyTint());
            this.getChildren().add(city);
            city.toFront();
        }
        this.getChildren().add(settlement);
        settlement.toBack();
    }

    private ColorAdjust applyTint(){
        ColorAdjust adjustment = new ColorAdjust();
        if(owner == 'w'){
                adjustment.setHue(240);
                adjustment.setSaturation(100);
        }else if(owner == 'x'){
                adjustment.setHue(0);
                adjustment.setSaturation(100);
        }
        return adjustment;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if(type == SettlementType.SETTLEMENT || !isBought){
            sb.append("S");
        }else{
            sb.append('T');
        }
        if(id < 10) sb.append(0);
        sb.append(id);
        return sb.toString();
    }
}
