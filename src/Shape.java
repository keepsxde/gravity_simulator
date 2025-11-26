import java.util.ArrayList;

public class Shape {
    int diameter;
    double posX;
    double posY;
    double gForce;
    double verticalVelocity;
    double horizontalVelocity;
    double acceleration;
    double mass;
    double elasticity;

    /**
     * Constructor for Shape class.
     * 
     * @param diameter
     * @param posX
     * @param posY
     * @param gForce
     * @param mass
     * @param elasticity
     */
    public Shape(int diameter, double posX, double posY, double gForce, double mass, double elasticity) {
        this.diameter = diameter;
        this.posX = posX;
        this.posY = posY;
        this.gForce = gForce;
        this.mass = mass;
        this.elasticity = elasticity;
    }

    /**
     * Assigns a random position for each shape on the screen
     * 
     * @param screenSize
     */
    public void randomisePosition(int screenSize) {
        screenSize *= 2; // screenSize variable stores only half of the length of the screen in each direction
        posX = (Math.random() * screenSize - 50.0);
        posY = (Math.random() * screenSize - 50.0);
    }

    /**
     * Updates position of the shape by adding velocity
     * 
     * @param screenSize
     */
    public void applyVelocity(int screenSize) {
        screenSize *= 2; // screenSize variable stores only half of the length of the screen in each direction
        acceleration = 1.0 / 60.0; // Standard formula for acceleration in physics

        posY += verticalVelocity;
        posX += horizontalVelocity;

        // Accelerate until reaches max (gForce)
        if(verticalVelocity < gForce) {
            verticalVelocity += gForce * acceleration;
        }
            
        // Doesn't let the shape fall through the floor
        if(posY > screenSize - diameter / 2) {
            posY = screenSize - diameter / 2;
            verticalVelocity = -verticalVelocity * elasticity;
        }

        // Doesn't let the shape go beyond the sides of the screen. Bounces it off as per shape's elasticity
        if(posX > screenSize - diameter / 2) {
            horizontalVelocity = -horizontalVelocity * elasticity;
            posX = screenSize - diameter / 2;
        } else if(posX < diameter / 2) {
            horizontalVelocity = -horizontalVelocity * elasticity;
            posX = diameter / 2;
        }
    }

    /**
     * Calculates important physical parameters such as velocity of this and other shape when collision is detected.
     * Applies 2D elastic collision realistic and accurate to the collision in real life.
     * 
     * @param other
     * @param screenSize
     */
    public void collide(ArrayList<Shape> other, int screenSize) {
        screenSize *= 2; // screenSize variable stores only half of the length of the screen in each direction

        for (Shape o : other) {
            if (o != this) {
                // Calculates the coordinates of vertical and horizontal centres of shapes
                double centreX1 = this.posX + this.diameter / 2.0;
                double centreY1 = this.posY + this.diameter / 2.0;
                double centreX2 = o.posX + o.diameter / 2.0;
                double centreY2 = o.posY + o.diameter / 2.0;

                double dx = centreX2 - centreX1; // Horizontal distance between centres of 2 shapes
                double dy = centreY2 - centreY1; // Vertical distance between centres of 2 shapes
                double distance = Math.hypot(dx, dy); // The length of a line (hypotenuse) between 2 shapes
                double minDist = (this.diameter / 2) + (o.diameter / 2); // Calculates the minimum possible distance between 2 shapes before they collide

                // Process collision only if overlapping AND moving towards each other
                boolean overlapping = distance < minDist;
                boolean movingTowards = (this.posY < o.posY && this.verticalVelocity > o.verticalVelocity) || (this.posY > o.posY && this.verticalVelocity < o.verticalVelocity)
                || (this.posX < o.posX && this.horizontalVelocity > o.horizontalVelocity) || (this.posX > o.posX && this.horizontalVelocity < o.horizontalVelocity);

                if (overlapping && movingTowards) {
                    // 2D elastic collision
                    double m1 = this.mass;
                    double m2 = o.mass;
                    double uV1 = this.verticalVelocity;
                    double uV2 = o.verticalVelocity;
                    double uH1 = this.horizontalVelocity;
                    double uH2 = o.horizontalVelocity;

                    // Physics formulae to calculate velocities of shapes after collision
                    double v1 = ((m1 - m2) / (m1 + m2)) * uV1 + ((2.0 * m2) / (m1 + m2)) * uV2;
                    double v2 = ((2.0 * m1) / (m1 + m2)) * uV1 + ((m2 - m1) / (m1 + m2)) * uV2;

                    double h1 = ((m1 - m2) / (m1 + m2)) * uH1 + ((2.0 * m2) / (m1 + m2)) * uH2;
                    double h2 = ((2.0 * m1) / (m1 + m2)) * uH1 + ((m2 - m1) / (m1 + m2)) * uH2;

                    // Reassign currrent velocities to final velocities after collision
                    this.verticalVelocity = v1;
                    o.verticalVelocity = v2;

                    this.horizontalVelocity = h1;
                    o.horizontalVelocity = h2;

                    double overlap = (minDist - distance); // Calculates how deep the shapes overlap

                    // Push each shape along the normals
                    double nx = dx / distance;
                    double ny = dy / distance;

                    // Update final position
                    this.posX -= nx * overlap;
                    this.posY -= ny * overlap;
                    o.posX += nx * overlap;
                    o.posY += ny * overlap;
                }
            }
        }
    }
}
