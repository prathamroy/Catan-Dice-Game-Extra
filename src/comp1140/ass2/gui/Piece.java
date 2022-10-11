package comp1140.ass2.gui;

import comp1140.ass2.Building;
import comp1140.ass2.GameState;
import javafx.scene.Group;
import javafx.scene.paint.Paint;

import java.util.ArrayList;

public class Piece extends Group {
    private Hexagon hexagon;

    private ArrayList<Road> roads;

    private int hexHeight =80;

    private GameState gameState;

    private final int id;

    private final double x;
    private final double y;

    Building knight;


    Piece(int id, double x, double y, GameState g){
        super();
        this.id = id;
        this.x = x;
        this.y = y;
        this.setLayoutX(x);
        this.setLayoutY(y);
        gameState =g;

        Hexagon h = new Hexagon(id, 0,0);
        this.getChildren().add(h);
        roads = new ArrayList<>();
        makeRoads();
    }
    public void makeRoads(){
        Integer[] roads = idToRoads();
        String[] ids = roadIds();
        for(int i = 0; i< roads.length; i++){
            int k = roads[i];
            double angle = (60*k)+30;

            String roadId = ids[i];
            int from  = Integer.parseInt(roadId.substring(0,2));
            int to = Integer.parseInt(roadId.substring(2));
            String colour = "WHITE";

            if(gameState.getW().hasBuilding(Building.BuildingType.ROAD, from, to)){
                colour = "BLUE";
            }else if(gameState.getX().hasBuilding(Building.BuildingType.ROAD, from, to)){
                colour = "RED";
            }

            Road r = new Road(roadId,85*Math.sin(k*Math.PI/3), -85*Math.cos(k*Math.PI/3), angle, colour);

            this.getChildren().add(r);
            r.toFront();
            this.roads.add(r);
        }
    }

    void bringRoadsToFront(){
        for(Road r : roads){
            r.toFront();
        }
    }

    public void update(GameState newState){
        this.gameState = newState;

    }

    private Character idToKnightType(){
        Character[] typesOfSquare = new Character[]{
                'w','g','o',
                'o','b','l','w',
                'g','l','?','b',
                'w','b','l','o',
                'o','g','w'
        };
        return typesOfSquare[id];
    }

    private Integer[] idToRoads(){
        Integer[][] roadsForId = new  Integer[][]{
                //First Row
                new Integer[]{0,1,2,3,4,5},
                new Integer[]{0,1,2,3,5},
                new Integer[]{0,1,2,3,5},
               //Second Row
                new Integer[]{1,2,3,4,5},
                new Integer[]{1,2,3},
                new Integer[]{1,2,3},
                new Integer[]{0,1,2,3},
                //Third Row
                new Integer[]{1,2,3,4,5},
                new Integer[]{1,2,3},
                new Integer[]{1,2,3},
                new Integer[]{1,2,3},
                new Integer[]{0,1,2,3},
                //Fourth Row
                new Integer[]{1,2,3,4},
                new Integer[]{1,2,3},
                new Integer[]{1,2,3},
                new Integer[]{1,2,3},
                //Fifth Row
                new Integer[]{1,2,3,4},
                new Integer[]{1,2,3},
                new Integer[]{1,2,3},
        };
        return roadsForId[id];
    }

    public ArrayList<Road> getRoads() {
        return roads;
    }

    public String[] roadIds(){
        String[][] roadIds = new String[][]{
            new String[]{"0004", "0408", "0812", "0712", "0307", "0003"},
            new String[]{"0105", "0509", "0913", "0813", "0104"},
            new String[]{"0206", "0610", "1014", "0914", "0205"},

            new String[]{"1217", "1722", "1622", "1116", "0711"},
            new String[]{"1318", "1823", "1723"},
            new String[]{"1419", "1924", "1824"},
            new String[]{"1015", "1520", "2025", "1925"},

            new String[]{"2228", "2833", "2733", "2127", "1621"},
            new String[]{"2329", "2934", "2834"},
            new String[]{"2430", "3035", "2935"},
            new String[]{"2531", "3136", "3036"},
            new String[]{"2026", "2632", "3237", "3137"},

            new String[]{"3439", "3943", "3843", "3338"},
            new String[]{"3540", "4044", "3944"},
            new String[]{"3641", "4145", "4045"},
            new String[]{"3742", "4246", "4146"},

            new String[]{"4448", "4851", "4751", "4347"},
            new String[]{"4549", "4952", "4852"},
            new String[]{"4650", "5053", "4953"}
        };
        return roadIds[id];
    }
}
