import java.util.ArrayList;
import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.awt.Dimension;

public class CarSimulation {
    private final ArrayList<Car> cars = new ArrayList<>();
    private final int delay = 50;
    private Timer timer = new Timer(delay, new TimerListener());
    private final CollisionStopper collisionStopper = new CollisionStopper();
    private final ArrayList<SimulationObserver> observers = new ArrayList<>();
    private int panelWidth;
    private int panelHeight;
    private final Map<Car, Dimension> carDimensions = new HashMap<>();

    public void startTimer() {
        this.timer.start();
    }

    public void setBounds(int width, int height) {
        this.panelWidth = width;
        this.panelHeight = height;
    }

    public void gas(double amount) {
        for (Car car : cars) {
            car.gas(amount);
        }
    }

    public void brake(double amount) {
        for (Car car : cars) {
            car.brake(amount);
        }
    }

    public void turnLeft() {
        for (Car car : cars) {
            car.turnLeft();
        }
    }

    public void turnRight() {
        for (Car car : cars) {
            car.turnRight();
        }
    }

    public void turboOn() {
        for (Car car : cars) {
            if (car instanceof Saab95 saab) {
                saab.setTurboOn();
            }
        }
    }

    public void turboOff() {
        for (Car car : cars) {
            if (car instanceof Saab95 saab) {
                saab.setTurboOff();
            }
        }
    }

    public void stopAllCars() {
        for (Car car : cars) {
            car.stopEngine();
        }
    }

    public void startAllCars() {
        for (Car car : cars) {
            car.startEngine();
        }
    }

    public void addCar(Car car, int width, int height) {
        cars.add(car);
        carDimensions.put(car, new Dimension(width, height));
    }

    public List<Car> getCars() {
        return List.copyOf(cars);
    }

    public void addObserver(SimulationObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers() {
        for (SimulationObserver observer : observers) {
            observer.update();
        }
    }

    private class TimerListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            for (Car car : cars) {
                car.move();

                Dimension size = carDimensions.get(car);

                int maxX = panelWidth - size.width;
                int maxY = panelHeight - size.height;

                collisionStopper.checkCollision(car, maxX, maxY);
            }

            notifyObservers();
        }
    }
}

