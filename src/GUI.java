
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.Ellipse2D; 

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

public class GUI extends javax.swing.JFrame {
    JFrame frame;
    JPanel panel;
    Timer screenUpdateTimer;
    ShapeRepository shapeRepo;

    int screenUpdateDelay = 1; // Pre-defined delay for the screen update in milliseconds

    int screenSize = 400; // Screen size in pixels that goes in all 4 directions (total screen size = 800x800)

    /**
     * Constructor for GUI class.
     */
    public GUI() {
        frame = new JFrame();
        shapeRepo = new ShapeRepository();

        // Initialising new JPanel responsible for visuals on GUI
        panel = new JPanel() {

            /** Creating objects of classes Graphics and Graphics2D to enable JPanel to draw a shape.
            @param Graphics
            */
            @Override
            protected void paintComponent(Graphics graphics) {
                super.paintComponent(graphics);  // Clears the background before drawing
                Graphics2D graphics2d = (Graphics2D) graphics;

                // Drawing shapes from the ArrayList shapeRepo
                for (int i = 0; i < shapeRepo.shapes.size(); i++) {
                    drawShape(graphics2d, shapeRepo.shapes.get(i).posX, shapeRepo.shapes.get(i).posY, shapeRepo.shapes.get(i).diameter);
                }
            }

            /**
             * Method that creates the visible shape and draws it.
             * 
             * @param graphics
             * @param posX
             * @param posY
             * @param diameter
             */
            public void drawShape(Graphics2D graphics2d, double posX, double posY, int diameter) {
                graphics2d.setColor(Color.WHITE);
                posX = posX - (diameter / 2);
                posY = posY - (diameter / 2);
                Ellipse2D.Double circle = new Ellipse2D.Double(posX, posY, diameter, diameter);
                graphics2d.fill(circle);
            }
        };

        // Panel settings (for the background and size of the window)
        panel.setBorder(BorderFactory.createEmptyBorder(screenSize, screenSize, screenSize, screenSize));
        panel.setLayout(new GridLayout());
        panel.setBackground(Color.BLACK);

        // Frame settings
        frame.add(panel, BorderLayout.CENTER); // Adds created panel onto the frame taking all the remaining space
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Exits the program on close of the graphics window
        frame.setTitle("Gravity Simulation");
        frame.pack(); // Applies the selected size to fit all UI elements
        frame.setVisible(true);
    }

    /**
     * Launches an infinite screen update sequence using an object of Timer class.
     */
    public void startScreenUpdateTimer() {
        ActionListener action = new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                frame.repaint();
                for (Shape shape : shapeRepo.shapes) {
                    shape.collide(shapeRepo.shapes, screenSize);
                }
            }
        };

        screenUpdateTimer = new Timer(screenUpdateDelay, action);
        screenUpdateTimer.setInitialDelay(0); // Initial delay 0 results in immediate start of operation
        screenUpdateTimer.start();
    }
}
