import javax.swing.*;
import java.awt.*;

/**
 * This class represents the full view of the MVC pattern of your car simulator.
 * It initializes with being center on the screen and attaching its controller in its state.
 * It communicates with the Controller by calling its methods when an action fires in its components.
 * When a user clicks any button, it will call the matching method of that in Carcontroller.java.
**/ 

public class CarView extends JFrame {
    public static final int X = 800;
    public static final int Y = 800;

    // The controller member
    //Task 4: made these fields private.
    private CarController carC;

    private DrawPanel drawPanel = new DrawPanel(X, Y-240);

    private JPanel controlPanel = new JPanel();

    private JPanel gasPanel = new JPanel();
    private JSpinner gasSpinner;
    private int gasAmount = 50;
    private JLabel gasLabel = new JLabel("Amount of gas");

    private JButton gasButton = new JButton("Gas");
    private JButton brakeButton = new JButton("Brake");
    private JButton leftButton = new JButton("← Turn left ←");
    private JButton rightButton = new JButton("→ Turn right →");
    private JButton turboOnButton = new JButton("Saab Turbo on");
    private JButton turboOffButton = new JButton("Saab Turbo off");

    private JButton startButton = new JButton("Start all cars");
    private JButton stopButton = new JButton("Stop all cars");

    
    private JButton addCarButton = new JButton("Add car");
    private JButton removeCarButton = new JButton("Remove car");

    // Constructor
    public CarView(String framename, CarController cc) {
        this.carC = cc;
        initComponents(framename);
    }

    public DrawPanel getDrawPanel() {
        return drawPanel;
    }

    // Sets everything in place and fits everything
    private void initComponents(String title) {
        this.setTitle(title);
        this.setPreferredSize(new Dimension(X,Y));
        this.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));

        this.add(drawPanel);

        SpinnerModel spinnerModel =
                new SpinnerNumberModel(gasAmount, //initial value
                        0, //min
                        100, //max
                        1);//step
        gasSpinner = new JSpinner(spinnerModel);
        gasSpinner.addChangeListener(e -> {
                gasAmount = (int) ((JSpinner)e.getSource()).getValue();
        });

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
        // Added two more controlpanel to show buttons for task 5.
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

        // This actionListener is for the gas button only
        // Create more for each component as necessary, if u want
        gasButton.addActionListener(e -> {
            carC.gas(gasAmount);
        });
        brakeButton.addActionListener(e -> {
            carC.brake(gasAmount);
        });
        leftButton.addActionListener(e -> {
            carC.turnLeft();
        });
        rightButton.addActionListener(e -> {
            carC.turnRight();
        });
        turboOnButton.addActionListener(e -> {
            carC.turboOn();
        });
        turboOffButton.addActionListener(e -> {
            carC.turboOff();
        });
        stopButton.addActionListener(e -> {
            carC.stopAllCars();
        });
        startButton.addActionListener(e -> {
            carC.startAllCars();
        });
        // Task 5: added fucntionality to add and remove cars for button.
        addCarButton.addActionListener(e -> {
            carC.addCar(drawPanel.getCarRenderer());
        });
        removeCarButton.addActionListener(e -> {
            carC.removeCar();
        });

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
}