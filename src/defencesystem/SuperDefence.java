package defencesystem;

public interface SuperDefence {

    String getHeader();

    void recieveMessage(String header, String message);

    void updateArea(boolean areaClear);

    int getAmmoCount();

    int getFuelAmount();

    int getSoldierCount();
    
    void enableArtillery(int position);
}
