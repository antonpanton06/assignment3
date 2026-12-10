import java.util.Random;

public class CarFactory {
<<<<<<< HEAD
    private static final Random random = new Random();
    static Car createSaab95() { return new Saab95(200, 0); }
    static Car createVolvo240() { return new Volvo240(0, 0); }

    static Car createRandomCar() {
        return random.nextBoolean() ? createSaab95() : createVolvo240();
    }
}
=======
    private final Random random = new Random();
    // TODO: fields for the world bounds, so random positions stay on screen

    public Car createVolvo240(double x, double y) { /* TODO */ }
    public Car createSaab95(double x, double y)   { /* TODO */ }

    public Car createRandomCar() {
        // TODO: pick a random type, AND a random position inside the world
    }
}
>>>>>>> a23002154d76cc6f654a0c6e6f8954f51a0404d5
