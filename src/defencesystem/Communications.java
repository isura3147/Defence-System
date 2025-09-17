package defencesystem;

public class Communications {

    private MainController mainController;
    
    public Communications(MainController mainController) {
        this.mainController = mainController;
    }
    
    public void sendMessage(String header, String message) {
        mainController.recieveMessage(header, message);
    }
}
