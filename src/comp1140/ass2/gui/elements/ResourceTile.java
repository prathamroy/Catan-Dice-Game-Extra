package comp1140.ass2.gui.elements;

import comp1140.ass2.GameState;
import javafx.event.EventHandler;
import javafx.geometry.Point2D;
import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.transform.Rotate;

import java.util.ArrayList;
import java.util.List;

public class ResourceTile extends Group {
    private Character resource;
    private int amount = 0;

    private int keepAmount =0;

    private int tradeAmount =0;

    private boolean swap = false;

    private Text amountText;

    private Text keepText;

    private Text tradeText;
    private boolean tradeMode = false;
    private boolean swapMode = false;

    private Rectangle background;

    private double x;
    private double y;

    double lastX;
    double lastY;

    boolean isDragging = false;

    private ResourceBar parent;

    ResourceTile(Character resource, double x, double y, int amount, ResourceBar r){
        super();
        this.resource = resource;
        this.x=x;
        this.y=y;
        this.setLayoutX(x);
        this.setLayoutY(y);
        lastX =x;
        lastY =y;
        this.amount = amount;
        this.parent =r;

        background = new Rectangle(0,0,70,70);
        background.setFill(Paint.valueOf("GREY"));
        this.getChildren().add(background);

        makeIcon();
        makeText();
        makeBorders();
        makeTradeText();

        this.setOnMouseClicked(e ->{
            if(amount == 0) return;
            if(tradeMode){
                if(2*tradeAmount < GameState.getInstance().currentPlayer().getResources().get('m')){
                    tradeAmount ++;
                }else{
                    tradeAmount = 0;
                }
                makeTradeText();
            }else{
                if(keepAmount < amount){
                    keepAmount++;
                }else{
                    keepAmount = 0;
                }
            }
            this.getChildren().remove(keepText);
            makeKeepText();
        });

        setupDrag();

    }
    void setupDrag(){
        this.setOnMouseDragged(mouseEvent -> {
            if(swapMode && amount >0){
                isDragging = true;
                this.toFront();

                this.setLayoutX(mouseEvent.getSceneX()-50);
                this.setLayoutY(mouseEvent.getSceneY()-140);
                lastX = mouseEvent.getSceneX();
                lastY = mouseEvent.getSceneY();
            }
        });

        this.setOnMouseReleased(mouseEvent -> {
            if(isDragging){
                parent.applySwapDrop(resource, this.getLayoutX(), this.getLayoutY());
                this.setLayoutX(x);
                this.setLayoutY(y);
                isDragging = false;
            }
        });

    }


    public void rebuild(boolean justRolled, boolean tradeMode, boolean swapMode, Character[] swapArray){
        this.tradeMode = tradeMode;
        this.swapMode =swapMode;
        this.getChildren().remove(amountText);
        this.getChildren().remove(keepText);
        this.getChildren().remove(tradeText);
        if(justRolled){
            keepAmount = 0;
        }
        amount = GameState.getInstance().currentPlayer().getResources().get(resource);
        this.setOnMouseClicked(e ->{
            if(amount == 0 && !tradeMode && !swapMode) return;
            if(tradeMode){
                if(2*tradeAmount < GameState.getInstance().currentPlayer().getResources().get('m')){
                    tradeAmount ++;
                }else{
                    tradeAmount = 0;
                }
            }else if(!swapMode){
                if(keepAmount < amount){
                    keepAmount++;
                }else{
                    keepAmount = 0;
                }
            }
            this.getChildren().remove(keepText);
            makeKeepText();
        });
        makeText();
        makeKeepText();
        makeTradeText();
    }

    public void makeTradeText(){
        if(!tradeMode || tradeAmount == 0) return;
        keepAmount=0;
        this.getChildren().remove(keepText);
        makeKeepText();
        tradeText = new Text("+"+tradeAmount);
        tradeText.setFill(Paint.valueOf("BLACK"));
        tradeText.setLayoutX(5);
        tradeText.setLayoutY(60);
        this.getChildren().add(tradeText);
        tradeText.toFront();
        System.out.println("TRADE TEXT" + tradeText);
    }

    private void makeIcon(){
        String imageUrl = "file:assets/";
        switch (resource){
            case 'w'->{imageUrl+="sheep.png";}
            case 'l'->{imageUrl+="wood-pile.png";}
            case 'b'->{imageUrl+="brick-pile.png";}
            case 'o'->{imageUrl+="stone-pile.png";}
            case 'g'->{imageUrl+="wheat.png";}
            case 'm'->{imageUrl+="cash.png";}
            default -> {imageUrl+="folded-paper.png";}
        }
        Image image = new Image(imageUrl);
        ImageView imageView = new ImageView(image);
        imageView.setFitHeight(50);
        imageView.setFitWidth(50);
        imageView.setTranslateX(5);
        imageView.setTranslateY(10);

        this.getChildren().add(imageView);
        imageView.toFront();
    }
    private void makeText(){
        amountText = new Text(String.valueOf(amount));
        amountText.setLayoutX(50);
        amountText.setLayoutY(60);
        this.getChildren().add(amountText);
        amountText.toFront();
    }

    private void makeBorders(){
        Rectangle top = new Rectangle(0,0,70,10);
        top.setFill(Paint.valueOf("SADDLEBROWN"));

        Rectangle right = new Rectangle(70,0, 70, 10);
        right.getTransforms().add(new Rotate(90, 70,0));
        right.setFill(Paint.valueOf("SADDLEBROWN"));

        Rectangle b = new Rectangle(-10, 70, 80, 10);
        b.setFill(Paint.valueOf("SADDLEBROWN"));
        b.toFront();
        this.getChildren().add(b);


        Rectangle left = new Rectangle(0, 0, 70, 10);
        left.getTransforms().add(new Rotate(90));
        left.setFill(Paint.valueOf("SADDLEBROWN"));

        this.getChildren().addAll(List.of(top, left, right));
        top.toFront();
        left.toFront();
        right.toFront();
    }

    void makeKeepText(){
        if(keepAmount == 0) return;
        keepText = new Text(String.valueOf(keepAmount));
        keepText.setLayoutX(5);
        keepText.setLayoutY(60);
        this.getChildren().add(keepText);
        keepText.toFront();
    }

    String tradeString(){
        StringBuilder sb = new StringBuilder();
        for(int i =0; i< tradeAmount; i++){
            sb.append(resource);
        }
        return sb.toString();
    }

    String resourceString() {
        if (amount == 0 || keepAmount == 0) return "";

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < keepAmount; i++) {
            sb.append(resource);
        }
        return sb.toString();
    }

    Character swapCharacter(){
        if(swap) return resource;
        return null;
    }
    Character getResource(){
        return resource;
    }

    double distance(double x, double y){
        return Math.sqrt(Math.pow((this.x -x),2) + Math.pow((this.y-y),2));
    }
}
