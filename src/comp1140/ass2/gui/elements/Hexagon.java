package comp1140.ass2.gui.elements;

import gittest.A;
import javafx.event.EventHandler;
import javafx.geometry.Point2D;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Polygon;

import java.util.ArrayList;

public class Hexagon extends Polygon {
    final int id;
    final double height = 80;
    final char type;

    Hexagon(int id, double x, double y, Character type){
        this.setLayoutX(x);
        this.setLayoutY(y);
        this.id = id;
        this.type = type;
        for(Point2D p : generatePoints()){
            this.getPoints().addAll(new Double[]{p.getX(), p.getY()});
        }
        generateBackground();
    }

    public void generateBackground(){
        Paint oreColour = Color.web("#343C3E");
        Paint woolColour = Color.web("#9CCB79");
        Paint timberColour = Color.web("#475835");
        Paint brickColour = Color.web("#A5400F");
        Paint grainColour = Color.web("#CCAD19");
        switch (type){
            case 'o' ->{this.setFill(oreColour);}
            case 'w' ->{this.setFill(woolColour);}
            case 't' ->{this.setFill(timberColour);}
            case 'b' ->{this.setFill(brickColour);}
            case 'g' ->{this.setFill(grainColour);}
            default -> {this.setFill(Paint.valueOf("GRAY"));}
        }
    }


    public double getWidth(){
        return height*0.5*Math.sqrt(3);
    }

    private ArrayList<Point2D> generatePoints(){
        ArrayList<Point2D> points = new ArrayList<>();
        Point2D lastPoint = new Point2D(0, height);
        points.add(lastPoint);
        for(int i =0; i <6; i++){
            lastPoint = rotatePoint(lastPoint);
            points.add(lastPoint);
        }
        return points;
    }
    private Point2D rotatePoint(Point2D point){
        double angle = Math.PI / 3;
        double newX = Math.cos(angle)*point.getX() - Math.sin(angle)*point.getY();
        double newY = Math.sin(angle)*point.getX() + Math.cos(angle)*point.getY();
        return new Point2D(newX, newY);
    }

}
