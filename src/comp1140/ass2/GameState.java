package comp1140.ass2;

import java.util.*;

public class GameState {
    private Player w;
    private Player x;
    private ArrayList<String> splits;

    private Player currentPlayer;
    private Player waitingPlayer;

    public LinkedHashMap<String, LinkedHashSet<String>> adjacencyMap = new LinkedHashMap<>();

    public HashSet<String> allRoads = new HashSet<>();

    public HashSet<String> coastalRoads = new HashSet<>();

    GameState(){
        ArrayList<ArrayList<String>> allNodes = new ArrayList<>();
        allNodes.add(new ArrayList<>(Arrays.asList("00", "01", "02")));
        allNodes.add(new ArrayList<>(Arrays.asList("03", "04", "05", "06")));
        allNodes.add(new ArrayList<>(Arrays.asList("07", "08", "09", "10")));
        allNodes.add(new ArrayList<>(Arrays.asList("11", "12", "13", "14", "15")));
        allNodes.add(new ArrayList<>(Arrays.asList("16", "17", "18", "19", "20")));
        allNodes.add(new ArrayList<>(Arrays.asList("21", "22", "23", "24", "25", "26")));
        allNodes.add(new ArrayList<>(Arrays.asList("27", "28", "29", "30", "31", "32")));
        allNodes.add(new ArrayList<>(Arrays.asList("33", "34", "35", "36", "37")));
        allNodes.add(new ArrayList<>(Arrays.asList("38", "39", "40", "41", "42")));
        allNodes.add(new ArrayList<>(Arrays.asList("43", "44", "45", "46")));
        allNodes.add(new ArrayList<>(Arrays.asList("47", "48", "49", "50")));
        allNodes.add(new ArrayList<>(Arrays.asList("51", "52", "53")));

        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < allNodes.get(i).size(); j++) {
                if ((i % 2 == 1 & i != 11) | (i % 2 == 0 & j == 0)) {
                    LinkedHashSet<String> ijList = new LinkedHashSet<>();
                    if (adjacencyMap.get(allNodes.get(i).get(j)) != null) {
                        ijList = adjacencyMap.get(allNodes.get(i).get(j));
                    }
                    ijList.add(allNodes.get(i+1).get(j));
                    adjacencyMap.put(allNodes.get(i).get(j), ijList);


                    LinkedHashSet<String> list = new LinkedHashSet<>();
                    if (adjacencyMap.get(allNodes.get(i+1).get(j)) != null) {
                        list = adjacencyMap.get(allNodes.get(i+1).get(j));
                    }
                    list.add(allNodes.get(i).get(j));
                    adjacencyMap.put(allNodes.get(i+1).get(j), list);
                }
                if (i % 2 == 0) {
                    if (i/2 < 3) {
                        LinkedHashSet<String> ijList = new LinkedHashSet<>();
                        if (adjacencyMap.get(allNodes.get(i).get(j)) != null) {
                            ijList = adjacencyMap.get(allNodes.get(i).get(j));
                        }
                        ijList.add(allNodes.get(i+1).get(j));
                        ijList.add(allNodes.get(i+1).get(j+1));
                        adjacencyMap.put(allNodes.get(i).get(j), ijList);


                        LinkedHashSet<String> rList = new LinkedHashSet<>();
                        if (adjacencyMap.get(allNodes.get(i+1).get(j)) != null) {
                            rList = adjacencyMap.get(allNodes.get(i+1).get(j));
                        }
                        rList.add(allNodes.get(i).get(j));
                        adjacencyMap.put(allNodes.get(i+1).get(j), rList);


                        LinkedHashSet<String> lList = new LinkedHashSet<>();
                        if (adjacencyMap.get(allNodes.get(i+1).get(j+1)) != null) {
                            lList = adjacencyMap.get(allNodes.get(i+1).get(j+1));
                        }
                        lList.add(allNodes.get(i).get(j));
                        adjacencyMap.put(allNodes.get(i+1).get(j+1), lList);
                    } else {
                        if (j == allNodes.get(i).size()-1) {
                            LinkedHashSet<String> ijList = new LinkedHashSet<>();
                            if (adjacencyMap.get(allNodes.get(i).get(j)) != null) {
                                ijList = adjacencyMap.get(allNodes.get(i).get(j));
                            }
                            ijList.add(allNodes.get(i+1).get(j-1));
                            adjacencyMap.put(allNodes.get(i).get(j), ijList);


                            LinkedHashSet<String> list = new LinkedHashSet<>();
                            if (adjacencyMap.get(allNodes.get(i+1).get(j-1)) != null) {
                                list = adjacencyMap.get(allNodes.get(i+1).get(j-1));
                            }
                            list.add(allNodes.get(i).get(j));
                            adjacencyMap.put(allNodes.get(i+1).get(j-1), list);
                        } else {
                            if (j != 0) {
                                LinkedHashSet<String> ijList = new LinkedHashSet<>();
                                if (adjacencyMap.get(allNodes.get(i).get(j)) != null) {
                                    ijList = adjacencyMap.get(allNodes.get(i).get(j));
                                }
                                ijList.add(allNodes.get(i+1).get(j-1));
                                ijList.add(allNodes.get(i+1).get(j));
                                adjacencyMap.put(allNodes.get(i).get(j), ijList);


                                LinkedHashSet<String> rList = new LinkedHashSet<>();
                                if (adjacencyMap.get(allNodes.get(i+1).get(j-1)) != null) {
                                    rList = adjacencyMap.get(allNodes.get(i+1).get(j-1));
                                }
                                rList.add(allNodes.get(i).get(j));
                                adjacencyMap.put(allNodes.get(i+1).get(j-1), rList);


                                LinkedHashSet<String> lList = new LinkedHashSet<>();
                                if (adjacencyMap.get(allNodes.get(i+1).get(j)) != null) {
                                    lList = adjacencyMap.get(allNodes.get(i+1).get(j));
                                }
                                lList.add(allNodes.get(i).get(j));
                                adjacencyMap.put(allNodes.get(i+1).get(j), lList);
                            }
                        }
                    }
                }
            }
        }
        Set<String> k = adjacencyMap.keySet();
        ArrayList<String> keys = new ArrayList<>(k);
        for (int i = 0; i < 54; i++) {
            LinkedHashSet<String> n = adjacencyMap.get(keys.get(i));
            ArrayList<String> nodes = new ArrayList<>(n);
            for (String node : nodes) {
                if (Integer.parseInt(keys.get(i)) > Integer.parseInt(node)) {
                    allRoads.add(node + keys.get(i));
                } else {
                    allRoads.add(keys.get(i) + node);
                }
            }
        }
        for (int i = 0; i < 54; i++) {
            if (adjacencyMap.get(keys.get(i)).size() == 2) {
                LinkedHashSet<String> n = adjacencyMap.get(keys.get(i));
                ArrayList<String> nodes = new ArrayList<>(n);
                for (String node : nodes) {
                    if (Integer.parseInt(keys.get(i)) > Integer.parseInt(node)) {
                        coastalRoads.add(node + keys.get(i));
                    } else {
                        coastalRoads.add(keys.get(i) + node);
                    }
                }
            }
        }
    }

    public GameState(String boardState){
        splits = splitBoardState(boardState);
        if(getTurn().charAt(0) == 'W'){
            w = new Player(splits.get(1), getTurn(), splits.get(3));
            x = new Player(splits.get(2), splits.get(4));
            currentPlayer =w;
            waitingPlayer = x;
        }else{
            w = new Player(splits.get(1), splits.get(3));
            x = new Player(splits.get(2), getTurn(), splits.get(4));
            currentPlayer =x;
            waitingPlayer =w;
        }
    }

    public Player getW() {
        return w;
    }

    public Player getX() {
        return x;
    }
    public Player currentPlayer(){
        if(getTurn().charAt(0) == 'W'){
            return w;
        }else{
            return x;
        }
    }
    public Player waitingPlayer(){
        if(getTurn().charAt(0) == 'W'){
            return x;
        }else{
            return w;
        }
    }
    public String getTurn(){
        return splits.get(0);
    }
    public String getPlayerWState(){
        return w.toString();
    }
    public String getPlayerXState(){
        return x.toString();
    }
    public String getPlayerWScore(){
        return splits.get(3);
    }
    public String getPlayerXScore(){
        return splits.get(4);
    }
    public ArrayList<String> splitBoardState(){
        return splits;
    }

    public void applyAction(String action){
        Player p = currentPlayer();
        LinkedHashMap<Character, Integer> pResources= p.getResources();
        if(w.getPoints() >= 10 || x.getPoints() >= 10) return;
        //Setup
        if(getTurn().charAt(1) == '0'){
            String road = action.substring(5);
            p.addBuilding(w.stringToBuildings(road).get(0));
            return;
        }

        if(action.startsWith("swap")){
            String swap = action.substring(4);
            pResources.put(swap.charAt(1), pResources.getOrDefault(swap.charAt(1), 0)+1);
            pResources.put(swap.charAt(0), pResources.get(swap.charAt(0))-1);
            Building knight = p.getBuildingsOfType(Building.BuildingType.UKNIGHT).get(0);
            p.addBuilding(new Building(Building.BuildingType.KNIGHT, knight.getLocation()));
            p.getBuildings().remove(knight);
        }else if(action.startsWith("build")){
            String build = action.substring(5);
            Building newBuilding = p.stringToBuildings(build).get(0);
            p.addBuilding(newBuilding);
            switch (build.charAt(0)){
                case 'C'->{
                }
                case 'R' ->{
                    pResources.put('l', pResources.get('l')-1);
                    pResources.put('b', pResources.get('b')-1);
                }
                case 'S' ->{
                    pResources.put('b', pResources.get('b')-1);
                    pResources.put('g', pResources.get('g')-1);
                    pResources.put('l', pResources.get('l')-1);
                    pResources.put('w', pResources.get('w')-1);
                    p.addPoints(1);
                }
                case 'T' ->{
                    pResources.put('g', pResources.get('g')-2);
                    pResources.put('o', pResources.get('o')-3);
                    p.addPoints(2);
                }
                case 'K' ->{
                    pResources.put('g', pResources.get('g')-1);
                    pResources.put('o', pResources.get('o')-1);
                    pResources.put('w', pResources.get('w')-1);
                }

            }
        }else if(action.startsWith("trade")){
            String trade = action.substring(5);
            pResources.put('m', pResources.get('m')-2);
            pResources.put(trade.charAt(0), pResources.getOrDefault(trade.charAt(0),0) +1);
        }
    }

    /**
     *
     * @param boardState
     * @return An ArrayList of the various string representations of board states.
     */


    public ArrayList<String> splitBoardState(String boardState){
        int lastSplit = 0;
        ArrayList<String> splits = new ArrayList<>();
        for(int i = 0; i< boardState.length(); i++){
            if((boardState.charAt(i) == 'X' || boardState.charAt(i) == 'W') && i != 0){
                splits.add(boardState.substring(lastSplit, i));
                lastSplit = i;
            }else if(i == boardState.length()-1){
                splits.add(boardState.substring(lastSplit, i+1));
            }
        }
        return splits;
    }

    @Override
    public String toString() {
        //Functionality to update score for w and x
        if(w.longestRoad() > x.longestRoad() && w.longestRoad() >= 5){
            w.setLongestRoad(true);
            x.setLongestRoad(false);
        }else if(x.longestRoad() > w.longestRoad() && x.longestRoad() >=5){
            w.setLongestRoad(false);
            x.setLongestRoad(true);
        }
        if(w.getArmy() > x.getArmy() && w.getArmy() >= 3){
            w.setLargestArmy(true);
            x.setLargestArmy(false);
        }else if(x.getArmy() > w.getArmy() && x.getArmy() >=3){
            w.setLargestArmy(false);
            x.setLargestArmy(true);
        }
        return currentPlayer().generateTurn() + getPlayerWState() + getPlayerXState() + w.getScore() + x.getScore();
    }

    public void nextTurn(){
        Player oldCurrentPlayer = currentPlayer;
        Player oldWaitingPlayer = waitingPlayer;
        waitingPlayer = oldCurrentPlayer;
        currentPlayer = oldWaitingPlayer;
    }

    public static void main(String[] args) {
        System.out.println(new GameState().adjacencyMap);
        System.out.println(new GameState().allRoads);
        System.out.println(new GameState().allRoads.size());
        System.out.println(Arrays.deepToString(new GameState().generateActionSequences("W00WXW00X00")));
        System.out.println(new GameState().coastalRoads);
        System.out.println(new GameState().coastalRoads.size());
    }

    //  all action sequences for start game
    public String[][] generateActionSequences(String boardState) {
        //set-up stage
        if (boardState == ExampleGames.EMPTY_BOARD_STATE) {
            String[][] buildCRoads = new String[30][];
            ArrayList<String> roads = new ArrayList<>(coastalRoads);
            for (int i = 0; i < 30; i++) {
                buildCRoads[i] = new String[] {"buildR" + roads.get(i)};
            }
            return buildCRoads;
        }
        return null;
    }



//    // returns array list of all roads 5 steps away
//    public String[][] roads5Away(String firstRoad) {
//        ArrayList<String> farRoads = new ArrayList<>(coastalRoads);
//        HashSet<String> badNodes = new HashSet<>();
//        String node1 = firstRoad.substring(0,2);
//        String node2 = firstRoad.substring(2,3);
//
//        LinkedHashSet<String> cur1 = adjacencyMap.get(node1);
//        badNodes.add(node1);
//        for (int i = 0; i < 3; i++) {
//            for (String node : cur1) {
//                badNodes.add(node);
//                cur1 = adjacencyMap.get(node);
//            }
//        }
//
//        LinkedHashSet<String> cur2 = adjacencyMap.get(node2);
//        badNodes.add(node2);
//        for (int i = 0; i < 3; i++) {
//            for (String node : cur2) {
//                badNodes.add(node);
//                cur2 = adjacencyMap.get(node);
//            }
//        }
//        return null;
//    }
}









