package defencesystem;

public class Starter {
    public static void main(String[] args) {
        MainControllerObservable mainControllerObserver = new MainControllerObservable();
        MainController mainController = new MainController(mainControllerObserver);
        mainControllerObserver.addDefence(new Helicopter());
        mainControllerObserver.addDefence(new Tank());
        mainControllerObserver.addDefence(new Submarine());
    }
}
