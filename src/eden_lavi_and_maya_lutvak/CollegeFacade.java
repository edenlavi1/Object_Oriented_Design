package eden_lavi_and_maya_lutvak;
import java.util.Scanner;
public class CollegeFacade {
    private Scanner scanner;
    private College college;

    public CollegeFacade(Scanner scanner, College college) {
        this.scanner = scanner;
        this.college = college;
    }
    public void createNewCommittee(String committeeName, String headName, String inputDL) throws CustomException {
        if (!college.getLecturersOfCollege().containsKey(headName))
            throw new LecturerNotFoundException(headName);
        if (college.getCommitteesOfCollege().containsKey(committeeName))
            throw new DuplicateNameException(committeeName);
        String degreeLevelName = college.isValidDLInput(inputDL);
        DegreeLevel degreeLevel = DegreeLevel.valueOf(degreeLevelName);
        Lecturer lecturer = college.getLecturersOfCollege().get(headName);
        Committee committee = CommitteeFactory.createCommittee(committeeName, lecturer, degreeLevel);
        college.addCommittee(committee);
    }
    public void assignLecturerToCommittee()
    {
        String lecturerName = "";
        String committeeName = "";
        while(true)
        {
            System.out.print("Enter the name of the lecturer: ");
            lecturerName = scanner.nextLine();
            if(lecturerName.equals("0")) return;
            System.out.print("Enter the name of the committee: ");
            committeeName = scanner.nextLine();
            if(committeeName.equals("0")) return;
            try
            {
                college.addLecturerToCommittee(committeeName, lecturerName);
                System.out.println("Lecturer added successfully!");
            } catch (CustomException e) {
                System.out.println("ERROR: " + e.getMessage());
                System.out.println("Write again the information:");

            }
        }
    }
}