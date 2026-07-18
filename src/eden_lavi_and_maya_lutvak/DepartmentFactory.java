package eden_lavi_and_maya_lutvak;

public class DepartmentFactory {
    public static Department createDepartment(String departmentName, int numberOfStudents) throws CustomException {
        if (departmentName == null || departmentName.isEmpty()) {
            throw new CustomException("Department name cannot be empty or null.");
        }
        if (numberOfStudents < 0) {
            throw new CustomException("Number of students cannot be negative.");
        }
        return new Department(departmentName, numberOfStudents);
    }
}
