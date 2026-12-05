public class CollisionStopper {

    public void checkCollision(Car car, int maxX, int maxY) {
        int x = (int) Math.round(car.getX());
        int y = (int) Math.round(car.getY());

        if (x >= maxX && car.getDirection() == Direction.EAST) {
            car.stopEngine();
            car.setPosition(maxX, car.getY());
            car.turnLeft();
            car.turnLeft();
            car.startEngine();
        }

        if (x <= 0 && car.getDirection() == Direction.WEST) {
            car.stopEngine();
            car.setPosition(0, car.getY());
            car.turnRight();
            car.turnRight();
            car.startEngine();
        }

        if (y >= maxY && car.getDirection() == Direction.SOUTH) {
            car.stopEngine();
            car.setPosition(car.getX(), maxY);
            car.turnLeft();
            car.turnLeft();
            car.startEngine();
        }

        if (y <= 0 && car.getDirection() == Direction.NORTH) {
            car.stopEngine();
            car.setPosition(car.getX(), 0);
            car.turnRight();
            car.turnRight();
            car.startEngine();
        }
    }
}
