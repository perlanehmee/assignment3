//Task 4:
// Used factory design pattern. This interface list the way can create cars.

public interface CarFactory {
    Car createSaab95();
    Car createVolvo240();
    Car createRandomCar();
}