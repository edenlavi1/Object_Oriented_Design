package eden_lavi_and_maya_lutvak;
import java.util.HashSet;
import java.util.Scanner;
public class CollegeFacade {
    private College college;

    public CollegeFacade(College college) {
        this.college = college;
    }
    ////////////////////////////////// adding new lecturer
    public void createNewLecturer(String lecturerName, int lecturerId, DegreeLevel degreeLevel, String degreeName, double wage, HashSet<String> essays, String nameCollege)
            throws CustomException {
        Lecturer newLecturer = LecturerFactory.createLecturer(lecturerName, lecturerId, degreeLevel, degreeName, wage, essays, nameCollege);
        college.addLecturer(newLecturer);
    }
    public void checkLecturerName(String lecturerName) throws  LecturerExists
    {
        if(college.getLecturersOfCollege().containsKey(lecturerName))
            throw new LecturerExists(lecturerName);
    }
    /// //////////////////////////////////////////////// adding new committee
    public void checkCommitteeName(String committeeName)
            throws DuplicateNameException {
        if (college.getCommitteesOfCollege().containsKey(committeeName)) {
            throw new DuplicateNameException(committeeName);
        }
    }
    public DegreeLevel validateDegree(String inputDL)
            throws InvalidDegreeException {
        String degreeLevelName = college.isValidDLInput(inputDL);
        return DegreeLevel.valueOf(degreeLevelName);
    }
    public Lecturer validateHead(String headName, DegreeLevel degreeLevel) throws LecturerNotFoundException,UnreachedCriteria {
        if (!college.getLecturersOfCollege().containsKey(headName)) {
            throw new LecturerNotFoundException(headName);
        }
        Lecturer lecturer = college.getLecturersOfCollege().get(headName);
        if (lecturer.getDegreeLevel().getRank() != degreeLevel.getRank()) {
            throw new UnreachedCriteria("Lecturer does not meet degree requirement.");
        }
        return lecturer;
    }
    public void createNewCommittee(String committeeName, Lecturer lecturer, DegreeLevel degreeLevel) throws CustomException {
        Committee committee = CommitteeFactory.createCommittee(committeeName, lecturer, degreeLevel);
        college.addCommittee(committee);
    }
    /// /////////////////////////////////////////////// adding new committee member
    public void checkCommitteeExists(String committeeName)
            throws CommitteeNotFoundException {

        if (!college.getCommitteesOfCollege().containsKey(committeeName))
            throw new CommitteeNotFoundException(committeeName);
    }

    public Lecturer validateLecturerForCommittee(String committeeName, String lecturerName)
            throws CustomException {

        if (!college.getLecturersOfCollege().containsKey(lecturerName))
            throw new LecturerNotFoundException(lecturerName);

        Committee committee = college.getCommitteesOfCollege().get(committeeName);
        Lecturer lecturer = college.getLecturersOfCollege().get(lecturerName);

        if (lecturer.getDegreeLevel() != committee.getCommitteeDegreeLevel())
            throw new InvalidDegreeException("The lecturer's degree does not match the committee degree.");

        if (committee.getHeadOfCommittee().equals(lecturer))
            throw new CustomException("The lecturer is already the head of this committee.");

        if (committee.getMembers().containsKey(lecturerName))
            throw new CustomException("The lecturer is already a member of this committee.");

        return lecturer;
    }

