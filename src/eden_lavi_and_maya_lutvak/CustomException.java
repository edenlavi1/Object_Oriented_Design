//עדן לביא 216113621, מאיה לוטואק 328203112
package eden_lavi_and_maya_lutvak;

class CustomException extends Exception {
    public CustomException(String message) {
        super(message);
    }
}

class DuplicateNameException extends CustomException {
    public DuplicateNameException(String name) {
        super("Committee " + name + " already exists.");
    }
}

class LecturerNotFoundException extends CustomException {
    public LecturerNotFoundException(String name) {
        super("Lecturer " + name + " not found.");
    }
}

class InvalidDegreeException extends CustomException {
    public InvalidDegreeException(String message) {
        super(message);
    }
}