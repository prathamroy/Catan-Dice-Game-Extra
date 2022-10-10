package comp1140.ass2.gui;

import gittest.A;
import javafx.geometry.Point2D;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Polygon;

import java.util.ArrayList;

public class Hexagon extends Polygon {
    final int id;
    final double height = 80;
    ArrayList<Point2D> vertexPoints = new ArrayList<>();

    Hexagon(int id, double x, double y){
        this.setLayoutX(x);
        this.setLayoutY(y);
        vertexPoints = generatePoints();
        for(Point2D p : vertexPoints){
            this.getPoints().addAll(new Double[]{p.getX(), p.getY()});
        }
        this.setFill(Paint.valueOf("BLUE"));
        this.setStroke(Paint.valueOf("WHITE"));
        this.id = id;
    }

    public ArrayList<Point2D> getVertices(){
        return vertexPoints;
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
