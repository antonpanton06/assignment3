import java.awt.*;
import javax.swing.*;

// This panel represents the animated part of the view with the car images.
// TODO I removed the unnecessary methods and classes from previous assignments.
//  Look over it so nothing is wrong.

public class DrawPanel extends JPanel {

        // Initializes the panel and reads the images
        // Constructor: runs once, when CarView does "new DrawPanel(X, Y-240)"
        public DrawPanel(int x, int y) {
            this.setDoubleBuffered(true);
            this.setPreferredSize(new Dimension(x, y));
            this.setBackground(Color.blue);
        }
}
