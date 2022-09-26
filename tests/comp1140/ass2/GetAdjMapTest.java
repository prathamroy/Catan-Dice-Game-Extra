package comp1140.ass2;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static comp1140.ass2.Player.getAdjMap;
import static comp1140.ass2.Player.adjMapToString;

public class GetAdjMapTest {
    private void testGetAdjMap(ArrayList<Building> roads, String expected) {
        String actual = adjMapToString(getAdjMap(roads));
        Assertions.assertEquals(expected, actual);
    }

    public static final Building[] roads = {
        new Building(Building.BuildingType.ROAD, 0, 4),
        new Building(Building.BuildingType.ROAD, 1, 4),
        new Building(Building.BuildingType.ROAD, 4, 8),
        new Building(Building.BuildingType.ROAD, 8, 13),
        new Building(Building.BuildingType.ROAD, 13, 9),
        new Building(Building.BuildingType.ROAD, 14, 19),
        new Building(Building.BuildingType.ROAD, 19, 24),
        new Building(Building.BuildingType.ROAD, 18, 24),
        new Building(Building.BuildingType.ROAD, 18, 23),
        new Building(Building.BuildingType.ROAD, 23, 29),
        new Building(Building.BuildingType.ROAD, 22, 28),
        new Building(Building.BuildingType.ROAD, 28, 33),
        new Building(Building.BuildingType.ROAD, 24, 30),
        new Building(Building.BuildingType.ROAD, 30, 35),
        new Building(Building.BuildingType.ROAD, 23, 29),
        new Building(Building.BuildingType.ROAD, 29, 35),
        new Building(Building.BuildingType.ROAD, 29, 35),
    };

    public static final ArrayList<ArrayList<Building>> roadLists = new ArrayList<>(Arrays.asList(
        new ArrayList<>(Arrays.asList(roads[0])), //singular road
        new ArrayList<>(Arrays.asList(roads[1])), //singular road
        new ArrayList<>(Arrays.asList(roads[0], roads[0])), //two same roads
        new ArrayList<>(Arrays.asList(roads[0], roads[1])), //two adjacent roads
        new ArrayList<>(Arrays.asList(roads[1], roads[0])), //two adjacent roads reverse order
        new ArrayList<>(Arrays.asList(roads[0], roads[3])), //disjoint roads
        new ArrayList<>(Arrays.asList(roads[5], roads[1])), //disjoint roads
        new ArrayList<>(Arrays.asList(roads[15], roads[16])), //two same roads with different index
        new ArrayList<>(Arrays.asList(roads[0], roads[1], roads[2])), //three connected roads
        new ArrayList<>(Arrays.asList(roads[6], roads[8], roads[10])), //three disjoint roads
        new ArrayList<>(Arrays.asList(roads[12], roads[13], roads[14])), //two connected, one disjoint road
        new ArrayList<>(Arrays.asList(roads[0], roads[1],roads[2], roads[3])), //four connected roads
        new ArrayList<>(Arrays.asList(roads[7], roads[8], roads[12], roads[13], roads[14], roads[15])), //full cycle
        new ArrayList<>(Arrays.asList(roads[0], roads[1], roads[2], roads[3], roads[4], roads[5])), //one disjoint road
        new ArrayList<>(Arrays.asList(roads[0], roads[0], roads[15], roads[16])), //two pairs of same roads
        new ArrayList<>(Arrays.asList(roads[9], roads[10], roads[11], roads[15])) //two pairs of connected roads, disjoint
    ));


    public static final ArrayList<String> roadListStrings = new ArrayList<>(Arrays.asList(
        "A0004A0400",
        "A0104A0401",
        "A0004A0400",
        "A0004A040001A0104",
        "A0104A040100A0004",
        "A0004A0400A0813A1308",
        "A1419A1914A0104A0401",
        "A2935A3529",
        "A0004A04000108A0104A0804",
        "A1924A2419A1823A2318A2228A2822",
        "A2430A302435A3530A2329A2923",
        "A0004A04000108A0104A080413A1308",
        "A182423A241830A231829A302435A353029A292335",
        "A0004A04000108A0104A080413A130809A0913A1419A1914",
        "A0004A0400A2935A3529",
        "A2329A292335A2228A282233A3328A3529"
    ));

    @Test
    public void test() {
        for (int i = 0; i < roadLists.size(); i++) {
            testGetAdjMap(
                roadLists.get(i),
                roadListStrings.get(i)
            );
        }
    }
}
