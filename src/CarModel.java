import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CarModel {

    private final int width;
    private final int height;
    private final int carSize;

    private final List<Car> cars = new ArrayList<>();
    private final List<ModelListener> listeners = new ArrayList<>();

    // Constructor
    public CarModel(int width, int height, int carSize) {
        this.width = width;
        this.height = height;
        this.carSize = carSize;
    }

    public void addCar(Car car) {
        cars.add(car);
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }
    public void update() {
        for ( Car car : cars) {
           car.move();
           handleWalls(car);
        }
        notifyListeners();
    }

    public void gas(double amount) {
        double gas = (amount) / 100;
        for (Car car : cars) {
            car.gas(gas);
        }
    }

    public void brake(double amount) {
        double brake = (amount) / 100;
        for (Car car : cars) {
            car.brake(brake);
        }
    }

    public void turnLeft() {
        for (Car car : cars) {
        car.turnLeft();
        }
    }

    public void turnRight() {
        for (Car car : cars) {
        car.turnRight();
        }
    }

    public void startAll() {
        for (Car car : cars) {
        car.startEngine();
        }
    }

    public void stopAll() {
        for (Car car : cars) {
        car.stopEngine();
        }
    }

    public void turboOn() {
        for (Car car : cars) {
            if (car instanceof Turbo turboCar) {
                turboCar.setTurboOn();
            }
        }
    }

    public void turboOff() {
        for (Car car : cars) {
            if (car instanceof Turbo turboCar) {
                turboCar.setTurboOff();
            }
        }
    }

    public void addListener(ModelListener l) {
        listeners.add(l);
    }

    private void handleWalls(Car car) {
        int maxX = width - carSize;
        int maxY = height - carSize;

        boolean pastTop = car.getY() > maxY;
        boolean goingUp = car.getDirection() == Car.Direction.NORTH;
        if (pastTop && goingUp) {
            car.stopEngine();
            car.turnAround();
            car.startEngine(); // turn around and go the other way
        }

        boolean pastBottom = car.getY() < 0;
        boolean goingDown = car.getDirection() == Car.Direction.SOUTH;
        if (pastBottom && goingDown) {
            car.stopEngine();
            car.turnAround();
            car.startEngine(); // turn around and go the other way
        }

        boolean pastLeft = car.getX() < 0;
        boolean goingLeft = car.getDirection() == Car.Direction.WEST;
        if (pastLeft && goingLeft) {
            car.stopEngine();
            car.turnAround();
            car.startEngine(); // turn around and go the other way
        }

        boolean pastRight = car.getX() > maxX;
        boolean goingRight = car.getDirection() == Car.Direction.EAST;
        if (pastRight && goingRight) {
            car.stopEngine();
            car.turnAround();
            car.startEngine(); // turn around and go the other way
        }
    }

    private void notifyListeners() {
        for (ModelListener l : listeners) {
            l.onModelUpdated();   // e.g. CarView will repaint here
        }
    }

}
