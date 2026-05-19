package eden_lavi_and_maya_lutvak;

import java.io.Serializable;

public class CustomException extends Exception implements Serializable {
    public CustomException(String message) {
        super(message);
    }
}