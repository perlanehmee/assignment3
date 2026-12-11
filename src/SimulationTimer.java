import javax.swing.Timer;

//Task 4:
// This class runs the simulation by calling updateSimulation() method at a fixed rate of 50 millisec.
// Took out the swing timer code out of the CarSimulation.java to follow SoC.

public class SimulationTimer {
    private final int delay = 50;
    private final Timer timer;
    private final CarSimulation simulation;

    public SimulationTimer(CarSimulation simulation) {
        this.simulation = simulation;
        this.timer = new Timer(delay, e -> this.simulation.updateSimulation());
    }

    public void startTimer() {
        timer.start();
    }

    public void stopTimer() {
        timer.stop();
    }
}
