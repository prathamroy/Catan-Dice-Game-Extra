package comp1140.ass2;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public class GameState {
    private Player w;
    private Player x;
    private ArrayList<String> splits;

    private Player currentPlayer;
    private Player waitingPlayer;


    GameState(){}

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
}
