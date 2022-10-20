package comp1140.ass2.gui.elements;

import comp1140.ass2.Building;
import comp1140.ass2.CatanDiceExtra;
import comp1140.ass2.GameState;
import comp1140.ass2.gui.GamePlay;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

import java.util.ArrayList;

public class Piece extends Group {
    private Hexagon hexagon;

    private Knight knight = null;
    private Knight secondKnight = null;

    private ArrayList<Road> roads;

    private int hexHeight =80;


    private final int id;

    private final double x;
    private final double y;

    private final Group roadLayer;

    private final Group settlementsLayer;




    public Piece(int id, double x, double y, Group roadLayer, Group settlementsLayer){
        super();
        this.id = id;
        this.x = x;
        this.y = y;
        this.roadLayer = roadLayer;
        this.settlementsLayer = settlementsLayer;
        this.setLayoutX(x);
        this.setLayoutY(y);

        Hexagon h = new Hexagon(id, 0,0, idToKnightType());
        h.setOnMouseClicked(eventHandler);
        this.getChildren().add(h);

        roads = new ArrayList<>();
        makeRoads();
        makeTypeIcon();
        makeKnight();
        makeSettlements();
        makeCities();
    }

    EventHandler<MouseEvent> eventHandler = new EventHandler<MouseEvent>() {
        @Override
        public void handle(MouseEvent mouseEvent) {
            int knightId = (id >=10) ? id+1 : id;
            String action = "buildK" + ((knightId >= 10) ? knightId : "0"+knightId);
            GameState gameState = GameState.getInstance();
            if(idToKnightType() == '?'){
                //TODO: 2 KNIGHTS IN MIDDLE SQUARE
                if(gameState.currentPlayer().hasBuilding(Building.BuildingType.UKNIGHT, 9) || gameState.currentPlayer().hasBuilding(Building.BuildingType.KNIGHT, 9)){
                    //Build knight 10
                    action = "buildK10";
                }else{
                    action = "buildK09";
                }
            }
            if(CatanDiceExtra.isActionValid(gameState.toString(), action)){
                gameState.applyAction(action);
                makeKnight();
            }
        }
    };


    private void makeKnight(){
        GameState g = GameState.getInstance();
        if(id == 9){
            if(g.getW().hasBuilding(Building.BuildingType.UKNIGHT, 9)){
                knight = new Knight(id, 'w',false);
            }else if(g.getW().hasBuilding(Building.BuildingType.KNIGHT, 9)){
                knight = new Knight(id, 'w',true );
            }else if(g.getX().hasBuilding(Building.BuildingType.UKNIGHT, 9)){
                knight = new Knight(id, 'x',false);
            }else if(g.getX().hasBuilding(Building.BuildingType.KNIGHT, 9)){
                knight = new Knight(id, 'x',true);
            }
            if(knight != null){
                knight.setLayoutX(knight.getLayoutX()-20);
            }

            if(g.getW().hasBuilding(Building.BuildingType.UKNIGHT, 10)){
                secondKnight = new Knight(id, 'w',false);
            }else if(g.getW().hasBuilding(Building.BuildingType.KNIGHT, 10)){
                secondKnight = new Knight(id, 'w',true );
            }else if(g.getX().hasBuilding(Building.BuildingType.UKNIGHT, 10)){
                secondKnight = new Knight(id, 'x',false);
            }else if(g.getX().hasBuilding(Building.BuildingType.KNIGHT, 10)){
                secondKnight = new Knight(id, 'x',true);
            }
            if(knight == null && secondKnight == null) return;

            if(secondKnight != null){
                secondKnight.setLayoutX(secondKnight.getLayoutX()+20);
                this.getChildren().add(secondKnight);
                secondKnight.toFront();
            }
        }else{
            int knightId = (id >=10) ? id+1 : id;
            if(g.getW().hasBuilding(Building.BuildingType.UKNIGHT, knightId)){
                knight = new Knight(id, 'w',false);
            }else if(g.getW().hasBuilding(Building.BuildingType.KNIGHT, knightId)){
                knight = new Knight(id, 'w',true );
            }else if(g.getX().hasBuilding(Building.BuildingType.UKNIGHT, knightId)){
                knight = new Knight(id, 'x',false);
            }else if(g.getX().hasBuilding(Building.BuildingType.KNIGHT, knightId)){
                knight = new Knight(id, 'x',true);
            }else{
                return;
            }
        }

        this.getChildren().add(knight);
        knight.toFront();
    }

