package comp1140.ass2;

import gittest.A;

import java.util.*;

public class CatanDiceExtra {

    /**
     * Check if the string encoding of a board state is well-formed.
     * Note that this does not mean checking if the state is valid
     * (represents a state that the player could get to in game play),
     * only that the string representation is syntactically well-formed.
     *
     * A description of the board state string will be provided in a
     * later update of the project README.
     *
     * @param boardState: The string representation of the board state.
     * @return true iff the string is a well-formed representation of
     * a board state, false otherwise.
     */
    public static boolean isBoardStateWellFormed(String boardState) {
        ArrayList<String> splits = splitBoardState(boardState);
        System.out.println(splits);
        //Check that boardState has 5 sections
        if(splits.size() != 5) return false;
        //Check Turn
        if(! checkTurn(splits.get(0))) return false;
        //Check Player W BoardState
        if(! checkPlayerBoardState(splits.get(1))) return false;
        //Check Player X BoardState
        if(! checkPlayerBoardState(splits.get(2))) return false;
        //Check Player W comes before Player X
        if(splits.get(1).charAt(0) != 'W' || splits.get(2).charAt(0) != 'X' ) return false;
        //Check Player W Score
        if(! checkScore(splits.get(3))) return false;
        //Check Player X Score
        if(! checkScore(splits.get(4))) return false;
        //Check Player W and Player X both don't have the longest road / army
        if(splits.get(3).contains("R") && splits.get(4).contains("R") || splits.get(3).contains("A") && splits.get(4).contains("A")) return false;
        return true;
    }
    public static boolean checkTurn(String turn){
        if(turn.charAt(0) != 'W' && turn.charAt(0) != 'X') return false;

        int diceNum = Integer.parseInt(turn.charAt(1)+"");
        if(diceNum != 0 && ( diceNum < 3 || diceNum > 6)) return false;

        int rollsDone = Integer.parseInt(turn.charAt(2)+"");
        if(rollsDone <0 || rollsDone > 3 || (rollsDone <1 && diceNum >0)) return false;

        String resources = turn.substring(3);
        if(resources.length() == 0) return true;
        if(resources.length() >6) return false;

        char[] letters = new char[]{'b', 'g', 'l', 'm', 'o', 'w'};
        for(int i = 0; i < resources.length(); i++){
            char letter = resources.charAt(i);
            if(letter != 'b' && letter != 'g' && letter != 'l' && letter != 'm' && letter != 'm' && letter != 'o' && letter != 'w'){
                return false;
            }
        }
        for(int i =0; i < letters.length-1; i++){
            if(!checkAlphaOrder(letters[i], Arrays.copyOfRange(letters,i+1, letters.length-1), resources)) return false;
        }
        return true;
    }
    public static boolean checkPlayerBoardState(String boardState){
        char[] letters = new char[]{'C', 'J', 'K', 'R', 'S', 'T'};
        //Check Alphabetical Order
        if(boardState.charAt(0) != 'W' && boardState.charAt(0) != 'X') return false;
        for(int i =0; i < letters.length-1; i++){
            if(!checkAlphaOrder(letters[i], Arrays.copyOfRange(letters,i+1, letters.length-1), boardState)) return false;
        }
        for(int i = 1; i< boardState.length(); i++){
            char c = boardState.charAt(i);
            if(c == 'C'){
                int castleLoc = Integer.parseInt(boardState.charAt(i+1)+"");
                if(castleLoc < 0 || castleLoc > 3) return false;

                i++;
            }else if(c == 'J' || c == 'K'){
                if(!Character.isDigit(boardState.charAt(i+1)) || !Character.isDigit(boardState.charAt(i+2))) return false;
                int knightLoc = 10* Integer.parseInt(boardState.charAt(i+1)+"") + Integer.parseInt(boardState.charAt(i+2)+"");
                if(knightLoc <0 || knightLoc >19) return false;

            }else if(c == 'R'){
                if(i+4 >= boardState.length() || i +3 >= boardState.length() || i+2 >= boardState.length() || i+1 >= boardState.length()) return false;
                try{
                    int from = 10* Integer.parseInt(String.valueOf(boardState.charAt(i+1))) + Integer.parseInt(String.valueOf(boardState.charAt(i+2)));
                    int destination = 10* Integer.parseInt(String.valueOf(boardState.charAt(i+3))) + Integer.parseInt(String.valueOf(boardState.charAt(i+4)));
                    if(destination <= from) return false;
                    if(from > 53 || destination > 53) return false;
                }catch (NumberFormatException e){
                    return false;
                }
            }else if(c == 'S' || c == 'T'){
                if(!Character.isDigit(boardState.charAt(i+1)) || !Character.isDigit(boardState.charAt(i+2))) return false;
                int loc = 10 * Integer.parseInt(String.valueOf(boardState.charAt(i+1))) + Integer.parseInt(String.valueOf(boardState.charAt(i+2)));
                if(loc < 0 || loc > 53) return false;
            }else if(Character.isLetter(c)){
                return false;
            }
        }
        return true;
    }
    public static boolean checkScore(String score){
        char player = score.charAt(0);
        if(score.length() >= 6) return false;
        if(player != 'W' && player != 'X') return false;
        if(!Character.isDigit(score.charAt(1)) || !Character.isDigit(score.charAt(2))) return false;
        if(10*Integer.parseInt(String.valueOf(score.charAt(1))) + Integer.parseInt(String.valueOf(score.charAt(2))) > 11) return false;
        if(score.length() == 4){
            if(score.charAt(3) != 'R' && score.charAt(3) != 'A') return false;
        }else if(score.length() == 5){
            if(score.charAt(3) != 'R' || score.charAt(4) != 'A') return false;
        }
        return true;
    }
    public static boolean checkAlphaOrder(char c, char[] letters, String boardState){
        if(boardState.indexOf(c) < 0) return true;
        for(char l : letters){
            if(boardState.contains(l+"")){
                if(boardState.indexOf(l) < boardState.indexOf(c)) return false;
            }
        }
        return true;
    }

