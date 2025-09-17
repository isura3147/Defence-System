
package defencesystem;

import java.util.ArrayList;

public class MainControllerObservable {
    
    private ArrayList<SuperDefence> superDefences = new ArrayList<>();

    public void addDefence(SuperDefence superDefence) {
        superDefences.add(superDefence);
    }

    public void removeDefence(SuperDefence superDefence) {
        superDefences.remove(superDefence);
    }

    public void updateArea(boolean areaClear) {
        for (SuperDefence superDefence : superDefences) {
            superDefence.updateArea(areaClear);
        }
    }

    public void sendMessage(String header, String message) {
        for (SuperDefence superDefence : superDefences) {
            superDefence.recieveMessage(header, message);
        }
    }
    
    public void sendMessagePrivate(String header, String message) {
        for (SuperDefence superDefence : superDefences) {
            if (superDefence.getHeader().equalsIgnoreCase(header)) {
                superDefence.recieveMessage("Main Controller", message);
            }
        }
    }

    public int[] getDefenceInfo(String header) {
        int[] defenceInfo = new int[3];
        for (SuperDefence superDefence : superDefences) {
            if (superDefence.getHeader().equalsIgnoreCase(header)) {
                defenceInfo[0] = superDefence.getAmmoCount();
                defenceInfo[1] = superDefence.getFuelAmount();
                defenceInfo[2] = superDefence.getSoldierCount();
            }
        }
        return defenceInfo;
    }

    public void enableArtillery(int position) {
        for (SuperDefence superDefence : superDefences) {
            superDefence.enableArtillery(position);
        }
    }
}
