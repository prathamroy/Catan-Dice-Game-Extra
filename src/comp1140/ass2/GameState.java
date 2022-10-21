package comp1140.ass2;

import comp1140.ass2.gui.Game;
import gittest.A;

import java.util.*;

//import static comp1140.ass2.CatanDiceExtra.isActionValid;
//import static comp1140.ass2.Player.allRoads;
//import static comp1140.ass2.Player.getRoads;

public class GameState {
    private Player w;
    private Player x;
    private Player y;
    private Player z;
    private ArrayList<String> splits;

    private Player currentPlayer;
    private Player waitingPlayer;

    private LinkedHashMap<String, LinkedHashSet<String>> adjacencyMap = new LinkedHashMap<>();

    private static HashSet<HashSet<String>> allRoads = new HashSet<>();

    private HashSet<HashSet<String>> coastalRoads = new HashSet<>();

    private ArrayList<String> orderedCoastal = new ArrayList<>();

    private ArrayList<ArrayList<String>> allNodes = new ArrayList<>();

    private ArrayList<String> players;

    private int numberOfDice;
    private int rollNumber;

    private int numberOfPlayers = 2;

    private static GameState gameState = new GameState("W00WXW00X00");

    private boolean hasBuiltInTurn =false;
    Dice d;

    public static String[] knightNodes = new String[]{"00","01","02","03","04","05","06","07","08","09","10","11","12","13","14","15","16","17","18","19"};
    public static String[] buildingNodes = new String[]{"00","01","02","07","08","09","10","16","17","18","19","20","33","34","35","36","37","43","44","45","46","51","52","53"};
    public static String[] cityNodes = new String[]{ "07","01","10","17","18","19","34","35","36","43","52","46"};
    public static String[] coastalNodes = new String[]{"R0003","R0004","R0104","R0105","R0205","R0206","R0610","R1015","R1520","R2026","R2632","R3237","R3742","R4650","R5053","R4953","R4952","R4852","R4851","R4751","R4347","R3843","R3338","R2733","R2127","R1621","R1116","R0711","R0307"};


