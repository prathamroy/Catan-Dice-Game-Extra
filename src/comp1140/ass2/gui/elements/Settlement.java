package comp1140.ass2.gui.elements;

import comp1140.ass2.CatanDiceExtra;
import comp1140.ass2.GameState;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Settlement extends ImageView {

    enum SettlementType {CITY, SETTLEMENT};

    boolean isUpgraded = false;

    private int id;

    SettlementType type;

    Settlement(double x, double y, int id, SettlementType t, Character owner){
        super(new Image((t == SettlementType.CITY) ? "file:assets/city.png" : "file:assets/settlement.png"));
        this.setX(x);
        this.setY(y);
        this.setTranslateX(-20);
        this.setTranslateY(-20);
        this.id = id;
        this.setPreserveRatio(true);
        this.setFitHeight(40);
        this.type = t;
        if(type == SettlementType.CITY){
            isUpgraded = true;
        }
        if(owner != '?'){
            applyTint(owner);
        }
        this.setOnMouseClicked(e ->{
            String action = "build" + this;
            Character actingPlayer = String.valueOf(GameState.getInstance().currentPlayer().getName()).toLowerCase().toCharArray()[0];
            if(CatanDiceExtra.isActionValid(GameState.getInstance().toString(), action)){
                GameState.getInstance().applyAction(action);
                this.applyTint(actingPlayer);
            }
        });
    }

    void applyTint(Character owner){
        ColorAdjust adjustment = new ColorAdjust();
        if(owner == 'w'){
                adjustment.setHue(240);
                adjustment.setSaturation(100);
        }else{
                adjustment.setHue(0);
                adjustment.setSaturation(100);
        }
        this.setEffect(adjustment);
    }

    public void upgrade(){
        isUpgraded = true;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if(type == SettlementType.SETTLEMENT){
            sb.append("S");
        }else{
            sb.append('T');
        }
        if(id < 10) sb.append(0);
        sb.append(id);
        return sb.toString();
    }
}
