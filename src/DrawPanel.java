import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import javax.swing.*;

// The animated part of the view: draws every car from the model.
// It stores no car positions itself - it always reads them from the model.

public class DrawPanel extends JPanel {

        private final CarModel model;

        // One image per car model name, loaded once and reused
        private final Map<String, BufferedImage> images = new HashMap<>();

        public DrawPanel(int x, int y, CarModel model) {
            this.model = model;
            this.setDoubleBuffered(true);
            this.setPreferredSize(new Dimension(x, y));
            this.setBackground(Color.blue);
        }

        // Finds the image for a car by its model name, e.g. "pics/Volvo240.jpg"
        private BufferedImage getImage(Car car) {
            return images.computeIfAbsent(car.getModelName(), name -> {
                try {
                    return ImageIO.read(DrawPanel.class.getResourceAsStream("pics/" + name + ".jpg"));
                } catch (IOException | IllegalArgumentException ex) {
                    ex.printStackTrace();
                    return null;
                }
            });
        }

        // Called by Swing on every repaint()
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            for (Car car : model.getCars()) {
                BufferedImage img = getImage(car);
                if (img == null) continue; // no picture for this car
                int x = (int) car.getX();
                // Model y grows upwards, screen y grows downwards -> flip it
                int y = getHeight() - img.getHeight() - (int) car.getY();
                g.drawImage(img, x, y, null);
            }
        }
}
