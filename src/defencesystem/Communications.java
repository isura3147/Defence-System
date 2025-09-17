package defencesystem;

public class Communications {

    MainController mainController;
    
    public Communications(MainController mainController) {
        this.mainController = mainController;
    }
    
    public void sendMessage(String header, String message) {
        mainController.recieveMessage(header, message);
    }
}
