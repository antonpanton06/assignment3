import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


/* Our controller has the switchboard operator role
which turns external input (button clicks and timer ticks)
into single calls on the model.
Thus not containing any domain logic.
 */

public class CarController {
    // The delay (ms) corresponds to 20 updates/second (hz)
    private static final int DELAY = 50;
    private static final double SPINNER_MAX = 100.0;
    private final Timer timer = new Timer(DELAY, new TimerListener());

    private final CarModel model;
    private final CarView view;

    public CarController(CarModel model, CarView view) {
        this.model = model;
        this.view = view;
        connectButtons();
    }

    public void startTimer() {
        this.timer.start();
    }

    /* Fires every DELAY ms and each time it fires it tells
    the model to update itself.
     */

    private class TimerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            model.update();
        }
    }

    private void connectButtons() {
        // Start & stop button
        view.addStartStopListeners(
                e -> model.startAll(),
                e -> model.stopAll());

        /* Division with Spinner max (100) is moved out of CarModel.
        SoC, CarModel shouldn't know about things in CarView
         */

        view.addGasListener(e ->
                model.gas(view.getGasAmount() / SPINNER_MAX));

        view.addBrakeListener(e ->
                model.brake(view.getGasAmount() / SPINNER_MAX));

        view.addTurnListeners(
                e -> model.turnLeft(),
                e -> model.turnRight());

        view.addTurboListeners(
                e -> model.turboOn(),
                e -> model.turboOff());

    }
}
