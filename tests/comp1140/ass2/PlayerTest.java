package comp1140.ass2;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;


public class PlayerTest {

    String[] playerBoardStates = new String[]{
            "W",
            "WR0104",
            "XC0J09J14K04K08R1327S36S50T12T39",
            "WC1J02J04J19K15R3537T00T27T30T30T45",
            "XC0C2R3446S08S11S47T14",
            "WK08R0246R0434R2948R4151S08T30T50",
            "XJ06R0046S18"
    };

    String[] turns = new String[]{
            "W00",
            "W41bgllo",
            "X52gglmo",
            "W51blmo",
            "X43glll",
            "W33bgooo",
            "X41bglmo"
    };
    int[] lResourceCount = new int[]{
            0,2,1,1,3,0,1
    };

    int[] noRoadLocs = new int[]{
            33,
            5,
            12,
            30,
35,
            13,
            45
    };
    int[] roadLocs = new int[]{
            0,
            4,
            27,
            35,
            46,
            2,
            0
    };

    @Test
    public void hasRoadToPointTest(){
        for(int i = 0; i < playerBoardStates.length; i++){
            Player p = new Player(playerBoardStates[i]);
            assertFalse(p.hasRoadToPoint(noRoadLocs[i]));
            if(i>=1){
                assertTrue(p.hasRoadToPoint(roadLocs[i]));
            }
        }
    }

    @Test
    public void buildingsStringTest(){
        for(String playerState : playerBoardStates){
            Player p = new Player(playerState);
            assertEquals(playerState.substring(1), p.printBuildings(), "Building String not equal");
        }
    }
    @Test
    public void resourcesTest(){
        for(int i = 0; i < playerBoardStates.length; i++)
        {
            Player p = new Player(playerBoardStates[i], turns[i], "X00");
            assertEquals(lResourceCount[i], p.getResources().getOrDefault('l', 0));
        }
    }
}
