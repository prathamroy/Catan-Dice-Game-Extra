package comp1140.ass2;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class GameStateTest {

    String[] gameStates = new String[]{
      ExampleGames.EMPTY_BOARD_STATE,
            "X00WR0104XW00X00",
            "W33bbglmWJ01J02J05J07J17K00R2234S40S45S45T15XC0J09J14K04K08R1327S36S50T12T39W02RX10A",
            "X52gglmoWC1J02J04J19K15R3537T00T27T30T30T45XC0C1C2C3J18R0531R0745R3042S28T00T12T49W03AX10R",
            "W31glmoWJ07J15K03R0937R1240R4146S16S19S23S30S35XC0C2R3446S08S11S47T14W00RAX10",
            "W33bgoooWK08R0246R0434R2948R4151S08T30T50XC0C1C2J05J09K01K03K04K14R1323R2244S12T34T53W00X10R",
            "X41bglmoWC0C1J12K07K14K19R1011R1752R2333R2337R2740S16S30S40T22T39XJ06R0046S18W07X10",
    };

    ArrayList<String>[] expectedSplits = new ArrayList[]{
        new ArrayList<>(Arrays.asList("W00", "W", "X", "W00", "X00")),
        new ArrayList<>(Arrays.asList("X00", "WR0104", "X", "W00", "X00")),
        new ArrayList<>(Arrays.asList("W33bbglm", "WJ01J02J05J07J17K00R2234S40S45S45T15", "XC0J09J14K04K08R1327S36S50T12T39", "W02R", "X10A")),
        new ArrayList<>(Arrays.asList("X52gglmo", "WC1J02J04J19K15R3537T00T27T30T30T45", "XC0C1C2C3J18R0531R0745R3042S28T00T12T49", "W03A", "X10R")),
        new ArrayList<>(Arrays.asList("W31glmo", "WJ07J15K03R0937R1240R4146S16S19S23S30S35", "XC0C2R3446S08S11S47T14", "W00RA", "X10")),
        new ArrayList<>(Arrays.asList("W33bgooo", "WK08R0246R0434R2948R4151S08T30T50", "XC0C1C2J05J09K01K03K04K14R1323R2244S12T34T53", "W00", "X10R")),
        new ArrayList<>(Arrays.asList("X41bglmo", "WC0C1J12K07K14K19R1011R1752R2333R2337R2740S16S30S40T22T39", "XJ06R0046S18", "W07", "X10")),
    };


    private String errorMessage(String error){
        return "GameStateTest: " + error;
    }

    @Test
    public void currentPlayerTest(){
        for(String boardState : gameStates){
            String error = errorMessage("currentPlayerTest " + boardState);
            GameState g = new GameState(boardState);
            assertEquals(boardState.charAt(0), g.currentPlayer().getName(), error);
        }
    }

    @Test
    public void waitingPlayerTest(){
        for(String boardState : gameStates){
            String error = errorMessage("currentPlayerTest " + boardState);
            GameState g = new GameState(boardState);
            char waitingPlayer = (boardState.charAt(0) == 'W')  ?  'X' : 'W';
            assertEquals(waitingPlayer, g.waitingPlayer().getName(), error);
        }
    }

    @Test
    public void splitTest(){
        for(int i = 0; i < gameStates.length; i++){
            String boardState = gameStates[i];
            String error = errorMessage("splitTest " + boardState);
            GameState g = new GameState(boardState);
            assertEquals(expectedSplits[i], g.splitBoardState(), error);
        }
    }


}
