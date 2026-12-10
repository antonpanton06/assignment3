public class CarApplication {
    private static final int WORLD_WIDTH = 800;
    private static final int WORLD_HEIGHT = 560;
    private static final int CAR_HEIGHT = 60;
    private static final int CAR_WIDTH = 100;

    void main() {
        CarModel model = new CarModel(WORLD_WIDTH, WORLD_HEIGHT, CAR_WIDTH, CAR_HEIGHT);
        model.addCar(new Volvo240(0, 0));
        model.addCar(new Saab95(200, 0));

        CarView view = new CarView("CarSim 1.0", model);
        CarController controller = new CarController(model, view);

        AddRemoveController addRemove = new AddRemoveController(model);
        view.addControlPanel(addRemove.getPanel());

        controller.startTimer();
    }
}

