import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

// VIEW: only shows the model and exposes the buttons.
// No car logic here, the controller decides what a click does.
// Observer listens to CarModel and repaints when the model changes.

public class CarView extends JFrame implements ModelListener {
    public static final int X = 800;
    public static final int Y = 800;

    private final DrawPanel drawPanel;

    private final JPanel controlPanel = new JPanel();

    private final JPanel gasPanel = new JPanel();
    private JSpinner gasSpinner;
    private final JLabel gasLabel = new JLabel("Amount of gas");

    private final JButton gasButton = new JButton("Gas");
    private final JButton brakeButton = new JButton("Brake");
    private final JButton leftButton = new JButton("← Turn left ←");
    private final JButton rightButton = new JButton("→ Turn right →");
    private final JButton turboOnButton = new JButton("Turbo on");
    private final JButton turboOffButton = new JButton("Turbo off");

    private final JButton startButton = new JButton("Start all cars");
    private final JButton stopButton = new JButton("Stop all cars");
    private final JButton addCarButton = new JButton("Add car");
    private final JButton removeCarButton = new JButton("Remove car");


    public CarView(String title, CarModel model) {
        // DrawPanel reads car positions straight from the model
        drawPanel = new DrawPanel(X, Y - 240, model);
        // Subscribe to the model (Observer pattern)
        model.addListener(this);
        initComponents(title);
    }

    // Sets everything in place and fits everything
    private void initComponents(String title) {
        this.setTitle(title);
        this.setPreferredSize(new Dimension(X,Y));
        this.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));

        this.add(drawPanel);

        SpinnerModel spinnerModel =
                new SpinnerNumberModel(50, //initial value
                        0, //min
                        100, //max
                        1);//step
        gasSpinner = new JSpinner(spinnerModel);

        gasPanel.setLayout(new BorderLayout());
        gasPanel.add(gasLabel, BorderLayout.PAGE_START);
        gasPanel.add(gasSpinner, BorderLayout.PAGE_END);

        this.add(gasPanel);

        controlPanel.setLayout(new GridLayout(2,4));

        controlPanel.add(gasButton, 0);
        controlPanel.add(turboOnButton, 1);
        controlPanel.add(brakeButton, 2);
        controlPanel.add(turboOffButton, 3);
        controlPanel.add(leftButton, 4);
        controlPanel.add(rightButton, 5);
        controlPanel.add(addCarButton, 6);
        controlPanel.add(removeCarButton, 7);
        controlPanel.setPreferredSize(new Dimension((X/2)+4, 200));
        this.add(controlPanel);
        controlPanel.setBackground(Color.CYAN);


        startButton.setBackground(Color.blue);
        startButton.setForeground(Color.green);
        startButton.setPreferredSize(new Dimension(X/5-15,200));
        this.add(startButton);

        stopButton.setBackground(Color.red);
        stopButton.setForeground(Color.black);
        stopButton.setPreferredSize(new Dimension(X/5-15,200));
        this.add(stopButton);

        // Make the panel layout more compact
        this.pack();

        // Get the screen resolution
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        // Center the frame
        this.setLocation(dim.width/2-this.getSize().width/2, dim.height/2-this.getSize().height/2);
        // Make the frame visible
        this.setVisible(true);
        // Make sure the frame exits when "x" is pressed
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // --- Called by the controller to hook up actions to the buttons ---

    public void addStartStopListeners(ActionListener start, ActionListener stop) {
        startButton.addActionListener(start);
        stopButton.addActionListener(stop);
    }

    public void addGasListener(ActionListener l) {
        gasButton.addActionListener(l);
    }

    public void addBrakeListener(ActionListener l) {
        brakeButton.addActionListener(l);
    }

    public void addTurnListeners(ActionListener left, ActionListener right) {
        leftButton.addActionListener(left);
        rightButton.addActionListener(right);
    }

    public void addTurboListeners(ActionListener on, ActionListener off) {
        turboOnButton.addActionListener(on);
        turboOffButton.addActionListener(off);
    }

    public void addRemoveListeners(ActionListener add, ActionListener remove) {
        addCarButton.addActionListener(add);
        removeCarButton.addActionListener(remove);
    }

    // Current spinner value (0-100). The controller scales it.
    public int getGasAmount() {
        return (int) gasSpinner.getValue();
    }

    // Model changed -> redraw the cars
    @Override
    public void onModelUpdated() {
        drawPanel.repaint();
    }
}
