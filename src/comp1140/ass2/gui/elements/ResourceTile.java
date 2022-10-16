package comp1140.ass2.gui.elements;

import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.transform.Rotate;

import java.util.List;

public class ResourceTile extends Group {
    Character resource;
    int amount;
    boolean bottom;
    ResourceTile(Character resource, double x, double y, int amount, boolean bottom){
        super();
        this.resource = resource;
        this.setLayoutX(x);
        this.setLayoutY(y);
        this.amount = amount;
        this.bottom = bottom;
        makeIcon();
        makeText();
        makeBorders();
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
        Text t = new Text(String.valueOf(amount));
        t.setLayoutX(50);
        t.setLayoutY(60);
        this.getChildren().add(t);
        t.toFront();
    }

    private void makeBorders(){
        Rectangle top = new Rectangle(0,0,70,10);
        top.setFill(Paint.valueOf("SADDLEBROWN"));

        Rectangle right = new Rectangle(70,0, 70, 10);
        right.getTransforms().add(new Rotate(90, 70,0));
        right.setFill(Paint.valueOf("SADDLEBROWN"));
        if(bottom){
            Rectangle b = new Rectangle(-10, 70, 80, 10);
            b.setFill(Paint.valueOf("SADDLEBROWN"));
            b.toFront();
            this.getChildren().add(b);
        }

        Rectangle left = new Rectangle(0, 0, 70, 10);
        left.getTransforms().add(new Rotate(90));
        left.setFill(Paint.valueOf("SADDLEBROWN"));

        this.getChildren().addAll(List.of(top, left, right));
        top.toFront();
        left.toFront();
        right.toFront();
    }
}
