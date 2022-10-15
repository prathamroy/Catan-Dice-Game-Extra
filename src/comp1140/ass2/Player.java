package comp1140.ass2;

import gittest.A;

import java.util.*;

public class Player {
    private Character name;
    private int points = 0;
    private LinkedHashMap<Character, Integer> resources;
    private ArrayList<Building> buildings;
    private int longestRoad = 0;
    private String score;
    private String turn;

    private boolean hasLongestRoad = false;
    private boolean hasLargestArmy = false;

    Player(String playerState){
        name = playerState.charAt(0);
        buildings = stringToBuildings(playerState.substring(1));
        resources = new LinkedHashMap<>();
        System.out.println("CONSTRUCTOR 1");
    }
    Player(String playerState, int points){
        name = playerState.charAt(0);
        buildings = stringToBuildings(playerState.substring(1));
        resources = new LinkedHashMap<>();
        this.points = points;
    }
    Player(String playerState, String score){
        name = playerState.charAt(0);
        buildings = stringToBuildings(playerState.substring(1));
        this.score = score;
        if(score.contains("R")) hasLongestRoad = true;
        if(score.contains("A")) hasLargestArmy = true;
        points = 10* Integer.parseInt(score.charAt(1)+"") + Integer.parseInt(score.charAt(2) +"");
    }

    Player(String playerState, String turn, String score){
        name = playerState.charAt(0);
        buildings = stringToBuildings(playerState.substring(1));
        resources = stringToResources(turn.substring(3));
        this.turn = turn;
        this.score = score;
        if(score.contains("R")) hasLongestRoad = true;
        if(score.contains("A")) hasLargestArmy = true;
        points = 10* Integer.parseInt(score.charAt(1)+"") + Integer.parseInt(score.charAt(2) +"");
    }

    /**
     *
     * @return number of points this player has
     */
    public int getPoints() {
        return points;
    }


    public String getScore(){
        String formattedPoints = (this.points >=10) ? String.valueOf(this.points) : "0" + this.points;
        String longest = "";
        if(hasLargestArmy && hasLongestRoad){
            longest = "RA";
        } else if (hasLongestRoad) {
            longest = "R";
        }else if(hasLargestArmy){
            longest = "A";
        }
        return this.name + formattedPoints + longest;
    }

    /**
     *
     * @return number of knights this player has
     */
    public int countKnights(String playerState){
        int a = playerState.length();
        int c = 0;
        for (int i=0;i<a;i++){
            if ((playerState.charAt(i)=='K') || (playerState.charAt(i)=='J')){
                c = c+1;
            }
        }
        return c;
    }

    /**
     *
     * @return number of roads this player has
     */
    public int countRoads(String playerState){
        int a = playerState.length();
        int c = 0;
        for (int i= 0;i<a;i++){
            if (playerState.charAt(i)=='R'){
                c = c+1;
            }
        }
        return c;
    }

    /**
     * Add points to a Player
     * @param points
     */
    public void addPoints(int points){
        this.points += points;
    }

    public Character getName() {
        return name;
    }

    public LinkedHashMap<Character, Integer> getResources(){
        return resources;
    }