    public void addLecturerToCommittee(String committeeName, String lecturer)
            throws CustomException {

        college.addLecturerToCommittee(committeeName, lecturer);
    }
    ///////////////////////////////////////////////////////////////////Replace Head of Committee
    public void replaceCommitteeHead(String committeeName, String lecturerName) throws CustomException {
        if (!college.getCommitteesOfCollege().containsKey(committeeName)) {
            throw new CommitteeNotFoundException(committeeName);
        }
        if (!college.getLecturersOfCollege().containsKey(lecturerName)) {
            throw new LecturerNotFoundException(lecturerName);
        }
        Committee committee = college.getCommitteesOfCollege().get(committeeName);
        Lecturer lecturer = college.getLecturersOfCollege().get(lecturerName);
        if (committee.getHeadOfCommittee().getName().equals(lecturerName)) {
            throw new HeadOfCommittee(lecturerName);
        }
        if (lecturer.getDegreeLevel().getRank() != committee.getCommitteeDegreeLevel().getRank()) {
            throw new UnreachedCriteria("The lecturer's degree does not match the committee degree.");
        }
        college.replaceHeadOfCommittee(committeeName, lecturerName);
    }
    /////////////////////////////////Remove Lecturer from Committee
    public void removeLecturerFromCommittee(String committeeName, String lecturerName) throws CustomException {
        if (!college.getCommitteesOfCollege().containsKey(committeeName))
            throw new CommitteeNotFoundException(committeeName);
        if (!college.getLecturersOfCollege().containsKey(lecturerName))
            throw new LecturerNotFoundException(lecturerName);
        Committee committee = college.getCommitteesOfCollege().get(committeeName);
        if (!committee.getMembers().containsKey(lecturerName))
            throw new CustomException("The lecturer is not a member of this committee. (either head or none) ");
        college.removeLecturerFromCommittee(committeeName, lecturerName);
    }
    /////////////////////////////Adding new Department
    public void checkDepartmentName(String departmentName) throws DepartmentExist {
        if (college.getDepartmentsOfCollege().containsKey(departmentName)) {
            throw new DepartmentExist(departmentName);
        }
    }
    public void createNewDepartment(String departmentName, int numberOfStudents) throws CustomException {
        Department newDepartment = DepartmentFactory.createDepartment(departmentName, numberOfStudents);
        college.addDepartment(newDepartment);
    }
    ///////////////////////Avg salary of all lecturers
    public double getAverageWageOfCollege() {
        return college.getAverageWageOfLecturersInCollege();
    }
   /////////////////////////Avg salary of all lecturers FROM SPECIFIC department
    public double getAverageWageOfDepartment(String departmentName) throws CustomException {
       return college.getDepartmentAvgWage(departmentName);
    }
    public void checkDepartmentExists(String departmentName) throws CustomException {
        if (!college.getDepartmentsOfCollege().containsKey(departmentName))
            throw new CustomException("Department not existing");
    }
    /// ///////////////////////////Printing all lecturers/committees
    public String getAllLecturersDetails(int choice) {
        return college.printAllLecturers(choice);
    }

    public String getAllCommitteesDetails(int choice) {
        return college.printAllCommittees(choice);
    }
    ///////////////////////////////Adding lecturer to Department
    public void addLecturerToDept(String deptName, String lectName) throws CustomException {
        college.addLecturerToDepartment(deptName, lectName);
    }
    public void checkLecturerExists(String lecturerName) throws LecturerNotFoundException {
        if(!college.getLecturersOfCollege().containsKey(lecturerName))
            throw new LecturerNotFoundException(lecturerName);
    }
    //////////////////////Comparing Lecturers By essays amount
    public int compareLecturerArticles(String name1, String name2) throws CustomException {
        return college.compareBetweenHigherLectures(name1, name2);
    }
    public void validateResearcher(String name) throws CustomException {
        if (!college.getLecturersOfCollege().containsKey(name))
            throw new LecturerNotFoundException(name);
        Lecturer l = college.getLecturersOfCollege().get(name);
        if (!(l instanceof Researcher))
            throw new CustomException("Lecturer " + name + " is not a Researcher.");
    }
    /////////////////Comparing between departments
    public String compareDepts(String deptName1, String deptName2) throws CustomException {
        if (!college.getDepartmentsOfCollege().containsKey(deptName1))
            throw new CustomException("Department " + deptName1 + " does not exist.");
        if (!college.getDepartmentsOfCollege().containsKey(deptName2))
            throw new CustomException("Department " + deptName2 + " does not exist.");
        return college.compareBetweenDepartments(deptName1, deptName2);
    }
    /////////Cloning committees
    public void cloneCommittee(String committeeName) throws CustomException {
        if (!college.getCommitteesOfCollege().containsKey(committeeName)) {
            throw new CommitteeNotFoundException(committeeName);
        }
        college.cloneCommittee(committeeName);
    }
}