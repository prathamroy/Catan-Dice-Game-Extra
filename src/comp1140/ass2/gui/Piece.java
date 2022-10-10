package comp1140.ass2.gui;

import javafx.scene.Group;

import java.util.ArrayList;

public class Piece extends Group {
    private Hexagon hexagon;

    private ArrayList<Road> roads;

    private int hexHeight =80;

    private final int id;

    private final double x;
    private final double y;


    Piece(int id, double x, double y){
        super();
        this.id = id;
        this.x = x;
        this.y = y;
        this.setLayoutX(x);
        this.setLayoutY(y);
        Hexagon h = new Hexagon(id, 0,0);
        this.getChildren().add(h);
        makeRoads();
    }
    public void makeRoads(){
        for(int k =0; k<6; k++){
            double angle = (60*k)+30;
            System.out.println(angle);
            Road r = new Road(80*Math.sin(k*Math.PI/3), -80*Math.cos(k*Math.PI/3), angle);
            this.getChildren().add(r);
            r.toFront();
        }
    }



}
