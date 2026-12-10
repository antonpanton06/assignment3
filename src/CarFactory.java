import java.util.Random;

public class CarFactory {

    private static final Random random = new Random();
    static Car createSaab95() { return new Saab95(200, 0); }
    static Car createVolvo240() { return new Volvo240(0, 0); }

    static Car createRandomCar() {
        return random.nextBoolean() ? createSaab95() : createVolvo240();
    }
}