    public static ArrayList<String> splitBoardState(String boardState){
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
    /**
     * Check if the string encoding of a player action is well-formed.
     * Note that this does not mean checking if the action is valid
     * (represents a player action that the player could get to in game play),
     * only that the string representation is syntactically well-formed.
     *
     * A description of the board state string will be provided in a
     * later update of the project README.
     *
     * @param action: The string representation of the action.
     * @return true iff the string is a well-formed representation of
     * a player action, false otherwise.
     */
    public static boolean isActionWellFormed(String action) {

        char[] letters = new char[]{'b', 'g', 'l', 'm', 'o', 'w'};
        if(action.startsWith("keep")){
            String resources = action.substring(4);
            //Check for invalid resources
            for(char c : resources.toCharArray()){
                if(c != 'b' && c != 'g' &&c != 'l' &&c != 'm' &&c != 'o' &&c != 'w') return false;
            }
            //Check for alpha order
            for(int i =0; i < letters.length-1; i++){
                if(!checkAlphaOrder(letters[i], Arrays.copyOfRange(letters,i+1, letters.length-1), resources)) return false;
            }

        }else if (action.startsWith("build")){
            ArrayList<Integer> settlements = new ArrayList<>();
            String location = action.substring(5);
            //Contains J
            if(action.contains("J")) return false;
            //Check valid building
            if(location.charAt(0) != 'C' && location.charAt(0) != 'J' && location.charAt(0) != 'K' && location.charAt(0) != 'R' && location.charAt(0) != 'S' && location.charAt(0) != 'T') return false;
            char c = location.charAt(0);
            //Is not followed by a number
            for(int i = 1; i <location.length(); i++){
                if(!Character.isDigit(location.charAt(i))) return false;
            }
            //Check road indexes
            if(c == 'R'){
                if(location.length() <5) return false;
                int from = 10* Integer.parseInt(String.valueOf(location.charAt(1))) + Integer.parseInt(String.valueOf(location.charAt(2)));
                int destination = 10* Integer.parseInt(String.valueOf(location.charAt(3))) + Integer.parseInt(String.valueOf(location.charAt(4)));
                if(destination <= from) return false;
                if(from > 53 || destination > 53) return false;
            }else if(c == 'S' || c == 'T'){
                if(location.length() < 3) return false;
                int loc = 10* Integer.parseInt(String.valueOf(location.charAt(1))) + Integer.parseInt(String.valueOf(location.charAt(2)));
                if(loc < 0 || loc > 53) return false;
            }
        }else if(action.startsWith("trade")){
            String resources = action.substring(5);
            if(resources.contains("m")) return false;
            //Check not invalid resource
            for(char c : resources.toCharArray()){
                if(c != 'b' && c != 'g' && c != 'l' && c != 'm' && c != 'o' && c != 'w') return false;
            }
            //Check for alpha order
            for(int i =0; i < resources.length()-1; i++){
                if(resources.charAt(i) > resources.charAt(i+1)) return false;
            }
        }else if(action.startsWith("swap")){
            String resources = action.substring(4);
            if(resources.length() != 2) return false;
            //Check that resources are actually valid
            for(char c : resources.toCharArray()){
                if(c != 'b' && c != 'g' && c != 'l' && c != 'm' && c != 'o' && c != 'w') return false;
            }
            if(resources.charAt(0) == resources.charAt(1)) return false;
        }else{
            return false;
        }
	    return true;
    }

    /**
     * Roll the specified number of *random* dice, and return the
     * rolled resources in string form.
     * The outcomes of dice rolls should be uniformly distributed.
     *
     * @param numOfDice the number of dices to roll
     * @return alphabetically ordered [Resources] with characters
     * 'b', 'l', 'w', 'g', 'o', 'm'.
     */
    public static String rollDice(int numOfDice) {
        Dice d = new Dice(0,  numOfDice);
        return d.rollResources();
    }

    /**
     * Given a valid board state and player action, determine whether the
     * action can be executed.
     * The permitted actions depend on the current game phase:
     *
     * A. Roll Phase (keep action)
     * 1. A keep action is valid if it satisfies the following conditions:
     * - Action follows the correct format : "keep[Resources]", and the
     *   current player has the resources specified.
     * - [Rolls Done] is less than 3
     *
     *
     * B. Build Phase (build, trade, and swap actions)
     *
     * 1. A build action is valid if it satisfies the following conditions:
     * - Action follows the correct format : "build[Structure Identifier]"
     * - The current player has sufficient resources available for building
     *   the structure.
     * - The structure satisfies the build constraints (is connected to the
     *   current players road network).
     * - See details of the cost of buildable structure in README.md.
     *
     * 2. A trade action is valid if it satisfies the following conditions:
     * - Action follows the correct format : "trade[Resources]"
     * - The current player has sufficient resources available to pay for
     *   the trade.
     *
     * 3. A swap action is valid if it satisfies the following conditions:
     * - Action follows the correct format : "swap[Resource Out][Resource In]"
     * - The current player has sufficient resources available to swap out.
     * - The current player has an unused knight (resource joker) on the
     *   board which allows to swap for the desired resource.
     * @param boardState: string representation of the board state.
     * @param action: string representation of the player action.
     * @return true iff the action is executable, false otherwise.
     */
    public static boolean isActionValid(String boardState, String action) {
        // FIXME: Task 7
        //Action isn't well formed
        if(!isActionWellFormed(action)) return false;
        char player = boardState.charAt(0);
        ArrayList<String> splits = splitBoardState(boardState);
        String playerResources = splits.get(0).substring(3);
        String playerState = (player == 'W') ? splits.get(1) : splits.get(2);
        String enemyState = (player == 'W') ? splits.get(2) : splits.get(1);
        boolean isSetup = (splits.get(0).charAt(1) == '0');
        Map<Character, Integer> resourceMap = new HashMap<>();
        for(char c : playerResources.toCharArray()){
            if(resourceMap.containsKey(c)){
                resourceMap.put(c, resourceMap.get(c)+1);
            }else{
                resourceMap.put(c, 1);
            }
        }
        if(action.startsWith("keep")){
            //[Dice Rolled] is not less than 3
            if(Integer.parseInt(String.valueOf(splits.get(0).charAt(2))) >= 3) return false;
            //Get resources in action
            String actionResources = action.substring(4);
            for(char c : actionResources.toCharArray()){
                if(!resourceMap.containsKey(c)) return false;
                if(resourceMap.get(c) <= 0) return false;
                resourceMap.put(c, resourceMap.get(c)-1);
            }
        }else if(action.startsWith("build")){
            String building = action.substring(5);
            if(building.length() <= 2) return false;
            char type = building.charAt(0);
            if(playerState.length() == 1 && type != 'R') return false;
            //Check building hasn't been built by player
            if(playerState.substring(1).contains(building)) return false;
            //Check building hasn't been a built by enemy
            if(enemyState.substring(1).contains(building)) return false;
            ArrayList<Integer> roads = stateToRoads(playerState);
            ArrayList<Integer> enemyRoads = stateToRoads(enemyState);
            int loc =  10 * Integer.parseInt(String.valueOf(building.charAt(1))) + Integer.parseInt(String.valueOf(building.charAt(2)));
            ArrayList<Integer> settlements = new ArrayList<>(Arrays.asList(0, 1, 2, 7, 8, 9, 10, 16,17,18,19,20,33,34,35,36,37,43,44,45,46,51,52,53));
            switch (type){
                case 'C':
                    if(isSetup) return false;
                    if(!roads.contains(loc)) return false;
                    break;
                case 'R':
                    int destination =  10 * Integer.parseInt(String.valueOf(building.charAt(3))) + Integer.parseInt(String.valueOf(building.charAt(4)));
                    //Not a valid road
                    if(destination - loc <= 0 || destination - loc >6) return false;
                    for(int road : enemyRoads){
                        //Roads too close in setup
                        if(isSetup){
                            if(Math.abs(road - loc) < 5 || Math.abs(road - destination) < 5) return false;
                        }

                    }
                    if(!isSetup){
                        //Not enough resources
                        if(resourceMap.getOrDefault('b', 0) < 1 || resourceMap.getOrDefault('l', 0) < 1) return false;
                        //No previous path to location
                        if (!roads.contains(loc) && !roads.contains(destination)) return false;
                        //Doesn't own settlement and not upgradable to city
                        if((settlements.contains(loc)
                                && !playerState.contains("S" + building.charAt(1) + building.charAt(2))
                                && !playerState.contains("T" + + building.charAt(1) + building.charAt(2)) && roads.contains(loc))
                        ) return false;
                        if((settlements.contains(destination)
                                && !playerState.contains("S" + building.charAt(3) + building.charAt(4))
                                && !playerState.contains("T" + + building.charAt(3) + building.charAt(4)) && roads.contains(destination))
                        ) return false;
                    }


                    break;
                case 'S':
                    break;
            }
        }else if(action.startsWith("trade")){
            if(!resourceMap.containsKey('m')) return false;
            String actionResources = action.substring(5);
            int money = resourceMap.get('m');
            if(actionResources.contains("m")) return false;
            if(actionResources.length() > 2 * money) return false;
        }else if(action.startsWith("swap")){
            if(!playerState.contains("J")) return false;
            String swapResources = action.substring(4);
            if(swapResources.length() <= 1) return false;
        }

        return true;
    }
    public static ArrayList<Integer> stateToRoads(String playerState){
        ArrayList<Integer> roads = new ArrayList<>();

        for(int i = 1; i< playerState.length(); i++){
            char c = playerState.charAt(i);
            if(c == 'R'){
                int from = 10* Integer.parseInt(String.valueOf(playerState.charAt(i+1))) + Integer.parseInt(String.valueOf(playerState.charAt(i+2)));
                int destination = 10* Integer.parseInt(String.valueOf(playerState.charAt(i+3))) + Integer.parseInt(String.valueOf(playerState.charAt(i+4)));
                roads.add(from);
                roads.add(destination);
            }
        }
        return roads;
    }

    public static HashMap<String, ArrayList<String>> stateToAdjMap(String playerState){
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
    public static int longestHelper(String cur, ArrayList<ArrayList<String>> edgesUsed, HashMap<String, ArrayList<String>> adjMap) {
        ArrayList<String> adjVertices = new ArrayList<>();
        for (int i = 0; i < adjMap.get(cur).size(); i++) {
            String v = adjMap.get(cur).get(i);
            if (!(edgesUsed.contains(new ArrayList<>(Arrays.asList(cur, v)))) && !(edgesUsed.contains(new ArrayList<>(Arrays.asList(v, cur))))) {
                adjVertices.add(v);
            }
        }
        System.out.println(cur);
        System.out.println(edgesUsed);
        System.out.println(adjVertices);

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

    public static void main(String[] args) {
        int[] output = longestRoad("W41bglloWC1C2J08J15J17K02K02R0315R0929R3338T08T30T42XC0J04K00K01K02K03R1245S07S29T00W10X09RA");
        System.out.println(output[0]);
        System.out.println(output[1]);
    }

    /**
     * Return an integer array containing the length of the longest contiguous
     * road owned by each player.
     * For example : given [Board State] =
     * "W61bgglwwWJ05K01K02R020R01055R0206R0509R0610R0913R1015S02S09S10XK12R2026R2632R3137R3237R3742S37W07RAX01"
     * - Player 'W' has the longest road length of 6
     * - Player 'X' has the longest road length of 4
     * - The method should return {6, 4}
     * @param boardState: string representation of the board state.
     * @return array of contiguous road lengths, one per player.
     */
    public static int[] longestRoad(String boardState) {
        ArrayList<String> splits = splitBoardState(boardState);
        int[] output = new int[2];
        for (int i = 0; i < 2; i++) {
            System.out.println(boardState);
            System.out.println(splits.get(i+1));
            HashMap<String, ArrayList<String>> adjMap = stateToAdjMap(splits.get(i+1));
            int max = 0;
            for (String v : adjMap.keySet()) {
                max = Math.max(max, longestHelper(v, new ArrayList<>(), adjMap));
            }
            output[i] = max;
        }

        return output;
    }

    /**
     * Return an integer array containing the size of the army owned by
     * each player.
     * For example : given [Board State] =
     * "W61bgglwwWJ05K01K02R0105R0205R0206R0509R0610R0913R1015S02S09S10XK12R2026R2632R3137R3237R3742S37W07RAX01"
     * - Player 'W' has an army of size 3
     * - Player 'X' has an army of size 1
     * - The method should return {3, 1}
     * @param boardState: string representation of the board state.
     * @return array of army sizes, one per player.
     */
    public static int[] largestArmy(String boardState) {
        ArrayList<String> splits = splitBoardState(boardState);
        Player w = new Player(splits.get(1));
        Player x = new Player(splits.get(2));

        return new int[]{w.getArmy(), x.getArmy()};
    }

    /**
     * Given a valid board state and player action, this method should return
     * the next new board state that results from executing the action.
     * This method should both handle Start of the Game, Middle of the Game,
     * and Game End.
     *
     * A. Start of the Game
     * For example : given boardState = "W00WXW00X00", action = "buildR0205"
     * - Player 'W' builds a road from index 02 to 05
     * - The next boardState should be "X00WR0205XW00X00"
     * - Consult details of the rules for the Start of the Game in README.md
     *
     * B. Middle of the Game
     * For example : given boardState = "W61bbbgwwWR0205R0509S02XR3237W01X00", action = "keepbbbw"
     * - Player 'W' keeps three brick and one wool, and re-rolls two dice.
     * - The next boardState should be "W62[Next Resources]WR0205R0509S02XR3237W01X00"
     * - [Next Resources] can be any 6 resources that contain 3 bricks, 1 wool
     * - Some examples of [Next Resources] are "bbbbmw", "bbbglw", "bbblow", etc
     *
     * C. Game End
     * For example : given boardState = "X63lmoWK01K02K04K05K06R0105R0205R0206R0408R0509R0610R0812R0813R0913R0914R1014R1015R1318R1419R1520S01S02S08S09T10XJ09K10K11K12K15K16R1824R1924R1925R2025R2026R2430R2531R2632R3035R3036R3136R3137R3237R3641R3742R4145R4146R4246R4549S19S20S37S45T36W06X10RA"
     * - Player 'X' got the score 10 and game ended
     * - No action can be applied at this stage
     * @param boardState: string representation of the board state.
     * @param action: string representation of the player action.
     * @return string representation of the updated board state.
     */
    public static String applyAction(String boardState, String action) {
        // FIXME: Task 9
        return null;
    }

    /**
     * Given valid board state, this method checks if a sequence of player
     * actions is executable.
     * For example : given boardState = "W63bbglowWR0205R0509S02XR3237W01X00", actionSequence = {"buildK02","swapbo","buildR0105"}
     * - Player 'W' has resources available to build a knight at index 02 using 1 ore, 1 wool and 1 grain
     * - Player 'W' has resources available to swap 1 brick for 1 ore, using the knight
     * - Player 'W' has resources available to build a road at index 01 to 05 using 1 brick and 1 lumber
     * @param boardState: string representation of the board state.
     * @param actionSequence: array of strings, each representing one action
     * @return true if the sequence is executable, false otherwise.
     */
    public static boolean isActionSequenceValid(String boardState, String[] actionSequence) {
        // FIXME: Task 10a
        return false;
    }

    /**
     * Given a valid board state and a sequence of player actions, this
     * method returns the new board state after executing the sequence of
     * actions. You can assume that the sequence is executable.
     * For example : given boardState = "W63bbglowWR0205R0509S02XR3237W01X00", actionSequence = "buildK02","swapbo","buildR0105"
     * - The next boardState should be "X61[Next Resources]WK02R0105R0205R0509S02XR3237W01X00"
     * - Player 'W' knight at index 02 is built
     * - Player 'W' swaps a resource and the knight becomes used
     * - Player 'W' built road R0105
     * - Player 'W' turn ends and the current player becomes 'X'
     * - [Next Resources] can be any of 6 resources of player 'X'
     * @param boardState: string representation of the board state
     * @param actionSequence: array of strings, each representing one action
     * @return string representation of the new board state
     */
    public static String applyActionSequence(String boardState, String[] actionSequence) {
        // FIXME: Task 10b
        return null;
    }

    /**
     * Given a valid board state, return all applicable player action sequences.
     * The method should return an array of sequences, where each sequence is
     * an array of action string representations.
     *
     * If the current phase of the game is the Start of Game phase, each of
     * the sequences should contain just one road building action (that is
     * a permitted initial road for the player).
     *
     * If the current phase of the game is the Roll phase, each of the
     * sequences should contain just one action, specifying a possible
     * next roll (i.e., resources to keep).
     *
     * If the current phase is the Build phase, the sequences should be all
     * non-redundant sequences of trade, swap and build actions that the
     * player can take.
     *
     * In this context, an action sequence is considered non-redundant if
     * 1. All resources gained through trade and swap actions are totally used.
     *    i.e. the turn finishes with 0 of that resource.
     * 2. A trade action occurs at most once during the action sequence.
     * 3. Gained resources through the trade and swap actions are not later
     *    traded/swapped away.
     * 4. The empty sequence is always non-redundant (i.e. the player takes no
     *    action).
     *
     * Note, there are other sources of redundancy in action sequences besides the
     * ones that are listed here. One of the more noteworthy ones is the ordering of
     * actions within a sequence whereby two different action sequences may result
     * in the same state when applied. While this is not relevant for this task, it
     * may prove useful to consider this for your "smart" game AI in task 14.
     *
     * In the build phase, one of the possible sequences is always to end
     * the player's turn without taking any action, i.e., an empty sequence.
     *
     * The order of the action sequences in the return array is unspecified,
     * i.e., does not matter. (Of course, the order of actions within each
     * sequence does matter.)
     *
     * @param boardState: string representation of the current board state.
     * @return array of possible action sequences.
     */
    public static String[][] generateAllPossibleActionSequences(String boardState) {
        // FIXME: Task 12
        return null;
    }

    /**
     * Given a valid board state, return a valid action sequence.
     *
     * This method is the interface to your game AI. It is given the current
     * state of the game, and should return the sequence of actions your AI
     * chooses to take.
     *
     * An array of length 0 is interpreted as finishing the current turn
     * without taking any further action.
     *
     * @param boardState: string representation of the board state.
     * @return array of strings representing the actions the AI will take.
     */
    public static String[] generateAction(String boardState) {
        // FIXME: Task 13
        // FIXME: Task 14 Implement a "smart" generateAction()
        return null;
    }
}
