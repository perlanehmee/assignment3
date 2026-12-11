import java.util.Random;

public class DefaultCarFactory implements CarFactory {
    private final Random random = new Random();

    @Override
    public Car createVolvo240() {
        return new Volvo240();
    }

    @Override
    public Car createSaab95() {
        return new Saab95();
    }

    @Override
    public Car createRandomCar() {
        if (random.nextBoolean()) {
            return createVolvo240();
        }
        return createSaab95();
    }
}