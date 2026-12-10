public class AddRemoveController {

    private final CarModel model;
    private final CarView view;

    public AddRemoveController(CarModel model, CarView view) {
        this.model = model;
        this.view = view;
        connectButtons();
    }

    private void connectButtons() {
        view.addRemoveListeners(
                e -> model.addCar(CarFactory.createRandomCar()),
                e -> model.removeCar());
    }
}