    public void setResources(LinkedHashMap<Character, Integer> resourceMap) {
        this.resources = resourceMap;
//        System.out.println("setResources: " + resources);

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

    public void upgradeKnight(int location){

    }

    public void addBuilding(Building b){
        if(!hasBuilding(b.getType(), b.getLocation()) && !hasBuilding(b.getType(), b.getLocation(), b.getDestination())){
            if(b.getType() == Building.BuildingType.KNIGHT && !hasBuilding(Building.BuildingType.UKNIGHT, b.getLocation())){
               buildings.add(new Building(Building.BuildingType.UKNIGHT, b.getLocation()));
           }else{
               buildings.add(b);
           }
        }
    }

    public void removeBuilding(Building b){
        int toRemove =-1;
        for(int i = 0; i < buildings.size(); i++){
            Building building= buildings.get(i);
            if(building.getType().equals(b.getType()) && building.getLocation() == b.getLocation()){
                toRemove = i;
                break;
            }
        }
        if(toRemove != -1){
            buildings.remove(toRemove);
        }
    }

    public boolean hasRoadToPoint(int point){
        for(Building b : buildings){
            if(b.getType() != Building.BuildingType.ROAD) continue;
            if(b.getLocation() == point || b.getDestination() == point) return true;
        }
        return false;
    }

    public static LinkedHashMap<Integer, LinkedHashSet<Integer>> getAdjMap(ArrayList<Building> roads){
        LinkedHashMap<Integer, LinkedHashSet<Integer>> adjMap = new LinkedHashMap<>();

        for(Building r : roads){
            if (r.getType() != Building.BuildingType.ROAD) {return null;}
            Integer node1 = r.getLocation();
            Integer node2 = r.getDestination();
            LinkedHashSet<Integer> node1Adj = new LinkedHashSet<>();
            if (adjMap.get(node1) != null) {
                node1Adj = adjMap.get(node1);
            }
            node1Adj.add(node2);
            adjMap.put(node1, node1Adj);

            LinkedHashSet<Integer> node2Adj = new LinkedHashSet<>();
            if (adjMap.get(node2) != null) {
                node2Adj = adjMap.get(node2);
            }
            node2Adj.add(node1);
            adjMap.put(node2, node2Adj);
        }
        return adjMap;
    }

    public static String adjMapToString(LinkedHashMap<Integer, LinkedHashSet<Integer>> adjMap) {
        String output = "";
        if (adjMap == null) {return output;}

        for (Integer i : adjMap.keySet()) {
            output += "A";
            if (i < 10) { output += "0" + Integer.toString(i); }
            else { output += Integer.toString(i); }
            for (Integer j: adjMap.get(i)) {
                if (j < 10) { output += "0" + Integer.toString(j); }
                else { output += Integer.toString(j); }
            }
        }
        return output;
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
        Map<Character, Integer> resourceMap = new LinkedHashMap<>(){{
            put('b', 0);
            put('g', 0);
            put('l', 0);
            put('m', 0);
            put('o', 0);
            put('w', 0);
        }};
        for(char c : resourceString.toCharArray()){
            resourceMap.put(c, resourceMap.get(c)+1);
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

    public void setLongestRoad(boolean hasLongest){
        if(hasLongestRoad && !hasLongest){
            this.points-=2;
        } else if(!hasLongestRoad && hasLongest){
            this.points += 2;
        }
        hasLongestRoad = hasLongest;
    }

    public void setLargestArmy(boolean hasLargest){
        if(hasLargestArmy && !hasLargest){
            this.points-=2;
        } else if(!hasLargestArmy && hasLargest){
            this.points += 2;
        }
        hasLargestArmy = hasLargest;
    }

    /**
     * Returns a string in the provided format
     * indicating the various buildings and
     * their locations the player has
     * @return a String representation of the buildings a player currently has
     */
    public String printBuildings(){
        StringBuilder sb = new StringBuilder();
        buildings.sort(Comparator.comparing(Building::toString));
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
            if(b.getType() == type && b.getLocation() == location && b.getType() != Building.BuildingType.ROAD){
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
    public int longestRoad() {
        HashMap<String, ArrayList<String>> adjMap = stateToAdjMap(toString());
        int max = 0;
        for (String v : adjMap.keySet()) {
            max = Math.max(max, longestHelper(v, new ArrayList<>(), adjMap));
        }
        return max;
    }
    private HashMap<String, ArrayList<String>> stateToAdjMap(String playerState){
        HashMap<String, ArrayList<String>> adjMap = new HashMap<String, ArrayList<String>>();

        for(int i = 1; i< playerState.length(); i++){
            char c = playerState.charAt(i);
            if (c == 'R') {
                String node1 = playerState.substring(i+1, i+3);
                String node2 = playerState.substring(i+3, i+5);
                ArrayList<String> node1Adj = new ArrayList<>();
                if (adjMap.get(node1) != null) {
                    node1Adj = adjMap.get(node1);
                }
                node1Adj.add(node2);
                adjMap.put(node1, node1Adj);

                ArrayList<String> node2Adj = new ArrayList<>();
                if (adjMap.get(node2) != null) {
                    node2Adj = adjMap.get(node2);
                }
                node2Adj.add(node1);
                adjMap.put(node2, node2Adj);
            }
        }
        return adjMap;
    }
    private int longestHelper(String cur, ArrayList<ArrayList<String>> edgesUsed, HashMap<String, ArrayList<String>> adjMap) {
        ArrayList<String> adjVertices = new ArrayList<>();
        for (int i = 0; i < adjMap.get(cur).size(); i++) {
            String v = adjMap.get(cur).get(i);
            if (!(edgesUsed.contains(new ArrayList<>(Arrays.asList(cur, v)))) && !(edgesUsed.contains(new ArrayList<>(Arrays.asList(v, cur))))) {
                adjVertices.add(v);
            }
        }

        if (adjVertices.size() == 0) {
            return edgesUsed.size();
        } else {
            int max = 0;
            for (String v : adjVertices) {
                ArrayList<ArrayList<String>> newEdgesUsed = (ArrayList<ArrayList<String>>) edgesUsed.clone();
                newEdgesUsed.add(new ArrayList<>(Arrays.asList(cur, v)));
                max = Math.max(max, longestHelper(v, newEdgesUsed, adjMap));
            }
            return max;
        }
    }


}
