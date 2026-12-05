public class CarApplication {
    public static void main(String[] args) {
        // Instance of this class
        CarSimulation simulation = new CarSimulation();
        CarController cc = new CarController(simulation);

        // Start a new view and send a reference to the controller
        CarView frame = new CarView("CarSim 1.0", cc);
        frame.drawPanel.setSimulation(simulation);
        simulation.addObserver(frame.drawPanel);
        CarRenderer renderer = frame.drawPanel.getCarRenderer();

        Volvo240 volvo240 = new Volvo240();
        Saab95 saab95 = new Saab95();

        saab95.setPosition(0, 150);

        simulation.addCar(volvo240,
                renderer.getCarWidth(volvo240),
                renderer.getCarHeight(volvo240));

        simulation.addCar(saab95,
                renderer.getCarWidth(saab95),
                renderer.getCarHeight(saab95));

        simulation.setBounds(frame.drawPanel.getWidth(),
                frame.drawPanel.getHeight());

        simulation.startTimer();
    }
}
