package comp1140.ass2;

import gittest.A;
import gittest.C;

import java.util.*;
public class Player {
    private Character name;
    private int points = 0;
    private LinkedHashMap<Character, Integer> resources;
    private ArrayList<Building> buildings;
    private int longestRoad = 0;

    private boolean longestRoadUpToDate = false;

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
        String formattedPoints = (points >=10) ? String.valueOf(this.points) : "0" + this.points;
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

    public boolean isLargestArmy() {
        return hasLargestArmy;
    }
    public boolean isLongestRoad(){
        return hasLongestRoad;
    }

    public void addBuilding(Building b){
        if(!hasBuilding(b.getType(), b.getLocation()) && !hasBuilding(b.getType(), b.getLocation(), b.getDestination())){
            if(b.getType() == Building.BuildingType.KNIGHT && !hasBuilding(Building.BuildingType.UKNIGHT, b.getLocation())){
               buildings.add(new Building(Building.BuildingType.UKNIGHT, b.getLocation()));
           }else{
               buildings.add(b);
           }
           if (b.getType() == Building.BuildingType.ROAD) {
               longestRoadUpToDate = false;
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

    public HashMap<String, ArrayList<String>> roadToAdjMap(String[] roadList){
        HashMap<String, ArrayList<String>> adjMap = new HashMap();

        for(int i = 0; i< roadList.length; i++){
            String node1 = Character.toString(roadList[i].charAt(1)) + roadList[i].charAt(2);
            String node2 = Character.toString(roadList[i].charAt(3)) + roadList[i].charAt(4);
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
        return adjMap;
    }

    public void updateLongestRoad() {
        if (!longestRoadUpToDate) {
            String playerState = toString();
            String[] road = getRoads(playerState)[0];
            if (road.length == 0 || road.length == 1 || road.length == 2) {
                longestRoad = road.length;
            } else {
                longestRoad = longestRoadHelper(playerState);
            }
            longestRoadUpToDate = true;
        }
    }

    public int getLongestRoad() {
        return longestRoad;
    }

    public String getSwappableResources(){
        StringBuilder sb = new StringBuilder();
        for(Building b : buildings){
            if(b.getType() == Building.BuildingType.UKNIGHT){
                sb.append(getResourceFromId(b.getLocation()));
            }
        }
        return sb.toString();
    }

    private Character getResourceFromId(int id){
        Character[] typesOfSquare = new Character[]{
                'w','g','o',
                'o','b','l','w',
                'g','l','?', '?','b', 'g',
                'w','b','l','o',
                'o','g','w'
        };
        return typesOfSquare[id];
    }

    public int longestRoadHelper(String playerState){
        String[] road = getRoads(playerState)[0];
        HashMap <String, ArrayList <String>> roadMap = roadToAdjMap(road);
        int length1 = 0;
        for (String i : roadMap.keySet()) {
            if(roadMap.get(i).size() != 0) {
                ArrayList <String> roadsCounted = new ArrayList<>();
                int length2 = lengthOfLongestRoadInNode(i, roadsCounted, roadMap);
                length1 = Math.max(length1, length2);
            }
        }
        return length1;
    }

    public int lengthOfLongestRoadInNode(String current,ArrayList<String> roadsCounted,HashMap<String, ArrayList<String>> roadMap) {
        ArrayList<String> nodesToBeVisited = new ArrayList<>();
        ArrayList<String> nodesAdjacent = roadMap.get(current);
        for (String i :nodesAdjacent) {
            if (roadsCounted.contains("R" + current+ i) == false && roadsCounted.contains("R" + i + current) == false) {
                nodesToBeVisited.add(i);
            }
        }
        if (nodesToBeVisited.size() == 0) {
            return roadsCounted.size();
        }
        else {
            int length1 = 0;
            for (String j: nodesToBeVisited) {
                ArrayList<String> roadsCounted1 = new ArrayList<>(roadsCounted);
                roadsCounted1.add("R" + current + j);
                int length2 = lengthOfLongestRoadInNode(j, roadsCounted1, roadMap);
                length1 = Math.max(length1, length2);
            }
            return length1;
        }
    }

    public static String[][] getRoads(String playerState){
        ArrayList<String> roads = new ArrayList<>();
        int i = 1;
        while (i < playerState.length()) {
            if ((playerState.charAt(i) =='R' )) {
                if(i+1 <= playerState.length()-1) {
                    int j = i + 1;
                    String road = Character.toString(playerState.charAt(i));
                    while (j <= playerState.length() - 1 && j <= i + 4) {
                        if (Character.isDigit(playerState.charAt(j))) {
                            road = road + playerState.charAt(j);
                        }
                        j++;
                    }
                    roads.add(road);
                    i += 5;
                }
                else {
                    roads.add(String.valueOf(playerState.charAt(i)));
                    i++;
                }
            }
            else {
                i++;
            }
        }
        String[][] structures = new String[][]{roads.stream().toArray(String[]::new)};
        return structures;
    }

    public static ArrayList<String> allRoads (String[][] roads) {
        ArrayList<String> possibleRoads = new ArrayList<>();
        ArrayList<String> roadList = new ArrayList<>(Arrays.asList(roads[0]));
        for(String r : roadList){
            String node1 = Character.toString(r.charAt(1)) + r.charAt(2);
            String node2 = Character.toString(r.charAt(3)) + r.charAt(4);
            ArrayList<String> rNode1 = surroundingRoads(node1);
            ArrayList<String> rNode2 = surroundingRoads(node2);
            ArrayList<String> l1 = new ArrayList<>(rNode1);
            ArrayList<String> l2 = new ArrayList<>(rNode2);
            for(String i: l1){
                if(roadList.contains(i)) {
                    rNode1.remove(i);
                }
            }
            for(String i: l2){
                if(roadList.contains(i)) {
                    rNode2.remove(i);
                }
            }
            possibleRoads.addAll(rNode1);
            possibleRoads.addAll(rNode2);
        }
        return possibleRoads;
    }

    public static ArrayList<String> surroundingRoads(String location) {
        ArrayList<String> roads = new ArrayList<>();
        ArrayList<String> validRoads = neighbourRoads(location);
        int point = Integer.parseInt(location);
        for (String i : validRoads) {
            String road;
            int current = Integer.parseInt(i);
            String s = i;
            if (current < 10) {
                s = "0" + s;
            }
            if (current < point) {
                road = "R" + s + location;
            } else {
                road = "R" + location + s;
            }
            roads.add(road);
        }
        return roads;
    }

    // Method to be checked again.
    public static ArrayList<String> neighbourRoads(String location) {
        ArrayList<String> roads = new ArrayList<>();
        int point = Integer.parseInt(location);

        if ((point <= 2 && point >= 0) || (point >= 51 && point <= 53)) {
            if ((point >= 51 && point <= 53)) {
                roads.add(Integer.toString(point - 03));
                roads.add(Integer.toString(point - 04));
            }
            else {
                roads.add(Integer.toString(point + 03));
                roads.add(Integer.toString((point + 04)));
            }
            return roads;
        }
        else if (point >= 07 && point <= 10) {
            roads.add(Integer.toString(point + 05));
            roads.add(Integer.toString(point - 04));
            roads.add(Integer.toString(point + 04));
        }
        else if ((point >= 11 && point <= 15) || (point >= 33 && point <= 37)) {
            if (point == 11) {
                roads.add(Integer.toString((point - 04)));
            }
            else if (point == 15) {
                roads.add(Integer.toString((point - 05)));
            }
            else if ((point >= 33 && point <= 37)) {
                roads.add(Integer.toString((point - 05)));
                roads.add(Integer.toString((point - 06)));

            }
            else {
                roads.add(Integer.toString((point - 05)));
                roads.add(Integer.toString((point - 04)));
            }
            roads.add(Integer.toString((point + 05)));
            return roads;
        }
        else if ((point >= 16 && point <= 20)) {
            roads.add(Integer.toString((point - 05)));
            roads.add(Integer.toString((point + 05)));
            roads.add(Integer.toString((point + 06)));
            return roads;
        }
        else if (point >= 38 && point <= 42) {
            if (point == 38) {
                roads.add(Integer.toString(point + 05));
            }
            else if (point == 42) {
                roads.add(Integer.toString(point + 04));
            }
            else {
                roads.add(Integer.toString(point + 05));
                roads.add(Integer.toString(point + 04));
            }
            roads.add(Integer.toString(point - 05));
            return roads;
        }
        else if (point >= 27 && point <= 32) {
            if (point == 27) {
                roads.add(Integer.toString(point + 06));
            }
            else if (point == 32) {
                roads.add(Integer.toString(point + 05));
            }
            else {
                roads.add(Integer.toString(point + 05));
                roads.add(Integer.toString(point + 06));
            }
            roads.add(Integer.toString((point - 06)));
            return roads;
        }
        else if ((point >= 47 && point <= 50)) {
            if (point == 47) {
                roads.add(Integer.toString(point + 04));
            }
            else if (point == 50) {
                roads.add(Integer.toString(point + 03));
            }
            else {
                roads.add(Integer.toString(point + 04));
                roads.add(Integer.toString(point + 03));
            }
            roads.add(Integer.toString(point - 04));
            return roads;
        }
        else if (point >= 21 && point <= 26) {
            if (point == 21) {
                roads.add(Integer.toString(point - 05));
            }
            else if (point == 26) {
                roads.add(Integer.toString(point - 06));
            }
            else {
                roads.add(Integer.toString(point - 05));
                roads.add(Integer.toString(point - 06));
            }
            roads.add(Integer.toString((point + 06)));
            return roads;
        }
        else if ((point >= 3 && point <= 6) || (point >= 43 && point <= 46)) {
            if (point == 3) {
                roads.add(Integer.toString((point - 03)));
            }
            else if (point == 6) {
                roads.add(Integer.toString((point - 04)));
            }
            else if ((point >= 43 && point <= 46)) {
                roads.add(Integer.toString((point - 05)));
                roads.add(Integer.toString((point - 04)));
            }
            else {
                roads.add(Integer.toString((point - 03)));
                roads.add(Integer.toString((point - 04)));
            }
            roads.add(Integer.toString((point + 04)));
            return roads;
        }
        return roads;
    }
}