    public void initialiseNodes() {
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

        orderedCoastal = new ArrayList<>(Arrays.asList("00", "04", "01", "05", "02", "06", "10", "15", "20", "26",
                "32", "37", "42", "46", "50", "53", "49", "52", "48", "51",
                "47", "43", "38", "33", "27", "21", "16", "11", "07", "03"));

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
                HashSet<String> road = new HashSet<>();
                road.add(node);
                road.add(keys.get(i));
                allRoads.add(road);
            }
        }
        for (int i = 0; i < 54; i++) {
            if (adjacencyMap.get(keys.get(i)).size() == 2) {
                LinkedHashSet<String> n = adjacencyMap.get(keys.get(i));
                ArrayList<String> nodes = new ArrayList<>(n);
                for (String node : nodes) {
                    HashSet<String> road = new HashSet<>();
                    road.add(node);
                    road.add(keys.get(i));
                    coastalRoads.add(road);
                }
            }
        }
    }
    GameState(){
        initialiseNodes();
    }

    public GameState(String boardState){
        initialiseNodes();
        splits = splitBoardState(boardState);
        numberOfDice = Integer.parseInt(String.valueOf(boardState.charAt(1)));
        rollNumber = Integer.parseInt(String.valueOf(boardState.charAt(2)));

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

        d = new Dice(0, numberOfDice);
    }

    public GameState(String boardState, int numberOfPlayers){
        this.numberOfPlayers = numberOfPlayers;
        splits = splitBoardState(boardState);
        w = new Player(splits.get(1), getTurn(), splits.get(3));
        x = new Player(splits.get(2), splits.get(4));

        if(numberOfPlayers == 3){
//            y = new Player(splits.get());
//            players = new ArrayList<>(List.of(w,x,y));
        }else if(numberOfPlayers == 4){

        }
        currentPlayer =w;
        waitingPlayer = x;
    }

    public static GameState getInstance() {
        return gameState;
    }
    public static void setInstance(String boardState){
        gameState = new GameState(boardState);
    }

    public Player getW() {
        return w;
    }

    public Player getX() {
        return x;
    }

    public Player getY(){return y;}

    public Player getZ(){return z;}

    public Player currentPlayer(){
        return currentPlayer;
    }
    public Player waitingPlayer(){
        return waitingPlayer;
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

    public int getNumberOfPlayers(){
        return numberOfPlayers;
    }

    public ArrayList<String> getPlayers(){
        return players;
    }

    public boolean isRollPhase() {
        return (rollNumber <3);
    }

    public boolean gameIsOver(){
        updateLongestRoad();
        if(numberOfPlayers == 2){
            return (w.getPoints() >= 10 || x.getPoints() >= 10);
        }else if(numberOfPlayers == 3){
            return (w.getPoints() >= 10 || x.getPoints() >= 10 || y.getPoints() >=10);
        }
        return (w.getPoints() >= 10 || x.getPoints() >= 10 || y.getPoints() >=10 || z.getPoints() >= 10);
    }

    String generateTurn(){
        StringBuilder sb = new StringBuilder();
        sb.append(currentPlayer.getName());
        sb.append(numberOfDice);
        sb.append(rollNumber);
        if(currentPlayer.getResources()== null){
            d.setNumDice(numberOfDice);
            currentPlayer.setResources(currentPlayer.stringToResources(d.rollResources()));
        }
        sb.append(currentPlayer.resourcesToString());
        return sb.toString();
    }

    public void applyAction(String action){
        Player p = currentPlayer();
        LinkedHashMap<Character, Integer> pResources= p.getResources();
        if (gameIsOver()) return;
        boolean buildPhase = true;
        //Setup
        if(generateTurn().charAt(1) == '0'){
            if(currentPlayer.getName() == 'W'){
                d.setNumDice(3);
            }else{
                d.setNumDice(4);
            }
            String rolledResources = d.rollResources();
            String road = action.substring(5);
            p.addBuilding(w.stringToBuildings(road).get(0));
            p.setResources(p.stringToResources(rolledResources));
            nextTurn();
            return;
        }
        if(action.startsWith("keep")){
            String resources = action.substring(4);
            //Player keeps all resources
            if(resources.length()==6 || resources.length() == numberOfDice) {
                rollNumber =3;
                return;
            }
            //Player doesn't keep all resources
            pResources.replaceAll((Character c, Integer v)->0);
            for(Character resource : resources.toCharArray()){
                    pResources.put(resource,pResources.get(resource)+1);
            }
            Dice n = new Dice(0, numberOfDice-resources.length());
            for(Character c : n.rollResources().toCharArray()){
                pResources.put(c, pResources.get(c)+1);
            }
            p.setResources(pResources);
            rollNumber++;
            return;
        }else if(action.startsWith("swap")){
            String swap = action.substring(4);
            ArrayList<Building> knights = p.getBuildingsOfType(Building.BuildingType.UKNIGHT);
            int lowestId = Integer.MAX_VALUE;
            Building pickedKnight = null;
            Building mysteryKnight = null;
            for(Building knight : knights){
                if(idToKnightType(knight.getLocation()) == swap.charAt(1) && knight.getLocation() < lowestId){
                    lowestId = knight.getLocation();
                    pickedKnight = knight;
                }else if(idToKnightType(knight.getLocation()) == '?'){
                    mysteryKnight = knight;
                }
            }

            pResources.put(swap.charAt(1), pResources.getOrDefault(swap.charAt(1), 0)+1);
            pResources.put(swap.charAt(0), pResources.get(swap.charAt(0))-1);
            //No resource knights
            if(pickedKnight == null){
                if (mysteryKnight != null) {
                    p.addBuilding(new Building(Building.BuildingType.KNIGHT, mysteryKnight.getLocation()));
                    p.getBuildings().remove(mysteryKnight);
                }
            }else{
                p.addBuilding(new Building(Building.BuildingType.KNIGHT, pickedKnight.getLocation()));
                p.getBuildings().remove(pickedKnight);
            }
        }else if(action.startsWith("build")){
            String build = action.substring(5);
            final Building newBuilding = p.stringToBuildings(build).get(0);
            p.addBuilding(newBuilding);
            switch (build.charAt(0)){
                case 'C'->{
                    p.addPoints(2);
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
                    p.removeBuilding(new Building(Building.BuildingType.SETTLEMENT, newBuilding.getLocation()));
                    pResources.put('g', pResources.get('g')-2);
                    pResources.put('o', pResources.get('o')-3);
                    p.addPoints(1);
                }
                case 'K' ->{
                    pResources.put('g', pResources.get('g')-1);
                    pResources.put('o', pResources.get('o')-1);
                    pResources.put('w', pResources.get('w')-1);
                    if(w.getArmy() > x.getArmy() && w.getArmy() >= 3){
                        w.setLargestArmy(true);
                        x.setLargestArmy(false);
                    }else if(x.getArmy() > w.getArmy() && x.getArmy() >=3){
                        w.setLargestArmy(false);
                        x.setLargestArmy(true);
                    }
                }
            }
        }else if(action.startsWith("trade")){
            String trade = action.substring(5);
            for(Character c : trade.toCharArray()){
                pResources.put('m', pResources.get('m')-2);
                pResources.put(c, pResources.getOrDefault(c,0) +1);
            }
            buildPhase=true;
        }

        if(buildPhase){
            rollNumber=3;
            hasBuiltInTurn =true;
        }
    }

    public void applyActionSequence(String[] actionSequence){
        for (String action : actionSequence) {
            applyAction(action);
        }
        if(hasBuiltInTurn) {
            nextTurn();
            hasBuiltInTurn = false;
        }
    }

    /**
     *
     * @param boardState
     * @return An ArrayList of the various string representations of board states.
     */


    public ArrayList<String> splitBoardState(String boardState){
        //W00 W X Y W00 X00 Y00
        //W00 W X Y Z W00 X00 Y00 Z00
        int lastSplit = 0;
        ArrayList<String> splits = new ArrayList<>();
        if(numberOfPlayers ==2){
            for(int i = 0; i< boardState.length(); i++){
                if((boardState.charAt(i) == 'X' || boardState.charAt(i) == 'W') && i != 0){
                    splits.add(boardState.substring(lastSplit, i));
                    lastSplit = i;
                }else if(i == boardState.length()-1){
                    splits.add(boardState.substring(lastSplit, i+1));
                }
            }
        }else if(numberOfPlayers == 3){
            for(int i = 0; i< boardState.length(); i++){
                if((boardState.charAt(i) == 'X' || boardState.charAt(i) == 'W' || boardState.charAt(i) == 'Y') && i != 0){
                    splits.add(boardState.substring(lastSplit, i));
                    lastSplit = i;
                }else if(i == boardState.length()-1){
                    splits.add(boardState.substring(lastSplit, i+1));
                }
            }
        }else if(numberOfPlayers ==4){
            for(int i = 0; i< boardState.length(); i++){
                if((boardState.charAt(i) == 'X' || boardState.charAt(i) == 'W' || boardState.charAt(i) == 'Y' || boardState.charAt(i) == 'Z') && i != 0){
                    splits.add(boardState.substring(lastSplit, i));
                    lastSplit = i;
                }else if(i == boardState.length()-1){
                    splits.add(boardState.substring(lastSplit, i+1));
                }
            }
        }
        return splits;
    }

    public void updateLongestRoad() {
        w.updateLongestRoad();
        x.updateLongestRoad();
        if(w.getLongestRoad() > x.getLongestRoad() && w.getLongestRoad() >= 5){
            w.setLongestRoad(true);
            x.setLongestRoad(false);
        } else if(x.getLongestRoad() > w.getLongestRoad() && x.getLongestRoad() >=5){
            w.setLongestRoad(false);
            x.setLongestRoad(true);
        }
    }

    @Override
    public String toString() {
        //Functionality to update score for w and x
        updateLongestRoad();
        if(w.getArmy() > x.getArmy() && w.getArmy() >= 3){
            w.setLargestArmy(true);
            x.setLargestArmy(false);
        }else if(x.getArmy() > w.getArmy() && x.getArmy() >=3){
            w.setLargestArmy(false);
            x.setLargestArmy(true);
        }
        return generateTurn() + getPlayerWState() + getPlayerXState() + w.getScore() + x.getScore();
    }

    public void nextTurn(){
        if(gameIsOver()) return;
        if(numberOfDice == 0 && currentPlayer.getName() =='X'){
            numberOfDice = 3;
        }else if(numberOfDice < 6 && numberOfDice >=3){
            numberOfDice++;
        }

        Player oldWaitingPlayer = waitingPlayer;
        waitingPlayer = currentPlayer;
        currentPlayer = oldWaitingPlayer;

        d.setNumDice(numberOfDice);
        currentPlayer.setResources(currentPlayer.stringToResources(d.rollResources()));

        if(rollNumber == 0 && waitingPlayer.getName() == 'W'){
            rollNumber=0;
        }else{
            rollNumber =1;
        }
    }
    public boolean isStartPhase(){
        return getTurn().charAt(1) == '0';
    }

    public boolean isBuildPhase(){
        return getTurn().charAt(2) == '3';
    }



// tests for set up phase
//    public static void main(String[] args) {
////        System.out.println(new GameState().adjacencyMap);
////        System.out.println(new GameState().allRoads);
////        System.out.println(allRoads.size());
////        System.out.println(new GameState().coastalRoads);
////        System.out.println(Arrays.deepToString(new GameState("W00WXW00X00").generateSetUpActionSequences()));
////        System.out.println(Arrays.deepToString(new GameState("X00WR0104XW00X00").generateSetUpActionSequences()));
////        System.out.println(Arrays.deepToString(new GameState("X00WR4952XW00X00").generateSetUpActionSequences()));
////        System.out.println(Arrays.deepToString(new GameState("X00WR4650XW00X00").generateSetUpActionSequences()));
//    }

    // roll phase test
//    public static void main(String[] args) {
//        System.out.println(Arrays.deepToString(new GameState("W61bgllmwWJ19K15K18R4045R4145R4549R4952R4953S45S53XK03K08R0711R1116R1621R1622R1722R2127R2228R2733R2833R2834S07S16W04AX04R").generateRollActionSequences()));
//    }

    //  all action sequences for start game
    public String[][] generateSetUpActionSequences() {
        //set-up stage
        ArrayList<String> roads = new ArrayList<>();
        System.out.println(this.coastalRoads.size());
        for (HashSet<String> road : this.coastalRoads) {
            ArrayList<String> r = new ArrayList<>(road);
            if (Integer.parseInt(r.get(0)) < Integer.parseInt(r.get(1))) {
                roads.add(r.get(0) + r.get(1));
            } else {
                roads.add(r.get(1) + r.get(0));
            }
        }
        if (this.toString().charAt(0) == 'W') {
            String[][] buildRoads = new String[30][];
            for (int i = 0; i < 30; i++) {

                buildRoads[i] = new String[] {"buildR" + roads.get(i)};
            }
            return buildRoads;
        }
        if (this.toString().charAt(0) == 'X') {
            ArrayList<String> badNodes = badNodes(this.toString().substring(5, 9));
            for (String badNode : badNodes) {
                roads.removeIf(c -> c.substring(0, 2).equals(badNode) | c.substring(2, 4).equals(badNode));
            }
            System.out.println(roads);
            String[][] buildRoads = new String[19][];
            for (int i = 0; i < 19; i++) {
                buildRoads[i] = new String[] {"buildR" + roads.get(i)};
            }
            return buildRoads;
        }
        return null;

    }

    public ArrayList<String> resourceCombinations(LinkedHashMap<Character, Integer> resources) {
        ArrayList<String> keep = new ArrayList<>();
        for (int b = 0; b <= resources.get('b'); b++) {
            for (int g = 0; g <= resources.get('g'); g++) {
                for (int l = 0; l <= resources.get('l'); l++) {
                    for (int m = 0; m <= resources.get('m'); m++) {
                        for (int o = 0; o <= resources.get('o'); o++) {
                            for (int w = 0; w <= resources.get('w'); w++) {
                                String string = Character.toString('b').repeat(b) +
                                        Character.toString('g').repeat(g) +
                                        Character.toString('l').repeat(l) +
                                        Character.toString('m').repeat(m) +
                                        Character.toString('o').repeat(o) +
                                        Character.toString('w').repeat(w);
                                keep.add(string);
                            }
                        }
                    }
                }
            }
        }
        return keep;
    }

    public String[][] generateRollActionSequences() {
        // roll phase
        LinkedHashMap<Character, Integer> resources = currentPlayer.getResources();
        ArrayList<String> keep = resourceCombinations(resources);
        String[][] rolls = new String[keep.size()][];
        for (int i = 0; i < keep.size(); i++) {
            rolls[i] = new String[] {"keep" + keep.get(i)};
        }
        return rolls;
    }


//    public static ArrayList<String> keepActions(String boardState){
//        HashSet<String> resourcesKeepCombos = new HashSet<>();
//        ArrayList<String> keepActions = new ArrayList<>();
//        validKeepActions("",getTurn().substring(3),resourcesKeepCombos);
//        for(String combo: resourcesKeepCombos){
//            keepActions.add("keep"+combo);
//        }
//        return keepActions;
//    }

//    public static void validKeepActions(String current, String resources, HashSet<String> h){
//        if(resources.length()==0){
//            h.add(current);
//            return;
//        }
//        validKeepActions(current + resources.charAt(0),resources.substring(1),h);
//        validKeepActions(current,resources.substring(1),h);
//    }



    //* If the current phase is the Build phase, the sequences should be all
    //     * non-redundant sequences of trade, swap and build actions that the
    //     * player can take.

    //        CONSIDER ALL DIFFERENT ORDERS eg of builds
    //        player can build: CASTLE, ROAD, SETTLEMENT, CITY, KNIGHT
    //        player can trade: exchange two Gold for one resource of their choice
    //        player can swap: Knight used once per game to swap a resource of their choice for
    //        hex resource. 2 desert knights can swap anything for anything (even gold)
    //        empty sequence also valid
    //     *
    //     * In this context, an action sequence is considered non-redundant if
    //     * 1. All resources gained through trade and swap actions are totally used.
    //     *    i.e. the turn finishes with 0 of that resource.
    //     * 2. A trade action occurs at most once during the action sequence.
    //     * 3. Gained resources through the trade and swap actions are not later
    //     *    traded/swapped away.
    //     * 4. The empty sequence is always non-redundant (i.e. the player takes no
    //     *    action).
    //     *
    //     * Note, there are other sources of redundancy in action sequences besides the
    //     * ones that are listed here. One of the more noteworthy ones is the ordering of
    //     * actions within a sequence whereby two different action sequences may result
    //     * in the same state when applied. While this is not relevant for this task, it
    //     * may prove useful to consider this for your "smart" game AI in task 14.
    //     *
    //     * In the build phase, one of the possible sequences is always to end
    //     * the player's turn without taking any action, i.e., an empty sequence.
//    public String[][] generateBuildActionSequences() {
//        //build phase
//        LinkedHashMap<Character, Integer> resources = currentPlayer.getResources();
//        ArrayList<ArrayList<String>> actions = new ArrayList<>();
//        for (String build : generateBuildAction()) {
//            ArrayList<String> b = new ArrayList<>(Collections.singleton(build));
//            actions.add(b);
//        }
//        if (canAffordRoad(resources, 2)) {
//            for (String build1 : generateBuildAction()) {
//                for (String build2 : generateBuildAction()) {
//                    if (!Objects.equals(build1, build2)) {
//                        if (build1.startsWith("buildR") & build2.startsWith("buildR")) {
//                            actions.add(new ArrayList<>(Arrays.asList(build1, build2)));
//                            actions.add(new ArrayList<>(Arrays.asList(build2, build1)));
//                        }
//
//                    }
//                }
//            }
//        }
//        if (canAffordRoad(resources, 3)) {
//            for (String build1 : generateBuildAction()) {
//                for (String build2 : generateBuildAction()) {
//                    for (String build3 : generateBuildAction()) {
//                        if (!Objects.equals(build1, build2) & !Objects.equals(build1, build3) & !Objects.equals(build2, build3)) {
//                            if (build1.startsWith("buildR") & build2.startsWith("buildR") & build3.startsWith("buildR")) {
//                                actions.add(new ArrayList<>(Arrays.asList(build1, build2, build3)));
//                                actions.add(new ArrayList<>(Arrays.asList(build1, build3, build2)));
//                                actions.add(new ArrayList<>(Arrays.asList(build2, build1, build3)));
//                                actions.add(new ArrayList<>(Arrays.asList(build2, build3, build1)));
//                                actions.add(new ArrayList<>(Arrays.asList(build3, build1, build2)));
//                                actions.add(new ArrayList<>(Arrays.asList(build3, build2, build1)));
//                            }
//                        }
//                    }
//                }
//            }
//        }
//        if (canAffordRoad(resources, 1) & canAffordKnight(resources, 1)) {
//            for (String build1 : generateBuildAction()) {
//                for (String build2 : generateBuildAction()) {
//                    if (build1.startsWith("buildK") & build2.startsWith("buildR")) {
//                            actions.add(new ArrayList<>(Arrays.asList(build1, build2)));
//                            actions.add(new ArrayList<>(Arrays.asList(build2, build1)));
//                    }
//                }
//            }
//        }
//        if (canAffordRoad(resources, 1) & canAffordSettlement(resources)) {
//            for (String build1 : generateBuildAction()) {
//                for (String build2 : generateBuildAction()) {
//                    if (build1.startsWith("buildS") & build2.startsWith("buildR")) {
//                        actions.add(new ArrayList<>(Arrays.asList(build1, build2)));
//                        actions.add(new ArrayList<>(Arrays.asList(build2, build1)));
//                    }
//                }
//            }
//        }
//
//
//
//
//
//        ArrayList<String> swaps = generateSwapAction();
//        for (String swap : swaps) {
//            GameState g = this;
//            if (CatanDiceExtra.isActionValid(g.toString(),swap)) {
//                g.applyAction(swap);
//                if (g.generateBuildAction() != null) {
//                    for (String build : g.generateBuildAction()) {
//                        ArrayList<String> swapBuild = new ArrayList<>();
//                        swapBuild.add(swap);
//                        swapBuild.add(build);
//                        actions.add(swapBuild);
//                    }
//                }
//            }
//        }
////        actions.addAll(generateBuildAction());
//
////        ArrayList<ArrayList<String>> permuteSwap = permuteSwap();
////        for (ArrayList<String> swaps : permuteSwap) {
////            String[] swapsString = new String[swaps.size()];
////            for (String s : swaps) {
////                swapsString[swaps.indexOf(s)] = s;
////            }
////            if (CatanDiceExtra.isActionSequenceValid(this.toString(), swapsString)) {
////                applyActionSequence(swapsString);
////                if (generateBuildAction() != null) {
////                    for (String build : generateBuildAction()) {
////                        swaps.add(build);
////                        actions.add(swaps);
////                    }
////                }
////            }
////        }
//        String[][] finalActions = new String[generateBuildAction().size()+1 + actions.size()][];
//        for (int i = 0; i < generateBuildAction().size(); i++) {
//            finalActions[i+1] = new String[] {generateBuildAction().get(i)};
//        }
//        finalActions[0] = new String[0];
//
//        for (int i = generateBuildAction().size(); i < actions.size(); i++) {
//            String[] as = actions.get(i-generateBuildAction().size()).toArray(new String[0]);
//            finalActions[i] = as;
//        }
//
//        System.out.println(Arrays.deepToString(finalActions));
//        System.out.println(this.toString());
//        System.out.println(actions);
//        return finalActions;
////        actions.add(new String[0]);
////
////        ArrayList<String> actions = new ArrayList<>(this.generateBuildAction());
////        for (String action : actions) {
////            GameState g = this;
////            g.applyAction(action);
////            GameState game = g;
//
//    }
    public ArrayList<ArrayList<String>> generateBuildActionSequences() {
        ArrayList<ArrayList<String>> finalActionSeqs = new ArrayList<>();
        ArrayList<ArrayList<String>> tempActionSeqs = new ArrayList<>();
        for (String build : generateBuildPhaseActions(new GameState(this.toString()))) {
            ArrayList<String> b = new ArrayList<>(Collections.singleton(build));
            tempActionSeqs.add(b);
        }
        while (tempActionSeqs.size() != 0) {
//            System.out.println("final: " + Integer.toString(finalActionSeqs.size()));
//            System.out.println("temp: " + Integer.toString(tempActionSeqs.size()));
//            System.out.println("length: " + Integer.toString(tempActionSeqs.get(0).size()));
            ArrayList<ArrayList<String>> newTempActionSeqs = new ArrayList<>();
            for (ArrayList<String> actionSeq : tempActionSeqs) {
                if (isActionSeqNotRedundant1(actionSeq) & isActionSeqNotRedundant23(actionSeq)) {
                    finalActionSeqs.add(actionSeq);
                }
                for (String nextAction : generateNextBuildActions(actionSeq)) {
                    ArrayList<String> newActionSeq = new ArrayList<>(actionSeq);
                    newActionSeq.add(nextAction);
//                    System.out.println(newActionSeq);
                    newTempActionSeqs.add(newActionSeq);
                }
            }
//            System.out.println("Pre");
//            System.out.println("Temp: " + tempActionSeqs);
//            System.out.println("NewTemp: " + newTempActionSeqs);
            tempActionSeqs = (ArrayList<ArrayList<String>>) newTempActionSeqs.clone();
//            System.out.println("Temp: " + tempActionSeqs);
        }
        finalActionSeqs.add(new ArrayList<>());
//        System.out.println(finalActionSeqs);
        return finalActionSeqs;
    }

    public ArrayList<String> generateNextBuildActions(ArrayList<String> actionSeq) {
        GameState g = new GameState(this.toString());
        System.out.println(g.toString());
        System.out.println(actionSeq);
        ArrayList<String> actions = new ArrayList<>();
        for (String action : actionSeq) {
                g.applyAction(action);
        }
        System.out.println(g.toString());

        if (actionSeq.size() == 0) {
            actions.addAll( g.generateBuildPhaseActions(g));
        } else {
            ArrayList<String> output = new ArrayList<>();
            for (String action : g.generateBuildPhaseActions(g)) {
                ArrayList<String> newActionSeq = new ArrayList<>(actionSeq);
                newActionSeq.add(action);
                if (isActionSeqNotRedundant23(newActionSeq)) {
                    output.add(action);
                }
            };
            actions.addAll(output);
        }
        return actions;
    }

    public ArrayList<ArrayList<String>> newGenerateBuild(){
        ArrayList<String> initialMoves = generateBuildPhaseActions(new GameState(this.toString()));
        ArrayList<ArrayList<String>> formattedMoves = new ArrayList<>();
        for(String initialMove : initialMoves){
            ArrayList<String> a = new ArrayList<>(List.of(initialMove));
            formattedMoves.add(a);
        }
        return generateBuildRecursion(generateBuildRecursion(formattedMoves));
    }

    public ArrayList<ArrayList<String>> generateBuildRecursion(ArrayList<ArrayList<String>> seqs){
        boolean newMoveSeq = false;
        ArrayList<ArrayList<String>> output = new ArrayList<>();
        for(ArrayList<String> seq :  seqs){
            GameState g = new GameState(this.toString());
            //Can't use applyactionseq as it assumes turn is over
            for(String s : seq){
                g.applyAction(s);
            }
            ArrayList<String> newActions = generateBuildPhaseActions(g);
            //No new actions, add sequence
            if(newActions.size() == 0){
                continue;
            }
            for(String newAction : newActions){
                ArrayList<String> newSeq = new ArrayList<>(seq);
                newSeq.add(newAction);
                output.add(newSeq);
            }
            newMoveSeq = true;
        }
        if(!newMoveSeq){
            return seqs;
        }
        ArrayList<ArrayList<String>> newOutput = new ArrayList<>(seqs);
        newOutput.addAll(generateBuildRecursion(output));
        return newOutput;
    }


    public ArrayList<String> generateBuildPhaseActions(GameState g) {

        ArrayList<String> output = new ArrayList<>(generateBuildAction(g));
        output.addAll(generateSwapAction(g));
        output.addAll(generateTradeAction(g));
        return output;
    }

    public static void main(String[] args) {
        GameState h = new GameState("W63bbbgllWK00K01K03R0003R0004R0104R0307R0408R0711R0712R0812R1116R1217R1621R1622R2127R2228R2733R2834S00S01S07S16XK02K04K05K06K12R0105R0205R0206R0509R0610R0813R0913R0914R1014R1015R1318R1419R1520R2025R2026S02S09S20T10W06RX07A");
//        System.out.println(h.generateNextBuildActions(new ArrayList<>()));
//        System.out.println(h.currentPlayer().getResources());
//        GameState i = new GameState("W63bbbgllWK00K01K03R0003R0004R0104R0307R0408R0711R0712R0812R1116R1217R1621R1622R2127R2228R2733R2834S00S01S07S16XK02K04K05K06K12R0105R0205R0206R0509R0610R0813R0913R0914R1014R1015R1318R1419R1520R2025R2026S02S09S20T10W06RX07A");
        System.out.println(h.generateNextBuildActions(new ArrayList<>(Arrays.asList("buildR1722"))));
//        System.out.println(g.generateBuildPhaseActions());
//        g.applyAction("buildR0004");
//        System.out.println(g.generateBuildPhaseActions());
    }

    public boolean isActionSeqNotRedundant1(ArrayList<String> actionSeq) {
        LinkedHashMap<Character, Integer> cur = currentPlayer.getResources();
        for (String action : actionSeq) {
            cur = updatedResources(cur, action);
            if (action.startsWith("swap")) {
                for (Character key : cur.keySet()) {
                    if (key == action.charAt(5)) {
                        if (cur.get(key) != 0) {
                            return false;
                        }
                    }
                }
            }
            if (action.startsWith("trade")) {
                for (Character key : cur.keySet()) {
                    if (key == action.charAt(action.length()-1) | key == action.charAt(action.length()-2) | key == action.charAt(action.length()-3)) {
                        if (cur.get(key) != 0) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public boolean isActionSeqNotRedundant23(ArrayList<String> actionSeq) {
        LinkedHashMap<Character, Integer> cur = currentPlayer.getResources();
        int n = 0;
        for (String action : actionSeq) {
            cur = updatedResources(cur, action);

            for (String checkAction : actionSeq) {
                if (action.startsWith("trade")) {
                    n += 1;
                    if (n == 2) {
                        return false;
                    }
                }
                if (action.startsWith("swap") | checkAction.startsWith("swap")) {
                    if (action.charAt(5) == checkAction.charAt(4)) {
                        return false;
                    }
                }
                if (action.startsWith("trade") | checkAction.startsWith("swap")) {
                    if (action.charAt(action.length()-1) == checkAction.charAt(4) | action.charAt(action.length()-2) == checkAction.charAt(4) | action.charAt(action.length()-3) == checkAction.charAt(4)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }



//    public ArrayList<ArrayList<String>> permuteSwap() {
//        ArrayList<ArrayList<String>> swapPerms = new ArrayList<>();
//        for (String swap : generateSwapAction()) {
//
//        }
//
//        for (int i = 0; i < generateSwapAction().size(); i++) {
//            for (int j = 0; j < generateSwapAction().size(); j++) {
//                for (int k = 0; k < generateSwapAction().size(); k++) {
//                    for (int l = 0; l < generateSwapAction().size(); l++) {
//                        for (int m = 0; m < generateSwapAction().size(); m++) {
//                            swapPerms.add(new ArrayList<>(Arrays.asList(generateSwapAction().get(i),generateSwapAction().get(j),generateSwapAction().get(k),generateSwapAction().get(l),generateSwapAction().get(m))));
//                        }
//                    }
//                }
//            }
//        }
//        for (ArrayList<String> perm : swapPerms) {
//            perm.removeIf(s -> Objects.equals(s, "x"));
//        }
//        return permuteSwap();
//    }
    public ArrayList<String> generateTradeAction(GameState g) {
        ArrayList<String> actions = new ArrayList<>();
        String[] resTypes = new String[] {"b", "g", "l", "m", "o", "w"};
        LinkedHashMap<Character, Integer> resources = g.currentPlayer.getResources();
        //trade
        ArrayList<String> combs = resourceCombinations(resources);
        if (resources.get('m') == 6) {
            combs.removeIf(comb -> comb.length() > 3);
            for (String comb : combs) {
                if (!Objects.equals(comb, "")) {
                    actions.add("trade" + comb);
                }
            }
        } else if (resources.get('m') >= 4) {
            combs.removeIf(comb -> comb.length() > 2);
            for (String comb : combs) {
                if (!Objects.equals(comb, "")) {
                    actions.add("trade" + comb);
                }
            }
        } else if (resources.get('m') >= 2) {
            combs.removeIf(comb -> comb.length() > 1);
            for (String comb : combs) {
                if (!Objects.equals(comb, "")) {
                    actions.add("trade" + comb);
                }
            }
        }
        return actions;
    }

    public ArrayList<String> generateSwapAction(GameState g) {
        ArrayList<String> actions = new ArrayList<>();
        String[] resTypes = new String[] {"b", "g", "l", "m", "o", "w"};
        Character[] resourceTypes = new Character[]{'b', 'g', 'l', 'm', 'o', 'w'};

        LinkedHashMap<Character, Integer> resources = g.currentPlayer.getResources();

        for(Building knight : g.currentPlayer.getBuildingsOfType(Building.BuildingType.UKNIGHT)){
            if(idToKnightType(knight.getLocation()) == '?'){
                for(Character from : resources.keySet()){
                    if(resources.get(from) > 0){
                        for(Character to : resourceTypes){
                            if(from == to) continue;
                            actions.add(new StringBuilder().append("swap").append(from).append(to).toString());
                        }
                    }
                }
            }else{
                Character to = idToKnightType(knight.getLocation());
                for(Character from : resourceTypes){
                    if(from ==to) continue;
                    actions.add(new StringBuilder().append("swap").append(from).append(to).toString());
                }
            }
        }
//        //swap
//        HashSet<String> swaps = new HashSet<>();
//        ArrayList<Building> knights = g.currentPlayer.getBuildingsOfType(Building.BuildingType.UKNIGHT);
//        for (Building knight : knights) {
//            if (Objects.equals(getKnightType(knight), "wild")) {
//                for (String r : resTypes) {
//                    for (Character key : resources.keySet()) {
//                        if (resources.get(key) > 0) {
//                            if (!key.toString().equals(r)) {
//                                actions.add("swap" + key + r);
//                            }
//                        }
//                    }
//                }
//            } else {
//                for (Character key : resources.keySet()) {
//                    if (resources.get(key) > 0) {
//                        if (!key.toString().equals(getKnightType(knight)))
//                        swaps.add("swap" + key + getKnightType(knight));
//                    }
//                }
//            }
//        }
//        actions.addAll(swaps);
        System.out.println("SWAPS: " + actions);
        return actions;
    }

    public ArrayList<String> generateBuildAction(GameState g) {
        ArrayList<String> actions = new ArrayList<>();
        LinkedHashMap<Character, Integer> resources = g.currentPlayer.getResources();

        for (Character key : resources.keySet()) {
            if (resources.get(key) == 6) {
                for (int i = 0; i < 4; i++) {
                    if (!(g.currentPlayer.hasBuilding(Building.BuildingType.CASTLE, i)) & !(g.waitingPlayer.hasBuilding(Building.BuildingType.CASTLE, i))) {
                        actions.add("buildC" + Integer.toString(i));
                        break;
                    }
                }
            }
        }
        ArrayList<Building> roads = g.currentPlayer.getBuildingsOfType(Building.BuildingType.ROAD);
        HashSet<String> usedNodes = new HashSet<>();
        for (Building road : roads) {
            if (road.getLocation() >= 10) {
                usedNodes.add(Integer.toString(road.getLocation()));
            } else {
                usedNodes.add("0" + Integer.toString(road.getLocation()));
            }
            if (road.getDestination() >= 10) {
                usedNodes.add(Integer.toString(road.getDestination()));
            } else {
                usedNodes.add("0" + Integer.toString(road.getDestination()));
            }
        }
        if (canAffordRoad(resources, 1)) {
            for (String usedNode : usedNodes ) {
                for (HashSet<String> road : allRoads) {
                    if (road.contains(usedNode)) {
                        ArrayList<String> r = new ArrayList<>(road);
                        String[] existsRoad = new String[2];
                        if (Integer.parseInt(r.get(0)) < Integer.parseInt(r.get(1))) {
                            existsRoad[0] = r.get(0);
                            existsRoad[1] = r.get(1);
                        } else {
                            existsRoad[0] = r.get(1);
                            existsRoad[1] = r.get(0);
                        }
                        if (!(g.currentPlayer.hasBuilding(Building.BuildingType.ROAD, Integer.parseInt(existsRoad[0]), Integer.parseInt(existsRoad[1])))) {
                            String buildRoad = "buildR" + existsRoad[0] + existsRoad[1];
                            if (CatanDiceExtra.isActionValid(g.toString(), buildRoad)) {
                                if(!actions.contains(buildRoad)){
                                    actions.add(buildRoad);
                                }
                            }
                        }
                    }
                }
            }
        }
        if (canAffordSettlement(resources)) {
            for (String usedNode : usedNodes) {
                for (int i = 0; i <= 4; i += 2) {
                    if (allNodes.get(i).contains(usedNode)) {
                        String buildS = "buildS" + usedNode;
                        if (CatanDiceExtra.isActionValid(g.toString(), buildS)) {
                            actions.add(buildS);
                        }
                    }
                }
                for (int i = 7; i <= 11; i += 2) {
                    if (allNodes.get(i).contains(usedNode)) {
                        String buildS = "buildS" + usedNode;
                        if (CatanDiceExtra.isActionValid(g.toString(), buildS)) {
                            actions.add(buildS);
                        }
                    }
                }
            }
        }
        if (canAffordCity(resources)) {
            for (String usedNode : usedNodes) {
                if (g.currentPlayer.hasBuilding(Building.BuildingType.SETTLEMENT, Integer.parseInt(usedNode))) {
                    String buildT = "buildT" + usedNode;
                    if (CatanDiceExtra.isActionValid(g.toString(), usedNode)) {
                        actions.add(buildT);
                    }
                }
            }
        }
        if (canAffordKnight(resources, 1)) {
            for (String node : knightNodes) {
                String buildK = "buildK" + node;
                if (CatanDiceExtra.isActionValid(g.toString(), node)) {
                    actions.add(buildK);
                }
            }
        }
        return actions;
    }

    public LinkedHashMap<Character, Integer> updatedResources(LinkedHashMap<Character, Integer> resources, String action) {
        if (action.startsWith("buildR")) {
            int b = resources.get('b');
            resources.remove('b');
            resources.put('b', b-1);
            int l = resources.get('l');
            resources.remove('l');
            resources.put('l', l-1);
        }
        if (action.startsWith("buildS")) {
            char[] resS = new char[] {'b', 'g', 'l', 'w'};
            for (char r : resS) {
                int n = resources.get(r);
                resources.remove(r);
                resources.put(r, n-1);
            }
        }
        if (action.startsWith("buildT")) {
            int o = resources.get('o');
            resources.remove('o');
            resources.put('o', o-3);
            int g = resources.get('g');
            resources.remove('g');
            resources.put('g', g-2);
        }
        if (action.startsWith("buildK")) {
            char[] resK = new char[] {'g', 'o', 'w'};
            for (char r : resK) {
                int n = resources.get(r);
                resources.remove(r);
                resources.put(r, n-1);
            }
        }
        if (action.startsWith("swap")) {
            int lose = resources.get(action.charAt(4));
            resources.remove(action.charAt(4));
            resources.put(action.charAt(4), lose - 1);
            int gain = resources.get(action.charAt(4));
            resources.remove(action.charAt(4));
            resources.put(action.charAt(4), gain + 1);
        }
        if (action.startsWith("trade")) {
            if (action.length() == 6) {
                int lose = resources.get('m');
                resources.remove('m');
                resources.put('m', lose - 2);
                for (int i = 5; i < action.length(); i++) {
                    int gain = resources.get(action.charAt(i));
                    resources.remove(action.charAt(i));
                    resources.put(action.charAt(i), gain +1);
                }
            }

        }
        return resources;
    }

    public String getKnightType(Building knight) {
        int l = knight.getLocation();
        if (l == 0 | l == 6 | l == 13 | l == 19) {
            return "w";
        } else if (l == 1 | l == 7 | l == 12 | l == 18) {
            return "g";
        } else if (l == 2 | l == 3 | l == 16 | l == 17) {
            return "o";
        } else if (l == 4 | l == 11 | l == 14) {
            return "b";
        } else if (l == 5 | l == 8 | l == 15) {
            return "l";
        }
        else {
            return "wild";
        }
    }

    public boolean canAffordRoad(LinkedHashMap<Character, Integer> resources, int n) {
        return resources.get('b') >= n & resources.get('l') >= n;
    }

    public boolean canAffordSettlement(LinkedHashMap<Character, Integer> resources) {
        for (Character key : resources.keySet()) {
            if (key != 'm' & key != 'o') {
                if (resources.get(key) == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean canAffordCity(LinkedHashMap<Character, Integer> resources) {
        return resources.get('o') >= 3 & resources.get('g') >= 2;
    }

    public boolean canAffordKnight(LinkedHashMap<Character, Integer> resources, int n) {
        return resources.get('o') >= n & resources.get('w') >= n & resources.get('g') >= n;
    }

    public boolean canAffordCastle(LinkedHashMap<Character, Integer> resources) {
        for (Character key : resources.keySet()) {
            if (resources.get(key) == 6) {
                return true;
            }
        }
        return false;
    }

//        ArrayList<ArrayList<String>> action = new ArrayList<>();
//        String[][] road;
//        if (currentPlayer == w) {
//            road = getRoads(this.getPlayerWState());
//        }
//        else {
//            road = getRoads(this.getPlayerXState());
//        }
//        action.add(new ArrayList<>());
//        ArrayList <String> allRoads = allRoads(road);
//        HashSet <String> validActions = new HashSet<>();
//        HashSet<String> buildings = new HashSet<>();
//        for (String r: new ArrayList<>(allRoads)){
//            String tempAction = "build" + r;
//            if(!CatanDiceExtra.isActionValid(this.toString(),tempAction)){
//                allRoads.remove(r);
//            }
//            else {
//                validActions.add("build" + r);
//            }
//        }
//        for (String roads: validActions){
//            ArrayList<String> l1 = new ArrayList<>();
//            l1.add(roads);
//            action.add(l1);
//        }
//        for(String s : buildingNodes){
//            String building = "S" + s;
//            if(CatanDiceExtra.isActionValid(this.toString(),"build" + building)){
//                buildings.add("build" + building);
//            }
//        }
//        for(String s : buildings){
//            ArrayList<String> l2 = new ArrayList<>();
//            l2.add(s);
//            action.add(l2);
//        }
//        if (validActions.size() >= 2){
//            long lumber = getTurn().substring(3).chars().filter(ch -> ch == 'l').count();
//            long brick = getTurn().substring(3).chars().filter(ch -> ch == 'b').count();
//            long roadsPossible = Math.min(brick,lumber);
//            if(roadsPossible >= 2) {
//                ArrayList<String> l3 = new ArrayList<>(validActions);
//                action.addAll(possibilities(l3));
//            }
//        }
//        long money = getTurn().substring(3).chars().filter(ch -> ch == 'm').count();
//        if (money>=2) {
//            ArrayList<String> l4 = new ArrayList<>();
//            l4.add("tradeo");
//            String state = CatanDiceExtra.applyAction(this.toString(),"tradeo");
//            for(String s : knightNodes){
//                String s1 = "buildK" + s;
//                if(CatanDiceExtra.isActionValid(state,s1)){
//                    l4.add(s1);
//                    action.add(new ArrayList<>(l4));
//                    l4.remove(s1);
//                }
//            }
//
//        }
//        for(String s1 : swapActions(getTurn().substring(3))){
//            if (CatanDiceExtra.isActionValid(this.toString(),s1)) {
//                String state1 = CatanDiceExtra.applyAction(this.toString(), s1);
//                for (String k :knightNodes) {
//                    ArrayList<String> l6 = new ArrayList<>();
//                    String s3 = "buildK" + k;
//                    l6.add(s1);
//                    if (CatanDiceExtra.isActionValid(state1, s3)) {
//                        String state2 = CatanDiceExtra.applyAction(state1,s3);
//                        l6.add(s3);
//                        action.add(new ArrayList<>(l6));
//                        if(CatanDiceExtra.isActionValid(state2,s1)){
//                            state2 = CatanDiceExtra.applyAction(state2,s1);
//                            for(String j: knightNodes){
//                                s3 = "buildK" + j;
//                                if(CatanDiceExtra.isActionValid(state2,s3)){
//                                    l6.add(s1);
//                                    l6.add(s3);
//                                    action.add(new ArrayList<>(l6));
//                                }
//                            }
//                        }
//                        action.add(new ArrayList<>(l6));
//                    }
//                }
//                for (String t : cityNodes){
//                    String s2 = "buildT" + t;
//                    if(CatanDiceExtra.isActionValid(state1,s2)){
//                        ArrayList<String> l5 = new ArrayList<>();
//                        l5.add(s1);
//                        l5.add(s2);
//                        action.add(l5);
//                    }
//                }
//            }
//        }
//    String[][] actionSequence = new String[action.size()][];
//    int c = 0;
//        for(ArrayList<String> a : action){
//            actionSequence[c] = a.toArray(new String[a.size()]);
//        c++;
//        }

//        ArrayList<String[]> seq = new ArrayList<>();
//        seq.addAll(Arrays.asList(actionSequence));
//        for (int i = 0; i < actionSequence.length-1; i++) {
//            if (actionSequence[i].length != 0) {
//                String[] a = new String[2];
//                a[0] = Arrays.toString(actionSequence[i]).substring(1,11);
//                a[1] = Arrays.toString(actionSequence[i + 1]).substring(1,11);
//                seq.add(a);
//                String[] b = new String[2];
//                b[1] = Arrays.toString(actionSequence[i]).substring(1,11);
//                b[0] = Arrays.toString(actionSequence[i + 1]).substring(1,11);
//                seq.add(b);
//                System.out.println(Arrays.toString(a));
//                System.out.println(a[0]);
//            }
//        }
//        String[][] aSeq = new String[seq.size()][];
//        for (int i = 0; i < seq.size(); i++) {
//            aSeq[i] = seq.get(i);
//        }
//        System.out.println(Arrays.deepToString(aSeq));
//        return aSeq;
//    }

    public static String s = "bglmow";
    public static ArrayList<String> swapActions(String resources) {
        ArrayList <String> swapActions = new ArrayList<>();
        for (char c1 : resources.toCharArray()) {
            for (char c2 : s.toCharArray()) {
                swapActions.add("swap" + c1 + c2);
            }
        }
        return swapActions;
    }

    public static ArrayList<ArrayList<String>> possibilities(ArrayList<String> roads) {
        if (roads.size() == 0) {
            ArrayList <ArrayList <String>> l1 = new ArrayList<>();
            l1.add(new ArrayList<>());
            return l1;
        }
        ArrayList <ArrayList <String>> l2 = new ArrayList<>();
        String val = roads.remove(0);
        ArrayList<ArrayList<String>> l3 = possibilities(roads);
        for (ArrayList<String> l4 : l3) {
            for (int i = 0; i == l4.size(); i++) {
                ArrayList<String> l5 = new ArrayList<>(l4);
                l5.add(i, val);
                l2.add(l5);
            }
        }
        return l2;
    }

    public boolean isSettlementNode(String node) {
        for (int i = 0; i <= 4; i += 2) {
            if (allNodes.get(i).contains(node)) {
                return true;
            }
        }
        for (int i = 7; i <= 11; i += 2) {
            if (allNodes.get(i).contains(node)) {
                return true;
            }
        }
        return false;
    }

    public boolean isCityNode(String node) {
        return Arrays.asList(cityNodes).contains(node);
    }

    public boolean isKnightNode(String node) {
        return Arrays.asList(knightNodes).contains(node);
    }

    // returns array list of all nodes not distance 5 apart from road
    public ArrayList<String> badNodes(String firstRoad) {
        String node1 = firstRoad.substring(0,2);
        String node2 = firstRoad.substring(2,4);
        int i = Math.min(orderedCoastal.indexOf(node1), orderedCoastal.indexOf(node2));
        ArrayList<String> badNodes = new ArrayList<>();
        for (int j = i-4; j < i + 6; j++) {
            if (j % orderedCoastal.size() < 0) {
                badNodes.add(orderedCoastal.get(j % orderedCoastal.size()+orderedCoastal.size()));
            } else {
                badNodes.add(orderedCoastal.get(j % orderedCoastal.size()));
            }
        }
        return badNodes;
    }

    Character idToKnightType(int id){
        Character[] typesOfSquare = new Character[]{
                'w','g','o',
                'o','b','l','w',
                'g','l','?','?','b', 'g',
                'w','b','l','o',
                'o','g','w'
        };
        return typesOfSquare[id];
    }

    String[] borderingRoads(int tile){
        String[][] borderRoads = new String[][]{
                new String[]{"0004", "0408", "0812", "0712", "0307", "0003"},
                new String[]{"0105", "0509", "0913", "0813", "0408", "0104"},
                new String[]{"0206", "0610", "1014", "0914", "0509", "0205"},

                new String[]{"0712", "1217", "1722", "1622", "1116", "0711"},
                new String[]{"0813", "1318", "1823", "1723", "1217", "0812"},
                new String[]{"0914", "1419", "1924", "1824", "1318", "0913"},
                new String[]{"1015", "1520", "2025", "1925", "1419", "1014"},

                new String[]{"1622", "2228", "2833", "2733", "2127", "1621"},
                new String[]{"1723", "2329", "2934", "2834", "2228", "1722"},
                new String[]{"1824", "2430", "3035", "2935", "2329", "1823"},
                new String[]{"1824", "2430", "3035", "2935", "2329", "1823"},
                new String[]{"1925", "2531", "3136", "3036", "2430", "1924"},
                new String[]{"2026", "2632", "3237", "3137", "2531", "2025"},

                new String[]{"2834", "3439", "3943", "3843", "3338", "2833"},
                new String[]{"2935", "3540", "4044", "3944", "3439", "2934"},
                new String[]{"3036", "3641", "4145", "4045", "3540", "3035"},
                new String[]{"3137", "3742", "4246", "4146", "3641", "3136"},

                new String[]{"3944", "4448", "4851", "4751", "4347", "3943"},
                new String[]{"4045", "4549", "4952", "4852", "4448", "4044"},
                new String[]{"4146", "4650", "5053", "4953", "4549", "4145"}
        };
        return borderRoads[tile];
    }
}









