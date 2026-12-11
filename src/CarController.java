/*
 * Handles user input from the View and delegates
 * operations to CarSimulation.
 */

public class CarController {

    private final CarSimulation simulation;
    private final CarFactory carFactory;

    public CarController(CarSimulation simulation, CarFactory carFactory) {
        this.simulation = simulation;
        this.carFactory = carFactory;
    }

    void gas(int amount) {
        simulation.gas(amount / 100.0);
    }

    void brake(int amount) {
        simulation.brake(amount / 100.0);
    }

    void turnLeft() {
        simulation.turnLeft();
    }

    void turnRight() {
        simulation.turnRight();
    }

    void turboOn() {
        simulation.turboOn();
    }

    void turboOff() {
        simulation.turboOff();
    }

    void stopAllCars() {
        simulation.stopAllCars();
    }

    void startAllCars() {
        simulation.startAllCars();
    }

   //Task 5 code part:
    void addCar(CarRenderer renderer) {
        Car car = carFactory.createRandomCar();
        car.setPosition(0, simulation.getCars().size() * 50);
        simulation.addCar(car,
                renderer.getCarWidth(car),
                renderer.getCarHeight(car));
    }

    void removeCar() {
        simulation.removeCar();
    }
}