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

    public char getSymbol(){
        switch (getType()){
            case CASTLE:
                return 'C';
            case UKNIGHT:
                return 'J';
            case KNIGHT:
                return 'K';
            case ROAD:
                return 'R';
            case SETTLEMENT:
                return 'S';
            default:
                return 'T';
        }

    }

    @Override
    public String toString() {
        String formattedLocation = ((getLocation() >= 10) ? String.valueOf( getLocation() -10): String.valueOf(getLocation()));
        String formattedDestination = ((getDestination() >= 10) ? String.valueOf( getDestination() -10): String.valueOf(getDestination()));

        if(type == BuildingType.ROAD){
            return getSymbol() + getLocation()%10 + formattedLocation + getDestination() %10+ formattedDestination;
        }else if(type == BuildingType.CASTLE){
            return getSymbol() + formattedLocation;
        }else{
            return ""+ getSymbol() + getLocation()%10;
        }
    }

    /**
     *
     * @return the BuildingType of this building.
     */
    public BuildingType getType() {
        return this.type;
    }
}
