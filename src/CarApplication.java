public class CarApplication {
    public static void main(String[] args) {
        // Model and controller
        CarSimulation simulation = new CarSimulation();
       
        CarFactory carFactory = new DefaultCarFactory();
        CarController cc = new CarController(simulation, carFactory);

        //View:
        CarView frame = new CarView("CarSim 1.0", cc);
        DrawPanel drawPanel = frame.getDrawPanel();
        simulation.addObserver(drawPanel);
        CarRenderer renderer = drawPanel.getCarRenderer();

        // cars are created through the carfactory now.
        Car volvo240 = carFactory.createVolvo240();
        Car saab95 = carFactory.createSaab95();

        saab95.setPosition(0, 150);

        simulation.addCar(volvo240,
                renderer.getCarWidth(volvo240),
                renderer.getCarHeight(volvo240));

        simulation.addCar(saab95,
                renderer.getCarWidth(saab95),
                renderer.getCarHeight(saab95));

        simulation.setBounds(drawPanel.getWidth(), drawPanel.getHeight());

        //I made it into separate class. starting it makes car begin moving.
        SimulationTimer timer = new SimulationTimer(simulation);
        timer.startTimer();
    }
}