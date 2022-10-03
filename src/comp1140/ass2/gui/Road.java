package comp1140.ass2.gui;

import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;

public class Road extends Rectangle {
    Road(double x, double y, double rotation){
        this.setRotate(rotation);
        this.setLayoutX(x);
        this.setLayoutY(y);
        this.setWidth(25);
        this.setHeight(10);
        this.setFill(Paint.valueOf("WHITE"));
        this.setStroke(Paint.valueOf("BLACK"));
    }
}
