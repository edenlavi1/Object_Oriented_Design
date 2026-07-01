package eden_lavi_and_maya_lutvak;

import java.util.HashSet;

public class LecturerFactory {
    public static Lecturer createLecturer(String name, int id, DegreeLevel level,
                                          String degreeName, double wage,
                                          HashSet<String> essays, String collegeName) throws CustomException {
        if (wage < 0) throw new CustomException("Wage cannot be negative.");
        if (name == null || name.isEmpty()) throw new CustomException("Name cannot be empty.");
        return level.createInstance(name, id, degreeName, wage, essays, collegeName);
    }
}