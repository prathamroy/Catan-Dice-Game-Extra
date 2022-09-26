package comp1140.ass2;

import java.util.ArrayList;

public class GameState {
    private Player w;
    private Player x;
    private ArrayList<String> splits;

    private String boardState;

    GameState(){}

    GameState(String boardState){
        boardState = boardState;
        splits = splitBoardState(boardState);
        if(getTurn().charAt(0) == 'W'){
            w = new Player(getPlayerWState(), getTurn());
            x = new Player(getPlayerXState());
        }else{
            w = new Player(getPlayerWState());
            x = new Player(getPlayerXState(), getTurn());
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
        return splits.get(1);
    }
    public String getPlayerXState(){
        return splits.get(2);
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
        if(w.getPoints() >= 10 || x.getPoints() >= 10) return;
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
        return boardState;
    }
}
