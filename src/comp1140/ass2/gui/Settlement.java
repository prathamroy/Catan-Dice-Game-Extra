package comp1140.ass2.gui;

public class Settlement {

    enum SettlementType {CITY, SETTLEMENT};

    boolean isBought = false;
    boolean isUpgraded = false;

    String ownerColour;

    SettlementType type;

    Settlement(SettlementType t){
        this.type = t;
    }

    public void purchaseSettlement(){
        this.isBought = true;
    }

    public void upgrade(){

        isUpgraded = true;
    }
}
