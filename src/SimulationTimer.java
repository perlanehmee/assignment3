import javax.swing.Timer;

// This drives the simulation by calling updateSimulation() at a fixed rate.
// It also keeps GUI/Swing timer code out of the model (CarSimulation).

public class SimulationTimer {
    private final int delay = 50;
    private final Timer timer;
    private final CarSimulation simulation;

    public SimulationTimer(CarSimulation simulation) {
        this.simulation = simulation;
        this.timer = new Timer(delay, e -> simulation.updateSimulation());
    }

    public void startTimer() {
        timer.start();
    }

    public void stopTimer() {
        timer.stop();
    }
}
