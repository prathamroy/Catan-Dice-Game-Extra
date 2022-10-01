package comp1140.ass2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
public class BuildingTest {
    Building[] buildings = new Building[]{
            new Building(Building.BuildingType.ROAD, 0, 2),
            new Building(Building.BuildingType.CASTLE, 1),
            new Building(Building.BuildingType.UKNIGHT, 5),
            new Building(Building.BuildingType.KNIGHT, 33)
    };
    String[] buildingStrings = new String[]{
            "R0002",
            "C1",
            "J05",
            "K33"
    };
    @Test
    public void toStringTest(){
        for(int i = 0; i < buildings.length; i++){
            assertEquals(buildings[i].toString(), buildingStrings[i]);
        }
    }
}
