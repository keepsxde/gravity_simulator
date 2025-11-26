public class PropertiesEntry {
    public String planetName;
    public String numberOfShapes;
    public String gravitationalForce;

    /**
     * Constructor for PropertiesEntry class.
     * 
     * @param planetName
     * @param numberOfShapes
     * @param gravitationalForce
     */
    public PropertiesEntry(String planetName, String numberOfShapes, String gravitationalForce) {
        this.planetName = planetName;
        this.numberOfShapes = numberOfShapes;
        this.gravitationalForce = gravitationalForce;
    }
    
    /**
     * Converts the PropertiesEntry object to a CSV-formatted string.
     */
    @Override
    public String toString() {
        return planetName + "," + numberOfShapes + "," + gravitationalForce;
    }
}
