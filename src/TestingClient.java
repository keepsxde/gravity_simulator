import static org.junit.Assert.*;
import org.junit.Test;

public class TestingClient {
    @Test
    public void testCreateShape() {
        Shape testShape = new Shape(20, 300.4, 34.96, 10, 30, 8.5);
        int screenSize = 400;
        if(testShape.diameter > screenSize / 4) {
            testShape.diameter = screenSize / 4;
        } else if(testShape.diameter <= 0) {
            testShape.diameter = 10;
        }
        assertEquals(20, testShape.diameter);
        assertEquals(300.4, testShape.posX, 0.01);
        assertEquals(34.96, testShape.posY, 0.01);
        assertEquals(10, testShape.gForce, 0.01);
        assertEquals(30, testShape.mass, 0.01);
        assertEquals(8.5, testShape.elasticity, 0.01);

        testShape = new Shape(300, 0, 0, 0, 0, 1000);
        screenSize = 400;
        if(testShape.diameter > screenSize / 4) {
            testShape.diameter = screenSize / 4;
        } else if(testShape.diameter <= 0) {
            testShape.diameter = 10;
        }
        assertEquals(screenSize / 4, testShape.diameter);
        assertEquals(0, testShape.posX, 0.01);
        assertEquals(0, testShape.posY, 0.01);
        assertEquals(0, testShape.gForce, 0.01);
        assertEquals(0, testShape.mass, 0.01);
        assertEquals(1000, testShape.elasticity, 0.01);

        testShape = new Shape(99, 300, 400, 6, 200, 2093);
        screenSize = 400;
        if(testShape.diameter > screenSize / 4) {
            testShape.diameter = screenSize / 4;
        } else if(testShape.diameter <= 0) {
            testShape.diameter = 10;
        }
        assertEquals(99, testShape.diameter);
        assertEquals(300, testShape.posX, 0.01);
        assertEquals(400, testShape.posY, 0.01);
        assertEquals(6, testShape.gForce, 0.01);
        assertEquals(200, testShape.mass, 0.01);
        assertEquals(2093, testShape.elasticity, 0.01);

        testShape = new Shape(99, 300, 400, 6, 200, 2093);
        screenSize = 400;
        if(testShape.diameter > screenSize / 4) {
            testShape.diameter = screenSize / 4;
        } else if(testShape.diameter <= 0) {
            testShape.diameter = 10;
        }
        assertEquals(99, testShape.diameter);
        assertEquals(300, testShape.posX, 0.01);
        assertEquals(400, testShape.posY, 0.01);
        assertEquals(6, testShape.gForce, 0.01);
        assertEquals(200, testShape.mass, 0.01);
        assertEquals(2093, testShape.elasticity, 0.01);
    }

    @Test
    public void testCreateNodes() {
        int startData = 1;
        int numberOfNodes = 5;
        Node start = new Node(startData);
        Node test = start;
        if(startData > numberOfNodes) {
            start = null;
        }
        assertEquals(test, start);

        startData = 3000;
        numberOfNodes = 3000;
        start = new Node(startData);
        test = start;
        if(startData > numberOfNodes) {
            start = null;
        }
        assertEquals(test, start);
        
        startData = 6;
        numberOfNodes = 5000000;
        start = new Node(startData);
        test = start;
        if(startData > numberOfNodes) {
            start = null;
        }
        assertEquals(test, start);

        startData = 5000001;
        numberOfNodes = 5000000;
        start = new Node(startData);
        test = start;
        if(startData > numberOfNodes) {
            start = null;
        }
        assertEquals(null, start);
    }

