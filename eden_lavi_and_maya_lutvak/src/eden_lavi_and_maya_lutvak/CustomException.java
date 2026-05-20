//עדן לביא 216113621, מאיה לוטואק 328203112
package eden_lavi_and_maya_lutvak;

import java.io.Serializable;

public class CustomException extends Exception implements Serializable {
    public CustomException(String message) {
        super(message);
    }
}