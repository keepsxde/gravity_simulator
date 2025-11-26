
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ShapeRepository {
    ArrayList<Shape> shapes = new ArrayList<Shape>();
    public ArrayList<PropertiesEntry> entries;

    /**
     * Constructor for ShapeRepository class.
     */
    public ShapeRepository() {
        this.entries = new ArrayList<PropertiesEntry>();
    }

    /**
     * Uses BufferedReader to read and load files from .csv files.
     * Adds them to the ArrayList of objects of PropertiesEntry class.
     * 
     * @param filePath
     * @throws IOException
     */
    public void loadFromCSV(String filePath) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filePath));
        String line;

        while((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            String planetName = parts[0];
            String numberOfShapes = parts[1];
            String gravitationalForce = parts[2];

            PropertiesEntry entry = new PropertiesEntry(planetName, numberOfShapes, gravitationalForce);
            this.entries.add(entry);
        }
        reader.close();
    }

    /**
     * Uses BufferedWriter to save entries to a .csv file.
     * Overwrites all existing entries in that file.
     * 
     * @param filePath
     * @throws IOException
     */
    public void saveToCSV(String filePath) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(filePath));
        for(PropertiesEntry entry : entries) {
            writer.write(entry.toString());
            writer.newLine();
        }
        writer.close();
    }

    /**
     * Uses BufferedWriter to add entries to a .csv file.
     * Retains all existing entries in that file.
     * 
     * @param filePath
     * @param entry
     * @throws IOException
     */
    public void addToCSV(String filePath, PropertiesEntry entry) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true));
        writer.write(entry.toString());
        writer.newLine();
        writer.close();
    }

    /**
     * Clears a .csv file of all data/entries by replacing them with an empty String.
     * Removes them from an ArrayList of objects of PropertiesEntry class.
     * 
     * @param filePath
     * @throws IOException
     */
    public void clearCSV(String filePath) throws IOException {
        // Remove from PropertiesEntry ArrayList
        BufferedReader reader = new BufferedReader(new FileReader(filePath));
        String line;

        while((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            String planetName = parts[0];

            for(int i = 0; i < entries.size(); i++) {
                if(entries.get(i).planetName.equals(planetName)) {
                    entries.remove(i);
                    i--;
                }
            }
        }
        reader.close();
        
        // Clear the .csv file
        BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, false));
        writer.write("");
        writer.close();
    }

    /**
     * Displays all entries from an ArrayList of objects of PropertiesEntry class.
     */
    public void showExistingPresets() {
        if(entries == null || entries.isEmpty()) {
            System.out.println("Error! There are no entries in your file.");
        }

        for(PropertiesEntry entry : entries) {
            System.out.println("Planet name: " + entry.planetName + ", Number of shapes: " + entry.numberOfShapes + ", Gravitational force: " + entry.gravitationalForce);
        }
    }

    /**
     * Adds an entry into an ArrayList of objects of PropertiesEntry class.
     * 
     * @param entry
     */
    public void addPreset(PropertiesEntry entry) {
        this.entries.add(entry);
    }

    /**
     * Helper method that creates shapes.
     * 
     * @param shapeRepo
     * @param numberOfShapes
     * @param gForce
     * @param screen
     */
    public void createShapes(ShapeRepository shapeRepo, int numberOfShapes, double gForce, GUI screen) {
        for (int i = 0; i < numberOfShapes; i++) {
            shapeRepo.shapes.add(new Shape(50, 0, 0, gForce, 5, 0.5));
        }

        for (Shape shape : shapeRepo.shapes) {
            if(shape.diameter > screen.screenSize / 4) {
                shape.diameter = screen.screenSize / 4;
            } else if(shape.diameter <= 0) {
                shape.diameter = 10;
            }
            
            shape.randomisePosition(screen.screenSize);
            shape.horizontalVelocity = ((Math.random() * (3 - (-3)) + (-3)));
        }
    }

    /**
     * Checks user input against existing planet names. Calls createShapes() method if a match is found.
     * 
     * @param gravityPreset
     * @param screen
     * @return boolean
     */
    public boolean checkSelectedPreset(String gravityPreset, GUI screen) {
        String userInputPlanetName = gravityPreset.toLowerCase();
        
        for(PropertiesEntry entry : entries) {
            String existingNameLowerCase = entry.planetName.toLowerCase();

            if(existingNameLowerCase.equals(userInputPlanetName)) {
                createShapes(screen.shapeRepo, Integer.parseInt(entry.numberOfShapes), Double.parseDouble(entry.gravitationalForce), screen);
                System.out.println("Simulating gravity on " + entry.planetName + ".");
                return true;
            }
        }
        return false;
    }

    /**
     * Checks whether a user entered planet name already exists.
     * 
     * @param userEnteredPlanetName
     * @return
     */
    public boolean doesPlanetNameExist(String userEnteredPlanetName) {
        for(PropertiesEntry entry : entries) {
            if(userEnteredPlanetName.equals(entry.planetName)) {
                return true;
            }
        }
        return false;
    }
}
