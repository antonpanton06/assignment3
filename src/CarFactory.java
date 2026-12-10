import java.util.Random;

public class CarFactory {
    private final Random random = new Random();
    // TODO: fields for the world bounds, so random positions stay on screen

    public Car createVolvo240(double x, double y) { /* TODO */ }
    public Car createSaab95(double x, double y)   { /* TODO */ }

    public Car createRandomCar() {
        // TODO: pick a random type, AND a random position inside the world
    }
}