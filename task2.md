# Task 2: MVC

## Q1: Which deviations from the MVC ideal can you identify in the original user interface? What should have been smarter, dumber or thinner?

In the original implementation, the responsabilities of the MVC and Application were not clearly seperated. 

- **Model:** the model should have been smarter because the simulation was handled by the controller instead. The model should have been responsible for managing the list of cars, car movement, the timer and collision detection.
- **View:** the view should have been dumber because DrawPanel stored separate copies of the cars' positions, even though they were already stored in the Model. The view should have focused on displaying the current state of the model.
- **Controller:** the controller should have been thinner because it had too many responsibilities. It handled simulation logic and updating the view, instead it should have focused on handling user inputs and forwarding commands to the model. 
- **Application:** the application accessed the internal attributes of CarController like the list of cars and the frame which weakened encapsulation. It should have focused on initializing and connecting the MVC components.

These deviations resulted in high coupling, low cohesion and poor separation of concerns.

## Q2: Which of these deviations did your new design in Assignment 2 address? Which did they not address?

The new design addressed several deviations from the MVC ideal by redistributing responsibilities between the classes. 

- The introduction of CarSimulation made the Model smarter by giving it responsibility for managing the cars and simulation logic.
- The introduction of CollisionStoper separated collision detection from the Controller.
- The SimulationObserver interface reduced coupling between the Model and the View.
- The introduction of CarRenderer separated image rendering from DrawPanel.
- The Controller became thinner by delegating simulation logic to CarSimulation.

However, some issues remained in the proposed design:

- CarView still exposed its internal attributes, which weakened encapsulation.
- CarSimulation still depended on GUI-related event-handling mechanisms for managing the timer.
- The separation between collision detection and the visual dimensions of the cars was not clearly defined.

## Q3: Formulate a new design that is an improvement with respect to MVC, and update your UML diagram to reflect these changes.

To improve the MVC design, we will implement the following changes:

- Make the internal attributes in CarView private to improve encapsulation
- Introduce a SimulationTimer class to separate timer management from the model to make the model more independent and easier to test.
