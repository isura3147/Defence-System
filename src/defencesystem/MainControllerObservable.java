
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
}