    @Test
    public void testCheckSelectedPreset() {
        boolean matches = false;
        String userInputGravityPreset = "Mars";
        String existingNameLowerCase = "Mars";
        userInputGravityPreset = userInputGravityPreset.toLowerCase();
        existingNameLowerCase = existingNameLowerCase.toLowerCase();

        if (existingNameLowerCase.equals(userInputGravityPreset)) {
            matches = true;
        }
        assertEquals(true, matches);

        matches = false;
        userInputGravityPreset = "plAneTx";
        existingNameLowerCase = "PlanetX";
        userInputGravityPreset = userInputGravityPreset.toLowerCase();
        existingNameLowerCase = existingNameLowerCase.toLowerCase();

        if (existingNameLowerCase.equals(userInputGravityPreset)) {
            matches = true;
        }
        assertEquals(true, matches);

        matches = false;
        userInputGravityPreset = "Earrth";
        existingNameLowerCase = "Earth";
        userInputGravityPreset = userInputGravityPreset.toLowerCase();
        existingNameLowerCase = existingNameLowerCase.toLowerCase();

        if (existingNameLowerCase.equals(userInputGravityPreset)) {
            matches = true;
        }
        assertEquals(false, matches);

        matches = false;
        userInputGravityPreset = "Jupiter";
        existingNameLowerCase = "JuPiteR";
        userInputGravityPreset = userInputGravityPreset.toLowerCase();
        existingNameLowerCase = existingNameLowerCase.toLowerCase();

        if (existingNameLowerCase.equals(userInputGravityPreset)) {
            matches = true;
        }
        assertEquals(true, matches);
    }

    @Test
    public void testIsNavigationUsed() {
        String userInput = "+";
        boolean matches = false;
        if("+".equals(userInput) || "-".equals(userInput)) {
            matches = true;
        }
        assertEquals(true, matches);

        userInput = "-";
        matches = false;
        if("+".equals(userInput) || "-".equals(userInput)) {
            matches = true;
        }
        assertEquals(true, matches);

        userInput = "=";
        matches = false;
        if("+".equals(userInput) || "-".equals(userInput)) {
            matches = true;
        }
        assertEquals(false, matches);

        userInput = "Hello World!";
        matches = false;
        if("+".equals(userInput) || "-".equals(userInput)) {
            matches = true;
        }
        assertEquals(false, matches);

        userInput = "+-";
        matches = false;
        if("+".equals(userInput) || "-".equals(userInput)) {
            matches = true;
        }
        assertEquals(false, matches);

        userInput = "2005";
        matches = false;
        if("+".equals(userInput) || "-".equals(userInput)) {
            matches = true;
        }
        assertEquals(false, matches);

        userInput = "";
        matches = false;
        if("+".equals(userInput) || "-".equals(userInput)) {
            matches = true;
        }
        assertEquals(false, matches);
    }

    @Test
    public void namePlanet() {
        String planetName = "Earth";
        planetName = planetName.toLowerCase();
        String planetNameFirstCharacter = planetName.substring(0, 1);
        String planetNameRestOfCharacters = planetName.substring(1);
        planetName = planetNameFirstCharacter.toUpperCase() + planetNameRestOfCharacters;
        assertEquals("Earth", planetName);
        
        planetName = "oblivion";
        planetName = planetName.toLowerCase();
        planetNameFirstCharacter = planetName.substring(0, 1);
        planetNameRestOfCharacters = planetName.substring(1);
        planetName = planetNameFirstCharacter.toUpperCase() + planetNameRestOfCharacters;
        assertEquals("Oblivion", planetName);

        planetName = "niDaVellIr";
        planetName = planetName.toLowerCase();
        planetNameFirstCharacter = planetName.substring(0, 1);
        planetNameRestOfCharacters = planetName.substring(1);
        planetName = planetNameFirstCharacter.toUpperCase() + planetNameRestOfCharacters;
        assertEquals("Nidavellir", planetName);

        planetName = "SATURN";
        planetName = planetName.toLowerCase();
        planetNameFirstCharacter = planetName.substring(0, 1);
        planetNameRestOfCharacters = planetName.substring(1);
        planetName = planetNameFirstCharacter.toUpperCase() + planetNameRestOfCharacters;
        assertEquals("Saturn", planetName);
    }
}
