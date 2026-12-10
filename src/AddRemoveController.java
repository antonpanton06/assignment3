import javax.swing.*;
import java.awt.*;

public class AddRemoveController {
    private final JPanel panel = new JPanel(new GridLayout(2, 1));

    AddRemoveController(CarModel model) {
        JButton addButton = new JButton("Add car");
        panel.add(addButton);
            JButton removeButton = new JButton("Remove car");
            panel.add(removeButton);

            addButton.addActionListener(e -> model.addCar(CarFactory.createRandomCar()));
            removeButton.addActionListener(e -> model.removeCar());
        }

        JComponent getPanel() { return panel; }
    }
}
