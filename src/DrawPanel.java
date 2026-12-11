import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

// This panel represents the animated part of the view with the car images.

public class DrawPanel extends JPanel implements SimulationObserver {
    private final CarRenderer carRenderer = new CarRenderer();
    private List<Car> cars = new ArrayList<>();

    // Initializes the drawing panel
    public DrawPanel(int x, int y) {
        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(x, y));
        this.setBackground(Color.green);
    }

    public CarRenderer getCarRenderer() {
        return carRenderer;
    }

    // This method is called each time the panel updates/refreshes/repaints itself
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (Car car : cars) {
            carRenderer.drawCar(g, car);
        }
    }

    @Override
    public void update(List<Car> cars) {
        this.cars = cars;
        repaint();
    }
}