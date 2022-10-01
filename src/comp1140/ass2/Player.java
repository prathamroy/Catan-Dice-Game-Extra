package comp1140.ass2;

import gittest.A;

import java.util.*;

public class Player {
    private Character name;
    private int points = 0;
    private LinkedHashMap<Character, Integer> resources;
    private ArrayList<Building> buildings;
    private int longestRoad = 0;

    private String turn;

    Player(String playerState){
        name = playerState.charAt(0);
        buildings = stringToBuildings(playerState.substring(1));
        resources = new LinkedHashMap<>();
    }
    Player(String playerState, int points){
        name = playerState.charAt(0);
        buildings = stringToBuildings(playerState.substring(1));
        resources = new LinkedHashMap<>();
        this.points = points;
    }
    Player(String playerState, String turn){
        name = playerState.charAt(0);
        buildings = stringToBuildings(playerState.substring(1));
        resources = stringToResources(turn.substring(3));
        this.turn = turn;
    }

    Player(String playerState, String turn, int points){
        name = playerState.charAt(0);
        buildings = stringToBuildings(playerState.substring(1));
        resources = stringToResources(turn.substring(3));
        this.points = points;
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
        this.points += points;
    }
    public int getLongestRoad(){
       return 0;
    }

    public Character getName() {
        return name;
    }

    public LinkedHashMap<Character, Integer> getResources(){
        return resources;
    }

    public void setResources(LinkedHashMap<Character, Integer> resources) {
        this.resources = resources;
    }
public String generateTurn(){
        return name + this.turn.substring(1,3) + resourcesToString();
}

    public ArrayList<Building> getBuildings() {
        return buildings;
    }

    public ArrayList<Building> getBuildingsOfType(Building.BuildingType type){
        ArrayList<Building> holder = new ArrayList<>();
        for(Building b : buildings){
            if(b.getType() == type) holder.add(b);
        }
        return holder;
    }

    public void addBuilding(Building b){
        if(!hasBuilding(b.getType(), b.getLocation()) && !hasBuilding(b.getType(), b.getLocation(), b.getDestination())){
            buildings.add(b);
        }
    }

    public boolean hasRoadToPoint(int point){
        for(Building b : buildings){
            if(b.getType() != Building.BuildingType.ROAD) continue;
            if(b.getLocation() == point || b.getDestination() == point) return true;
        }
        return false;
    }

    public int getArmy(){
        int armySize = 0;
        for(Building b : buildings){
            if(b.getType() == Building.BuildingType.KNIGHT || b.getType() == Building.BuildingType.UKNIGHT) armySize++;
        }
        return armySize;
    }

    /**
     * Given a String list of buildings and their locations convert each to the appropriate Building
     * @param buildingList
     * @return an ArrayList of Buildings.
     */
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

    public LinkedHashMap<Character, Integer> stringToResources(String resourceString){
        Map<Character, Integer> resourceMap = new LinkedHashMap<>();
        for(char c : resourceString.toCharArray()){
            if(resourceMap.containsKey(c)){
                resourceMap.put(c, resourceMap.get(c)+1);
            }else{
                resourceMap.put(c, 1);
            }
        }
        return (LinkedHashMap<Character, Integer>) resourceMap;
    }

    public String resourcesToString(){
        StringBuilder sb = new StringBuilder();
        for(char c : resources.keySet()){
            int resourceCount = resources.getOrDefault(c, 0);
            if(resourceCount== 0) continue;
            for(int i = 0; i < resourceCount; i++){
                sb.append(c);
            }
        }
        return sb.toString();
    }

    /**
     * Returns a string in the provided format
     * indicating the various buildings and
     * their locations the player has
     * @return a String representation of the buildings a player currently has
     */
    public String printBuildings(){
        StringBuilder sb = new StringBuilder();
        buildings.sort(Comparator.comparing(Building::getSymbol));
        for(Building b : buildings){
            switch (b.getType()){
                case CASTLE -> {
                    sb.append('C');
                    sb.append(b.getLocation());
                    continue;
                }
                case UKNIGHT -> sb.append('J');
                case KNIGHT -> sb.append('K');
                case ROAD -> sb.append('R');
                case SETTLEMENT -> sb.append('S');
                case CITY -> sb.append('T');
            }
            if(b.getLocation() <10){
                sb.append(0);
                sb.append(b.getLocation());
            }else{
                sb.append(b.getLocation());
            }
            if(b.getType() == Building.BuildingType.ROAD && b.getDestination() <10){
                sb.append(0);
                sb.append(b.getDestination());
            }else if(b.getType() == Building.BuildingType.ROAD){
                sb.append(b.getDestination());
            }
        }
        return sb.toString();
    }
    public boolean hasBuilding(Building.BuildingType type){
        for(Building b : buildings){
            if(b.getType() == type) return true;
        }
        return false;
    }
    public boolean hasBuilding(Building.BuildingType type, int location){
        for(Building b : buildings){
            if(b.getType() == type && b.getLocation() == location){
                return true;
            }
        }
        return false;
    }
    public boolean hasBuilding(Building.BuildingType type, int location, int destination){
        for(Building b : buildings){
            if(b.getType() == type && b.getLocation() == location && b.getDestination() == destination){
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return name + printBuildings();
    }
}
