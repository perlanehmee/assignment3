/*
 * Handles user input from the View and delegates
 * operations to CarSimulation.
 */

public class CarController {

    private final CarSimulation simulation;

    public CarController(CarSimulation simulation) {
        this.simulation = simulation;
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
}
