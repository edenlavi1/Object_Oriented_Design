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
class LecturerExists extends CustomException {
    public LecturerExists(String name)
    {
        super("Lecturer " + name + " already exists.");
    }
}
class DepartmentExist extends CustomException {
    public DepartmentExist(String name)
    {
        super("Department " + name + " already exists.");
    }
}

class LecturerNotFoundException extends CustomException {
    public LecturerNotFoundException(String name) {
        super("Lecturer " + name + " not found.");
    }
}
class CommitteeNotFoundException extends CustomException {
    public CommitteeNotFoundException(String message) {
        super(message);
    }
}
class InvalidDegreeException extends CustomException {
    public InvalidDegreeException(String message) {
        super(message);
    }
}
class UnreachedCriteria extends CustomException {
    public UnreachedCriteria(String message)
    {
        super(message);
    }
}
class HeadOfCommittee extends CustomException {
    public HeadOfCommittee(String name)
    {
        super("Lecturer " + name + " is already head of the committee.");
    }
}


