package comp1140.ass2;

import gittest.A;

import java.util.*;

public class GameState {
    private Player w;
    private Player x;
    private ArrayList<String> splits;

    private Player currentPlayer;
    private Player waitingPlayer;

    private LinkedHashMap<String, LinkedHashSet<String>> adjacencyMap = new LinkedHashMap<>();

    private HashSet<HashSet<String>> allRoads = new HashSet<>();

    private HashSet<HashSet<String>> coastalRoads = new HashSet<>();

    private ArrayList<String> orderedCoastal = new ArrayList<>();

    private int numberOfDice;
    private int rollNumber;

    private int numberOfPlayers = 2;

    private final static GameState gameState = new GameState("W00WXW00X00");

    private boolean hasBuiltInTurn =false;
    Dice d;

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

    public GameState(String boardState){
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

    }

    public static GameState getInstance() {
        return gameState;
    }

    public Player getW() {
        return w;
    }

    public Player getX() {
        return x;
    }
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

    public boolean isRollPhase() {
        return (rollNumber <3);
    }

    public boolean gameIsOver(){
        return (w.getPoints() >= 10 || x.getPoints() >= 10);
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

        if(w.getPoints() >= 10 || x.getPoints() >= 10) return;
        Player p = currentPlayer();
        LinkedHashMap<Character, Integer> pResources= p.getResources();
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
                p.addBuilding(new Building(Building.BuildingType.KNIGHT, mysteryKnight.getLocation()));
                p.getBuildings().remove(mysteryKnight);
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
                    final int wRoad = w.longestRoad();
                    final int xRoad = x.longestRoad();
                    if(wRoad >= 5 && wRoad > xRoad){
                        w.setLongestRoad(true);
                        x.setLongestRoad(false);
                    }else if(xRoad >=5 && xRoad > wRoad){
                        w.setLongestRoad(false);
                        x.setLongestRoad(true);
                    }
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
        return generateTurn() + getPlayerWState() + getPlayerXState() + w.getScore() + x.getScore();
    }

    public void nextTurn(){
        if(currentPlayer.getPoints() >=10 || waitingPlayer.getPoints()>= 10) return;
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


// tests for set up phase
//    public static void main(String[] args) {
//        System.out.println(new GameState().adjacencyMap);
//        System.out.println(new GameState().allRoads);
//        System.out.println(new GameState().coastalRoads);
//        System.out.println(Arrays.deepToString(new GameState().generateSetUpActionSequences("W00WXW00X00")));
//        System.out.println(Arrays.deepToString(new GameState().generateSetUpActionSequences("X00WR0104XW00X00")));
//        System.out.println(Arrays.deepToString(new GameState().generateSetUpActionSequences("X00WR4952XW00X00")));
//        System.out.println(Arrays.deepToString(new GameState().generateSetUpActionSequences("X00WR4650XW00X00")));
//    }

    public static void main(String[] args) {
        System.out.println(Arrays.deepToString(new GameState().generateRollActionSequences("X61glmwwwWR0004R0104R0408S00XJ06R1520W01X00")));
    }

    //  all action sequences for start game
    public String[][] generateSetUpActionSequences(String boardState) {
        //set-up stage
        ArrayList<String> roads = new ArrayList<>();
        for (HashSet<String> road : coastalRoads) {
            ArrayList<String> r = new ArrayList<>(road);
            if (Integer.parseInt(r.get(0)) < Integer.parseInt(r.get(1))) {
                roads.add(r.get(0) + r.get(1));
            } else {
                roads.add(r.get(1) + r.get(0));
            }
        }
        if (boardState.charAt(0) == 'W') {
            String[][] buildRoads = new String[30][];
            for (int i = 0; i < 30; i++) {
                buildRoads[i] = new String[] {"buildR" + roads.get(i)};
            }
            return buildRoads;
        }
        if (boardState.charAt(0) == 'X') {
            ArrayList<String> badNodes = badNodes(boardState.substring(5, 9));
            for (String badNode : badNodes) {
                roads.removeIf(c -> c.substring(0, 2).equals(badNode) | c.substring(2, 4).equals(badNode));
            }
            String[][] buildRoads = new String[19][];
            for (int i = 0; i < 19; i++) {
                buildRoads[i] = new String[] {"buildR" + roads.get(i)};
            }
            return buildRoads;
        }
        return null;
    }

    public String[][] generateRollActionSequences(String boardState) {
        // roll phase
        GameState game = new GameState(boardState);
        ArrayList<String> keep = new ArrayList<>();

        LinkedHashMap<Character, Integer> resources = game.currentPlayer.getResources();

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
        String[][] rolls = new String[keep.size()][];
        for (int i = 0; i < keep.size(); i++) {
            rolls[i] = new String[] {"keep" + keep.get(i)};
        }
        System.out.println(boardState);
        System.out.println(keep);
        System.out.println(keep.size());
        return rolls;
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









