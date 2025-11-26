import java.io.IOException;
import java.util.Scanner;
import java.util.concurrent.CountDownLatch;

public class Simulation {
    String gravityInput;
    Scanner userInput;

    /**
     * Constructor for Simulation class.
     * 
     * @param userInput
     */
    public Simulation(Scanner userInput) {
        this.userInput = userInput;
    }

    /**
     * Takes user input for the planet name or navigation and executes methods based on it.
     * Recurses if user input doesn't match any expected values. 
     * 
     * @param screen
     * @param startLatch
     * @param filePath
     * @param customPath
     * @param navigationPage
     * @throws IOException
     */
    public void selectGravity(GUI screen, CountDownLatch startLatch, String filePath, String customPath, Node navigationPage) throws IOException {
        System.out.println("Please select the gravity preset by entering the planet name");
        System.out.println("or type [-] to go back to the main menu");
        screen.shapeRepo.showExistingPresets();
        gravityInput = userInput.nextLine().trim();

        if(screen.shapeRepo.checkSelectedPreset(gravityInput, screen)) {
            screen.startScreenUpdateTimer();
            startLatch.countDown(); // Decrements count, setting it to 0 -> opening the gate for the second thread to execute
        } else if(pagePrevious(gravityInput)) {
            navigation(screen, startLatch, filePath, customPath, navigationPage); // Goes back to the main menu
            return;
        } else {
            System.out.println("The planet you entered does not exist.");
            selectGravity(screen, startLatch, filePath, customPath, navigationPage);
        }
    }

    /**
     * Main menu. Prompts user to select an option to perform an action. 
     * 
     * @param screen
     * @param startLatch
     * @param filePath
     * @param customPath
     * @param navigationPage
     * @throws IOException
     */
    public void navigation(GUI screen, CountDownLatch startLatch, String filePath, String customPath, Node navigationPage) throws IOException {
        System.out.println("[1] - Select from a list of existing presets");
        System.out.println("[2] - Create a new custom preset");
        System.out.println("[3] - Remove all custom presets from selected file");

        String selection = userInput.nextLine().trim();
        int currentPageNumber = navigationPage.data; // Sets the current page number to the value stored in data of navigationPage (object of a class Node)

        String planetName = null;
        String numberOfShapes = null;
        String gravitationalForce = null;

        if(selection.matches("^[0-9]")) {
            if(Integer.parseInt(selection) == 1) {
                selectGravity(screen, startLatch, filePath, customPath, navigationPage);
            } else if(Integer.parseInt(selection) == 2) {
                createCustomPreset(currentPageNumber, navigationPage, screen, startLatch, customPath, filePath, planetName, numberOfShapes, gravitationalForce);
            } else if(Integer.parseInt(selection) == 3) {
                screen.shapeRepo.clearCSV(customPath);
                System.out.println("All custom presets are successfully cleared!");
                navigation(screen, startLatch, filePath, customPath, navigationPage);
                return;
            } else {
                System.out.println("Please select a value from the given options!");
                navigation(screen, startLatch, filePath, customPath, navigationPage);
            }
        } else {
            System.out.println("You have entered a non-integer!" + "\n" + "Please try again.");
            navigation(screen, startLatch, filePath, customPath, navigationPage);
        }
    }

    // Start of helper methods for navigation method

