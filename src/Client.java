import java.io.IOException;
import java.util.Scanner;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Client {
    static Scanner userInput = new Scanner(System.in);

    public static void main(String[] args) throws InterruptedException {
        ExecutorService pool = Executors.newFixedThreadPool(2); // Creates a fixed number of threads (thread pool)
        CountDownLatch startLatch = new CountDownLatch(1); // A sync aid that works as a gate stopping the second thread from execution until opened (opens at count 0)
        GUI screen = new GUI();
        Simulation simulation = new Simulation(userInput);
        String filePath = "data/gravityPreset.csv"; // File path for existing non-custom presets (cannot be changed by user)
        Node navigationPage = createNodes(1, 5);

        System.out.println("Please provide a file name where you want to save custom presets");
        System.out.println("do not include the file path nor file extension.");
        System.out.println("Press Enter to automatically assign the file name to a pre-created custom preset storage file.");
        String userInputCustomPath = userInput.nextLine().trim();

        /* Prevents user from entering the main preset file name as a custom preset storage file
        *  Also assigns the path to pre-created custom preset storage file if input is empty
        */
        if(userInputCustomPath.equals("gravityPreset") || userInputCustomPath.equals("")) {
            userInputCustomPath = "customPreset";
        }
        String customPath = "data/" + userInputCustomPath + ".csv";

        // Add preset entries to the CSV (updates on every launch to ensure non-custom presets are always there)
        screen.shapeRepo.addPreset(createPropertiesEntry("Earth", "10", "9.81"));
        screen.shapeRepo.addPreset(createPropertiesEntry("Mars", "10", "3.7"));
        screen.shapeRepo.addPreset(createPropertiesEntry("Jupiter", "10", "24.5"));
        screen.shapeRepo.addPreset(createPropertiesEntry("Sun", "10", "274.68"));
        screen.shapeRepo.addPreset(createPropertiesEntry("Moon", "10", "0.166"));

        // Overwrites any entries in the main CSV with developer-entered presets
        try {
            screen.shapeRepo.saveToCSV(filePath);
        } catch (IOException e) {
            System.out.println("Failed to save to CSV!");;
        }

        // Load custom presets (if any) from the file entered by user
        try {
            screen.shapeRepo.loadFromCSV(customPath);
        } catch (IOException e) {
            System.out.println("Specified file doesn't exist! A new file will be created with that name.");
        }

        // Thread 1 (main menu and navigation)
        pool.submit(() -> {
            System.out.println("Hello user! Would you like to create your own planet \nor use an existing preset?");
            try {
                simulation.navigation(screen, startLatch, filePath, customPath, navigationPage);
            } catch (IOException e) {
                System.out.println("The file with saved presets is missing.");
            }
        });

        // Thread 2 (simulation)
        pool.submit(() -> {
            simulation.simulate(screen, startLatch);
        });
    }

    /**
     * Helper method to create an entry into PropertiesEntry class
     * 
     * @param planetName
     * @param numberOfShapes
     * @param gravitationalForce
     * @return PropertiesEntry
     */
    public static PropertiesEntry createPropertiesEntry(String planetName, String numberOfShapes, String gravitationalForce) {
        return new PropertiesEntry(planetName, numberOfShapes, gravitationalForce);
    }

    /**
     * Method that creates instances of a recursive data structure of class Node
     * 
     * @param startData
     * @param numberOfNodes
     * @return Instances of a recursive data structure of class Node in quantity specified by user
     */
    public static Node createNodes(int startData, int numberOfNodes) {

        if(startData > numberOfNodes) {
            return null;
        }

        Node start = new Node(startData);
        start.next = createNodes(startData + 1, numberOfNodes);

        if(start.next != null) {
            start.next.previous = start;
        }

        return start;
    }

    /**
     * Method that counts the number of linked nodes for debugging purposes
     * 
     * @param start
     * @return Number of existing instances of a class Node as an int
     */
    public static int checkNodes(Node start) {
        if(start == null) {
            return 0;
        }

        return 1 + checkNodes(start.next);
    }
}
