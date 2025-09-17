package defencesystem;

public interface SuperDefence {
    
    String getHeader();

    void recieveMessage(String header, String message);
    
    void updateArea(boolean areaClear);
}
