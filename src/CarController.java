import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// TODO, look this controller over and see whats missing add buttons down bellow

public class CarController {
    // The delay (ms) corresponds to 20 updates/second (hz)
    private static final int delay = 50;
    // The timer is started with a listener (see below) that executes the statements
    // each step between delays.
    private Timer timer = new Timer(delay, new TimerListener());

    private final CarModel model;
    private final CarView view;

    public CarController(CarModel model, CarView view) {
        this.model = model;
        this.view = view;
    }

    public void startTimer() {
        this.timer.start();
    }

    /* Each step, the TimerListener moves all cars in the list and tells the
     * view to update its images.
     */
    private class TimerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            model.update();
        }
    }

    public void connectButtons() {
        // TODO, connect the buttons to actions here in the controller
    }

}
