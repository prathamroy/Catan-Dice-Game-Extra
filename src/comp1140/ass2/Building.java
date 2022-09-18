package comp1140.ass2;

public class Building {
    public enum BuildingType {CASTLE, ROAD, SETTLEMENT, CITY, KNIGHT, UKNIGHT};
    private BuildingType type;
    private int location;
    private int destination;
    private String colour;

    Building(BuildingType type, int location){
        this.type = type;
        this.location = location;
    }
    Building(BuildingType type, int location, int destination){
        this.type = type;
        this.location = location;
        this.destination = destination;
    }

    public int getLocation() {
        return location;
    }

    public int getDestination() {
        return destination;
    }

    /**
     *
     * @return the BuildingType of this building.
     */
    public BuildingType getType() {
        return this.type;
    }
}
