package comp1140.ass2;

import comp1140.ass2.gui.Game;
import gittest.A;

import java.lang.reflect.Array;
import java.util.*;

public class AI {
    private static ArrayList<Integer> centreNodes;
    private static ArrayList<Integer> middleNodes;

    private GameState g;

    public AI(GameState g) {
        this.g = g;
    }

    private String lastCalculated;
    private HashMap<String, HashMap<Integer, ArrayList<String>>> resourcesBestMove;

    static {
        centreNodes = new ArrayList<>(Arrays.asList(18, 24, 30, 35, 29, 23));
        middleNodes = new ArrayList<>(Arrays.asList(13, 9, 14, 19, 25, 31, 36, 41, 45, 40, 44, 39, 34, 28, 22, 17, 12, 8));
    }

    private String getCurrentPlayers() {
        return g.currentPlayer().toString() + g.waitingPlayer().toString();
    }

    public ArrayList<String> generateActionSeqEV() {
        if (g.isRollPhase()) {
            return new ArrayList<>(List.of("keep"));
//            if (!Objects.equals(lastCalculated, getCurrentPlayers())) {
//                lastCalculated = getCurrentPlayers();
//                resourcesBestMove = new LinkedHashMap<>();
//                for (String resource : allResourceAllocations(6, null)) {
//                    GameState h = new GameState(g.toString());
//                    h.currentPlayer().setResources(h.currentPlayer().stringToResources(resource));
//                    resourcesBestMove.put(resource, bestBuildSeq(h));
//                }
//            }
//
//            HashMap<Integer, ArrayList<String>> c = resourcesBestMove.get(g.currentPlayer().resourcesToString());
//            int max = c.keySet().iterator().next();
//            String[] bestMove = new String[]{"keepbglmow"};
//
//            for (String[] seq : g.generateRollActionSequences()) {
//                double expectedValue = 0;
//                LinkedHashMap<String, Double> resourceChance = rollMoveOutcomes(g.currentPlayer().resourcesToString(), seq[0]);
//                for (String resource : resourceChance.keySet()) {
//                    expectedValue += resourceChance.get(resource) * resourcesBestMove.get(resource).keySet().iterator().next();
//                }
//                if (expectedValue > max) {
//                    bestMove = seq;
//                }
//            }
//
//            return new ArrayList<String>(Arrays.stream(bestMove).toList());
        }
        else if (g.isBuildPhase()) {
            return resourcesBestMove.get(g.currentPlayer().resourcesToString()).values().iterator().next();
        } else {
            return new ArrayList<>(Arrays.stream(g.generateSetUpActionSequences()[0]).toList());
        }
    }

    public LinkedHashMap<String, Double> rollMoveOutcomes(String res, String rollMove) {
        LinkedHashMap<String, Double> output = new LinkedHashMap<>();
        LinkedHashMap<Character, Integer> current = g.currentPlayer().stringToResources(res);
        Integer rerollLength = rollMove.substring(4).length();
        LinkedHashMap<Character, Integer> rerolled = g.currentPlayer().stringToResources(rollMove.substring(4));
        for (Character r : current.keySet()) {
            current.put(r, current.get(r) - rerolled.get(r));
        }
        for (String resources : allResourceAllocations(rerollLength, null)) {
            LinkedHashMap<Character, Integer> newRolled = g.currentPlayer().stringToResources(resources);
            Double probability = 1 / Math.pow(6, rerollLength);
            int remDiceCount = rerollLength;
            for (Integer c : newRolled.values()) {
                probability *= nCr(remDiceCount, c);
                remDiceCount -= c;
            }
            LinkedHashMap<Character, Integer> newCombined = new LinkedHashMap<>();
            for (Character c : newRolled.keySet()) {
                newCombined.put(c, current.get(c) + newRolled.get(c));
            }

            StringBuilder sb = new StringBuilder();
            for(char c : newCombined.keySet()){
                int resourceCount = newCombined.getOrDefault(c, 0);
                if(resourceCount== 0) continue;
                for(int i = 0; i < resourceCount; i++){
                    sb.append(c);
                }
            }
            String newResourceString = sb.toString();

            output.put(newResourceString, probability);
        }
        return output;
    }

    static int nCr(int n, int r)
    {
        if (r > n / 2)
            r = n - r;

        int answer = 1;
        for (int i = 1; i <= r; i++) {
            answer *= (n - r + i);
            answer /= i;
        }

        return answer;
    }

