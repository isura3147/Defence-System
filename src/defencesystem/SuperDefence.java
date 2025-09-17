package defencesystem;

public interface SuperDefence {
    void update();

    void recieveMessage(String header, String message);
    
    void updateArea(boolean areaClear);
}
