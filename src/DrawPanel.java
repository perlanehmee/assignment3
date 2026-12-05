import java.awt.*;
import javax.swing.*;

// This panel represents the animated part of the view with the car images.

public class DrawPanel extends JPanel implements SimulationObserver {
    private final CarRenderer carRenderer = new CarRenderer();
    private CarSimulation simulation;


    public void setSimulation(CarSimulation simulation) {
        this.simulation = simulation;
    }

    public CarRenderer getCarRenderer() {
        return carRenderer;
    }

    // Initializes the drawing panel
    public DrawPanel(int x, int y) {
        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(x, y));
        this.setBackground(Color.green);
    }

    // This method is called each time the panel updates/refreshes/repaints itself
    // TODO: Change to suit your needs.
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (simulation != null) {
            for (Car car : simulation.getCars()) {
                carRenderer.drawCar(g, car);
            }
        }
    }

    @Override
    public void update() {
        repaint();
    }
}