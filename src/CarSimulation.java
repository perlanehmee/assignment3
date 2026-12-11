import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.awt.Dimension;

public class CarSimulation {
    private static final int MAX_CARS = 10;
    private final ArrayList<Car> cars = new ArrayList<>();
    private final CollisionStopper collisionStopper = new CollisionStopper();
    private final ArrayList<SimulationObserver> observers = new ArrayList<>();
    private int panelWidth;
    private int panelHeight;
    private final Map<Car, Dimension> carDimensions = new HashMap<>();

        /* used SoC, removed it from TimerListener. Now SimulationTimer.java calls
        this so screen can get redrawn by drawpanel.*/
        public void updateSimulation() {
        for (Car car : cars) {
            car.move();

            Dimension size = carDimensions.get(car);

            int maxX = panelWidth - size.width;
            int maxY = panelHeight - size.height;

            collisionStopper.checkCollision(car, maxX, maxY);
        }
        /*Task 4: it sends the current list of cars to every observer like DrawPanel,
        so they can show the new positions. */
        notifyObservers();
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
    
    // Task 5: added limit check 
    public void addCar(Car car, int width, int height) {
        // Task 5: added limit check.
        if (cars.size() >= MAX_CARS) {
            return;
        }
        cars.add(car);
        carDimensions.put(car, new Dimension(width, height));
    }

    //Task 5 method for removeCar
    public void removeCar() {
        if (cars.isEmpty()) {
            return;
        }
        Car removedCar = cars.remove(cars.size() - 1);
        carDimensions.remove(removedCar);
        notifyObservers();
    }

    public List<Car> getCars() {
        return List.copyOf(cars);
    }

    public void addObserver(SimulationObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers() {
        List<Car> currentCars = getCars();
        for (SimulationObserver observer : observers) {
            observer.update(currentCars);
        }
    }
}