    /**
     * Helper method that enables the user to create a custom preset. It includes navigation.
     * Navigation enables the user to go back and forward and also to come back to the main menu using a recursive data structure.
     * 
     * @param currentPageNumber
     * @param navigationPage
     * @param screen
     * @param startLatch
     * @param customPath
     * @param filePath
     * @param planetName
     * @param numberOfShapes
     * @param gravitationalForce
     * @throws IOException
     */
    public void createCustomPreset(int currentPageNumber, Node navigationPage, GUI screen, CountDownLatch startLatch, String customPath, String filePath, String planetName, String numberOfShapes, String gravitationalForce) throws IOException {
        System.out.println("Type [+] to go to the next page or [-] to return to the previous page");

        // Page 1 - Planet name
        if(currentPageNumber == 1) {
            planetName = namePlanet();

            if(!isNavigationUsed(planetName)) {
                currentPageNumber = navigationPage.next.data;
                navigationPage = navigationPage.next;
            } else {
                if(pageNext(planetName) && navigationPage.next != null) {
                    planetName = "";
                    createCustomPreset(navigationPage.next.data, navigationPage.next, screen, startLatch, customPath, filePath, planetName, numberOfShapes, gravitationalForce);
                    return;
                } else if(pagePrevious(planetName)) {
                    planetName = "";
                    navigation(screen, startLatch, filePath, customPath, navigationPage);
                    return;
                } else {
                    System.out.println("The page you're trying to go to doesn't exist");
                    createCustomPreset(currentPageNumber, navigationPage, screen, startLatch, customPath, filePath, planetName, numberOfShapes, gravitationalForce);
                    return;
                }
            }
        }
            
        // Page 2 - Number of shapes
        if(currentPageNumber == 2) {
            numberOfShapes = enterNumberOfShapes();

            if(!isNavigationUsed(numberOfShapes)) {
                if(!numberOfShapes.matches("\\d+")) {
                    System.out.println("You have entered a non-integer. Please try again.");
                    createCustomPreset(currentPageNumber, navigationPage, screen, startLatch, customPath, filePath, planetName, numberOfShapes, gravitationalForce);
                    return;
                }
                currentPageNumber = navigationPage.next.data;
                navigationPage = navigationPage.next;
            } else {
                if(pageNext(numberOfShapes) && navigationPage.next != null) {
                    numberOfShapes = "";
                    createCustomPreset(navigationPage.next.data, navigationPage.next, screen, startLatch, customPath, filePath, planetName, numberOfShapes, gravitationalForce);
                    return;
                } else if(pagePrevious(numberOfShapes) && navigationPage.previous != null) {
                    numberOfShapes = "";
                    createCustomPreset(navigationPage.previous.data, navigationPage.previous, screen, startLatch, customPath, filePath, planetName, numberOfShapes, gravitationalForce);
                    return;
                } else {
                    System.out.println("The page you're trying to go to doesn't exist");
                    createCustomPreset(currentPageNumber, navigationPage, screen, startLatch, customPath, filePath, planetName, numberOfShapes, gravitationalForce);
                    return;
                }
            }
        }
            
        // Page 3 - Gravitational force
        if(currentPageNumber == 3) {
            gravitationalForce = enterGravitationalForce();

            if(!isNavigationUsed(gravitationalForce)) {
                if(!gravitationalForce.matches("^\\d*\\.?\\d+$")) {
                    System.out.println("You have entered a non-digit. Please try again.");
                    createCustomPreset(currentPageNumber, navigationPage, screen, startLatch, customPath, filePath, planetName, numberOfShapes, gravitationalForce);
                    return;
                }
                currentPageNumber = navigationPage.next.data;
                navigationPage = navigationPage.next;
            } else {
                if(pageNext(gravitationalForce) && navigationPage.next != null) {
                    gravitationalForce = "";
                    createCustomPreset(navigationPage.next.data, navigationPage.next, screen, startLatch, customPath, filePath, planetName, numberOfShapes, gravitationalForce);
                    return;
                } else if(pagePrevious(gravitationalForce) && navigationPage.previous != null) {
                    gravitationalForce = "";
                    createCustomPreset(navigationPage.previous.data, navigationPage.previous, screen, startLatch, customPath, filePath, planetName, numberOfShapes, gravitationalForce);
                    return;
                } else {
                    System.out.println("The page you're trying to go to doesn't exist");
                    createCustomPreset(currentPageNumber, navigationPage, screen, startLatch, customPath, filePath, planetName, numberOfShapes, gravitationalForce);
                    return;
                }
            }
        }

        // Checks if the planet name user entered already exists
        if(screen.shapeRepo.doesPlanetNameExist(planetName)) {
            System.out.println("This planet name already exists. Please enter a unique name!");
            navigationPage = resetPages(navigationPage);
            navigation(screen, startLatch, filePath, customPath, navigationPage);
            return;
        }

        // Final submission checks if any of the fields required to create a preset is empty or null
        if(planetName != null && numberOfShapes != null && gravitationalForce != null && !planetName.isEmpty() && !numberOfShapes.isEmpty() && !gravitationalForce.isEmpty()) {
            PropertiesEntry entry = new PropertiesEntry(planetName, numberOfShapes, gravitationalForce);
            screen.shapeRepo.addPreset(entry);
            screen.shapeRepo.addToCSV(customPath, entry);
            navigationPage = resetPages(navigationPage);
            selectGravity(screen, startLatch, filePath, customPath, navigationPage);
        } else {
            System.out.println("You missed some values required for creation of a custom preset.\nPlease try again!");
            navigationPage = resetPages(navigationPage);
            navigation(screen, startLatch, filePath, customPath, navigationPage);
        }
    }

