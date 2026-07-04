package eden_lavi_and_maya_lutvak;
import java.util.HashSet;
import java.util.Scanner;
public class CollegeFacade {
    private College college;

    public CollegeFacade(College college) {
        this.college = college;
    }
    //////////////////////////////////
    public void createNewLecturer(String lecturerName, int lecturerId, DegreeLevel degreeLevel, String degreeName, double wage, HashSet<String> essays, String nameCollege)
            throws CustomException {
        Lecturer newLecturer = LecturerFactory.createLecturer(lecturerName, lecturerId, degreeLevel, degreeName, wage, essays, nameCollege);
        college.addLecturer(newLecturer);
    }
    public void checkLecturerName(String lecturerName) throws  LecturerExists
    {
        if(college.getCommitteesOfCollege().containsKey(lecturerName))
            throw new LecturerExists(lecturerName);
    }
    /// ////////////////////////////////////////////////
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
    /// ///////////////////////////////////////////////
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
    ///////////////////////////////////////////////////////////////////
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
    /////////////////////////////////
    public void removeLecturerFromCommittee(String committeeName, String lecturerName) throws CustomException {
        if (!college.getCommitteesOfCollege().containsKey(committeeName))
            throw new CommitteeNotFoundException(committeeName);
        if (!college.getLecturersOfCollege().containsKey(lecturerName))
            throw new LecturerNotFoundException(lecturerName);
        Committee committee = college.getCommitteesOfCollege().get(committeeName);
        if (!committee.getMembers().containsKey(lecturerName))
            throw new CustomException("The lecturer is not a member of this committee.");
        college.removeLecturerFromCommittee(committeeName, lecturerName);
    }
}