    public ArrayList<String> allResourceAllocations(int n, LinkedHashMap<Character, Integer> keep) {
        ArrayList<String> output = new ArrayList<>();

        for (int b = 0; b <= n; b++) {
            for (int g = 0; g <= n - b; g++) {
                for (int l = 0; l <= n - b - g; l++) {
                    for (int m = 0; m <= n - b - g -l; m++) {
                        for (int o = 0; o <= n - b - g - l - m; o++) {
                            int w = n - b - g - l - m - o;

                            String string = Character.toString('b').repeat(b) +
                                    Character.toString('g').repeat(g) +
                                    Character.toString('l').repeat(l) +
                                    Character.toString('m').repeat(m) +
                                    Character.toString('o').repeat(o) +
                                    Character.toString('w').repeat(w);

                            LinkedHashMap<Character, Integer> resources = this.g.currentPlayer().stringToResources(string);

                            if (keep != null) {
                                boolean valid = true;
                                for (Character r : resources.keySet()) {
                                    if (resources.get(r) < keep.get(r)) {
                                        valid = false;
                                    }
                                }
                                if (valid) {
                                    output.add(string);
                                }
                            } else {
                                output.add(string);
                            }
                        }
                    }
                }
            }
        }

        return output;
    }

    public static void main(String[] args) {
        AI ai = new AI(new GameState("W63bbgllwWK00K01K02K03K04K05R0003R0004R0104R0105R0307R0408R0509R0711R0712R0812R0813R0913R1217R1318S00S01S08S09T07XK07K08K13K14R1116R1621R1622R1722R2127R2228R2329R2733R2833R2834R2934R2935R3338R3439R3843R3943R3944R4347R4751S16S33S34S43W08AX06R"));
        System.out.println(ai.allResourceAllocations(4, null));
    }

    public static ArrayList<String> generateActionSeqSmart(GameState g) {
        if (g.isStartPhase()) {
            return new ArrayList<>(Arrays.stream(g.generateSetUpActionSequences()[0]).toList());
        } else if (g.isRollPhase()) {
            return new ArrayList<>(Collections.singleton("keepbglmow"));
        } else {
            return new ArrayList<>(bestBuildSeq(g).values()).get(0);
        }
    }

    public static HashMap<Integer, ArrayList<String>> bestBuildSeq(GameState g) {
        ArrayList<ArrayList<String>> allActionSeq = g.newGenerateBuild();
        ArrayList<String> bestActionSeq = null;
        int bestVal = Integer.MIN_VALUE;
        int isW = 1;
        if (g.currentPlayer().getName() == 'X') {
            isW = -1;
        }

        for (ArrayList<String> actionSeq : allActionSeq) {
            GameState newG = new GameState(g.toString());
            String[] actionSeqString = actionSeq.toArray(String[]::new);
            newG.applyActionSequence(actionSeqString);
            int curVal = isW * evaluateGameState(newG);
            if (curVal > bestVal) {
                bestVal = curVal;
                bestActionSeq = actionSeq;
            }
        }

        HashMap<Integer, ArrayList<String>> output = new HashMap<>();
        output.put(bestVal, bestActionSeq);
        return output;
    }

    public static int evaluateGameState(GameState g) {
        return evaluatePlayer(g.getW()) - evaluatePlayer(g.getX());
    }

    public static int evaluatePlayer(Player player) {
        int value = 0;
        for (int i = 0; i < 20; i++) {
            if (i == 9 | i == 10) {
                if (player.hasBuilding(Building.BuildingType.KNIGHT, i)) {
                    value += 5;
                }
                if (player.hasBuilding(Building.BuildingType.UKNIGHT, i)) {
                    value += 2;
                }
            }
            if (player.hasBuilding(Building.BuildingType.KNIGHT, i)) {
                value += 3;
            }
            if (player.hasBuilding(Building.BuildingType.UKNIGHT, i)) {
                value += 1;
            }
        }

        for (int i = 0; i < 6; i++) {
            if (player.hasBuilding(Building.BuildingType.ROAD, centreNodes.get(i))) {
                value += 2;
            }
            if (player.hasBuilding(Building.BuildingType.ROAD, middleNodes.get(i))) {
                value += 4;
            }
        }
        value += player.getBuildingsOfType(Building.BuildingType.ROAD).size();

        for (int i = 0; i < 4; i++) {
            if (player.hasBuilding(Building.BuildingType.CASTLE, i)) {
                value += 4;
            }
        }

        for (Building s : player.getBuildingsOfType(Building.BuildingType.SETTLEMENT)) {
            if (centreNodes.contains(s.getLocation())) {
                value += 2;
            } else if (middleNodes.contains(s.getLocation())) {
                value += 3;
            } else {
                value += 4;
            }
        }
        value += player.getBuildingsOfType(Building.BuildingType.CITY).size();
//        player.updateLongestRoad();
//        value += player.getLongestRoad();
        return value;
    }

}
