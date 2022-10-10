package comp1140.ass2.gui;

import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;
import javafx.scene.transform.Rotate;

public class Road extends Rectangle {
    Road(double x, double y, double rotation){
        super(0,0,80,10);
        this.setLayoutX(x);
        this.setLayoutY(y);
        this.setFill(Paint.valueOf("WHITE"));
        Rotate r = new Rotate(rotation, 0, 0);
        this.getTransforms().add(r);
        System.out.println("Road " + rotation);

//        this.setOnMouseClicked(e -> {
//            this.setFill(Color.BLUE);
//        });
    }


}