    /**
     * Helper method that prompts a user to input a name for the planet.
     * User input is formatted to be capitalised.
     *  
     * @return Name of the planet as a String
     */
    public String namePlanet() {
        System.out.println("Name your new planet or navigate through pages:");
        String planetName = userInput.nextLine().trim();
        planetName = planetName.toLowerCase();
        String planetNameFirstCharacter = planetName.substring(0, 1);
        String planetNameRestOfCharacters = planetName.substring(1);
        planetName = planetNameFirstCharacter.toUpperCase() + planetNameRestOfCharacters;

        return planetName;
    }

    /**
     * Helper method that prompts a user to input a number of shapes.
     *  
     * @return Number of shapes as a String
     */
    public String enterNumberOfShapes() {
        System.out.println("How many shapes would you like to simulate?");
        System.out.println("WARNING! Large number of simulated shapes may cause poor performance!");
        String numberOfShapes = userInput.nextLine().trim();
        
        return numberOfShapes;
    }

    /**
     * Helper method that prompts a user to input a value of gravitational force.
     * 
     * @return Gravitational force value as a String
     */
    public String enterGravitationalForce() {
        System.out.println("How strong would you like the gravitational pull to be?");
        System.out.println("For reference, Earth's g force = 9.81");
        String gravitationalForce = userInput.nextLine().trim();
        
        return gravitationalForce;
    }

    /**
     * Helper method that checks if user input equals to navigation symbols which are "+" or "-".
     * 
     * @param value
     * @return boolean
     */
    public boolean isNavigationUsed(String value) {
        return "+".equals(value) || "-".equals(value);
    }

    /**
     * Helper method that checks if user input equals to next page symbol "+".
     * 
     * @param value
     * @return boolean
     */
    public boolean pageNext(String value) {
        return "+".equals(value);
    }

    /**
     * Helper method that checks if user input equals to previous page symbol "-".
     * 
     * @param value
     * @return boolean
     */
    public boolean pagePrevious(String value) {
        return "-".equals(value);
    }

    /**
     * Helper method that resets the current Node to first.
     * 
     * @param navigationPage
     * @return First Node in the sequence
     */
    public Node resetPages(Node navigationPage) {
        if(navigationPage.previous == null) {
            return navigationPage;
        }

        return resetPages(navigationPage.previous);
    }
    // End of helper methods for navigation method


    /**
     * Launches an infinite loop that updates approximately 60 times a second.
     * Starts simulation of velocity of shapes.
     * 
     * @param screen
     * @param startLatch
     */
    public void simulate(GUI screen, CountDownLatch startLatch) {
        try {
            startLatch.await(); // Waiting until countDown() is called
        } catch (InterruptedException ignored) {
            return;
        }

        while (true) { // Infinite loop
            for (int j = 0; j < screen.shapeRepo.shapes.size(); j++) {
                screen.shapeRepo.shapes.get(j).applyVelocity(screen.screenSize);
            }
            try {
                Thread.sleep(16);
            } catch (InterruptedException ignored) {
                break;
            } // 16ms break result in approximately 60fps
        }
    }
}
