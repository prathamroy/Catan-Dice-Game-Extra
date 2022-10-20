package comp1140.ass2;

import gittest.A;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class AI {
    private static ArrayList<Integer> centreNodes;
    private static ArrayList<Integer> middleNodes;

    static {
        centreNodes = new ArrayList<>(Arrays.asList(18, 24, 30, 35, 29, 23));
        middleNodes = new ArrayList<>(Arrays.asList(13, 9, 14, 19, 25, 31, 36, 41, 45, 40, 44, 39, 34, 28, 22, 17, 12, 8));
    }

//    public static String[] generateActionSeqSmart(GameState g) {
//        if (g.isStartPhase()) {
//            return g.generateSetUpActionSequences()[0];
//        } else if (g.isRollPhase()) {
//            return new String[]{"keep"};
//        } else {
//            return new ArrayList<>(bestBuildSeq(g).values()).get(0);
//        }
//    }
//
//    public static HashMap<Integer, ArrayList<String>> bestBuildSeq(GameState g) {
//        ArrayList<ArrayList<String>> allActionSeq = g.generateBuildActionSequences();
//        ArrayList<String> bestActionSeq = null;
//        int bestVal = Integer.MIN_VALUE;
//        int isW = 1;
//        if (g.currentPlayer().getName() == 'X') {
//            isW = -1;
//        }
//
//        for (ArrayList<String> actionSeq : allActionSeq) {
//            GameState newG = new GameState(g.toString());
//            newG.applyActionSequence(actionSeq);
//            int curVal = isW * evaluateGameState(newG);
//            if (curVal > bestVal) {
//                bestVal = curVal;
//                bestActionSeq = actionSeq;
//            }
//        }
//
//        HashMap<Integer, String[]> output = new HashMap<>();
//        output.put(bestVal, bestActionSeq);
//        return output;
//    }
//
//    public static int evaluateGameState(GameState g) {
//        return evaluatePlayer(g.getW()) - evaluatePlayer(g.getX());
//    }
//
//    public static int evaluatePlayer(Player player) {
//        int value = 0;
//        for (int i = 0; i < 20; i++) {
//            if (i == 9 | i == 10) {
//                if (player.hasBuilding(Building.BuildingType.KNIGHT, i)) {
//                    value += 5;
//                }
//                if (player.hasBuilding(Building.BuildingType.UKNIGHT, i)) {
//                    value += 2;
//                }
//            }
//            if (player.hasBuilding(Building.BuildingType.KNIGHT, i)) {
//                value += 3;
//            }
//            if (player.hasBuilding(Building.BuildingType.UKNIGHT, i)) {
//                value += 1;
//            }
//        }
//
//        for (int i = 0; i < 6; i++) {
//            if (player.hasBuilding(Building.BuildingType.ROAD, centreNodes.get(i))) {
//                value += 2;
//            }
//            if (player.hasBuilding(Building.BuildingType.ROAD, middleNodes.get(i))) {
//                value += 4;
//            }
//        }
//        value += player.getBuildingsOfType(Building.BuildingType.ROAD).size();
//
//        for (int i = 0; i < 4; i++) {
//            if (player.hasBuilding(Building.BuildingType.CASTLE, i)) {
//                value += 4;
//            }
//        }
//
//        for (Building s : player.getBuildingsOfType(Building.BuildingType.SETTLEMENT)) {
//            if (centreNodes.contains(s.getLocation())) {
//                value += 2;
//            } else if (middleNodes.contains(s.getLocation())) {
//                value += 3;
//            } else {
//                value += 4;
//            }
//        }
//        value += player.getBuildingsOfType(Building.BuildingType.CITY).size();
////        player.updateLongestRoad();
////        value += player.getLongestRoad();
//        return value;
//    }

}