    private void makeRoads(){
        GameState g = GameState.getInstance();
        Integer[] roads = idToRoads();
        String[] ids = roadIds();
        for(int i = 0; i< roads.length; i++){
            int k = roads[i];
            double angle = (60*k)+30;

            String roadId = ids[i];
            int from  = Integer.parseInt(roadId.substring(0,2));
            int to = Integer.parseInt(roadId.substring(2));
            String colour = "WHITE";

            if(g.getW().hasBuilding(Building.BuildingType.ROAD, from, to)){
                colour = "BLUE";
            }else if(g.getX().hasBuilding(Building.BuildingType.ROAD, from, to)){
                colour = "RED";
            }

            Road r = new Road(roadId,x+ 85*Math.sin(k*Math.PI/3), y -85*Math.cos(k*Math.PI/3), angle, colour);
            roadLayer.getChildren().add(r);
            r.toFront();
            this.roads.add(r);
        }
    }
    private void makeSettlements(){
        GameState g = GameState.getInstance();
        for(Integer k : idToSettlements()){
            int posId = idToPositions()[k];
            Character owner = '?';
            if(g.getW().hasBuilding(Building.BuildingType.SETTLEMENT, posId)){
                owner = 'w';
            }else if(g.getX().hasBuilding(Building.BuildingType.SETTLEMENT, posId)){
                owner = 'x';
            }
            Settlement s = new Settlement(x+ 85*Math.sin(k*Math.PI/3), y -85*Math.cos(k*Math.PI/3), posId, Settlement.SettlementType.SETTLEMENT, owner, false);
            settlementsLayer.getChildren().add(s);
        }
    }
    private void makeCities(){
        GameState g = GameState.getInstance();
        int k = idToCities();
        if(k == -1) return;
        int posId = idToPositions()[k];
        Character owner = '?';
        boolean isUpgraded = false;
        if(g.getW().hasBuilding(Building.BuildingType.CITY, posId)){
            owner = 'w';
            isUpgraded = true;
        }else if(g.getX().hasBuilding(Building.BuildingType.CITY, posId)){
            owner = 'x';
            isUpgraded = true;
        }else if(g.getW().hasBuilding(Building.BuildingType.SETTLEMENT, posId)){
            owner = 'w';
        }else if(g.getX().hasBuilding(Building.BuildingType.SETTLEMENT, posId)){
            owner = 'x';
        }
        Settlement s = new Settlement(x+ 85*Math.sin(k*Math.PI/3), y -85*Math.cos(k*Math.PI/3), posId, Settlement.SettlementType.CITY, owner, isUpgraded);
        settlementsLayer.getChildren().add(s);

    }

    private void makeTypeIcon() {
            String imageUrl = "file:assets/";
            switch (idToKnightType()){
                case 'w'->{imageUrl+="sheep.png";}
                case 'l'->{imageUrl+="wood-pile.png";}
                case 'b'->{imageUrl+="brick-pile.png";}
                case 'o'->{imageUrl+="stone-pile.png";}
                case 'g'->{imageUrl+="wheat.png";}
                case '?'->{imageUrl+="question.png";}
                default -> {imageUrl+="folded-paper.png";}
            }
            Image image = new Image(imageUrl);
            ImageView imageView = new ImageView(image);
            imageView.setFitHeight(50);
            imageView.setFitWidth(50);
            imageView.setTranslateX(-25);

            imageView.setLayoutY(-50);
            this.getChildren().add(imageView);
            imageView.toFront();

    }


    private Character idToKnightType(){
        Character[] typesOfSquare = new Character[]{
                'w','g','o',
                'o','b','l','w',
                'g','l','?','b', 'g',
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

    private Integer idToCities(){
        Integer[] citiesForIds = new Integer[]{
            4, 0, 2,
            2, 2, 2, -1,
            -1, 3, 3, 3, -1,
            3, -1, -1, 3,
            -1, 3, -1
        };
        return citiesForIds[id];
    }

    private Integer[] idToPositions(){
        Integer[][] positions = new Integer[][]{
                //First Row
                new Integer[]{0, 4, 8, 12, 7, 3},
                new Integer[]{1, 5, 9, 13, 8, 4},
                new Integer[]{2, 6, 10, 14, 9, 5},
                //Second Row
                new Integer[]{7, 12, 17, 22, 16, 11},
                new Integer[]{8, 13, 18, 23, 17, 12},
                new Integer[]{9, 14, 19, 24, 18, 13},
                new Integer[]{10, 15, 20, 25, 19, 14},
                //Third Row
                new Integer[]{16, 22, 28, 33, 27, 21},
                new Integer[]{17, 23, 29, 34, 28, 22},
                new Integer[]{18, 24, 30, 35, 29, 23},
                new Integer[]{19, 25, 31, 36, 30, 24},
                new Integer[]{20, 26, 32, 37, 31, 25},
                //Fourth Row
                new Integer[]{28, 34, 39, 43, 38, 33},
                new Integer[]{29, 35, 40, 44, 39, 34},
                new Integer[]{30, 36, 41, 45, 40, 35},
                new Integer[]{31, 37, 42, 46, 41, 46},
                //Fifth Row
                new Integer[]{39, 44, 38, 51, 47, 43},
                new Integer[]{40, 45, 49, 52, 48, 44},
                new Integer[]{41, 46, 40, 53, 49, 45}
        };
        return positions[id];
    }

    private Integer[] idToSettlements(){
        Integer[][] settlementsForIds = new Integer[][]{
            //First Row
            new Integer[]{0},
            new Integer[]{},
            new Integer[]{0},
            //Second Row
            new Integer[]{},
            new Integer[]{0},
            new Integer[]{0},
            new Integer[]{},
            //Third Row
            new Integer[]{0,3},
            new Integer[]{},
            new Integer[]{},
            new Integer[]{},
            new Integer[]{0,3},
            //Fourth Row
            new Integer[]{},
            new Integer[]{},
            new Integer[]{},
            new Integer[]{},
            //Fifth Row
            new Integer[]{1,3},
            new Integer[]{1},
            new Integer[]{3},
        };
        return settlementsForIds[id];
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
