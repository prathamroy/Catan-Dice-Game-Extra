package comp1140.ass2;

public class Building {
    public enum BuildingType {ROAD, SETTLEMENT, CITY, KNIGHT};
    private BuildingType type;
    private String location;
    private String colour;

    Building(BuildingType type, String location, String colour){
    }

    /**
     *
     * @return the BuildingType of this building.
     */
    public BuildingType getType() {
        return BuildingType.CITY;
    }
}
