package comp1140.ass2;

import gittest.A;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;

public class Player {
    private Character name;
    private int points = 0;
    private LinkedHashMap<Character, Integer> resources;
    private ArrayList<Building> buildings;
    private int longestRoad = 0;

    Player(String playerState){
        name = playerState.charAt(0);
        buildings = stringToBuildings(playerState.substring(1));
    }
    Player(String name, int points){

    }

    /**
     *
     * @return number of points this player has
     */
    public int getPoints() {
        return 0;
    }

    /**
     *
     * @return number of knights this player has
     */
    public int countKnights(){
        return 0;
    }

    /**
     *
     * @return number of roads this player has
     */
    public int countRoads(){
        return 0;
    }

    /**
     * Add points to a Player
     * @param points
     */
    public void addPoints(int points){

    }

    public int getLongestRoad(){
        int currentLongest = 0;
        for(Building b : buildings){
            if(b.getType() != Building.BuildingType.ROAD) continue;

        }
        return 0;
    }

    public int getArmy(){
        int armySize = 0;
        for(Building b : buildings){
            if(b.getType() == Building.BuildingType.KNIGHT || b.getType() == Building.BuildingType.UKNIGHT) armySize++;
        }
        return armySize;
    }

    public ArrayList<Building> stringToBuildings(String buildingList){
        ArrayList<Building> newBuildings = new ArrayList<>();
        for(int i = 0; i< buildingList.length(); i++){
            Building b;
            char c = buildingList.charAt(i);
            if(c == 'C'){
                int loc = Integer.parseInt(String.valueOf(buildingList.charAt(i+1)));
                 b = new Building(Building.BuildingType.CASTLE, loc);
                i++;
            }else if (c == 'J') {
                int from = 10* Integer.parseInt(String.valueOf(buildingList.charAt(i+1))) + Integer.parseInt(String.valueOf(buildingList.charAt(i+2)));
                b = new Building(Building.BuildingType.UKNIGHT, from);
                 i+=2;
            }else if(c == 'K'){
                int from = 10* Integer.parseInt(String.valueOf(buildingList.charAt(i+1))) + Integer.parseInt(String.valueOf(buildingList.charAt(i+2)));
                b = new Building(Building.BuildingType.KNIGHT, from);
                 i+=2;
            } else if(c == 'R'){
                int from = 10* Integer.parseInt(String.valueOf(buildingList.charAt(i+1))) + Integer.parseInt(String.valueOf(buildingList.charAt(i+2)));
                int destination = 10* Integer.parseInt(String.valueOf(buildingList.charAt(i+3))) + Integer.parseInt(String.valueOf(buildingList.charAt(i+4)));
                b = new Building(Building.BuildingType.ROAD, from, destination);
                i+=2;
            }else if(c == 'S'){
                int from = 10* Integer.parseInt(String.valueOf(buildingList.charAt(i+1))) + Integer.parseInt(String.valueOf(buildingList.charAt(i+2)));
                b = new Building(Building.BuildingType.SETTLEMENT, from);
            }else if(c == 'T'){
                int from = 10* Integer.parseInt(String.valueOf(buildingList.charAt(i+1))) + Integer.parseInt(String.valueOf(buildingList.charAt(i+2)));
                b = new Building(Building.BuildingType.CITY, from);
            }else{
                continue;
            }
            newBuildings.add(b);
        }
        return newBuildings;
    }


}
