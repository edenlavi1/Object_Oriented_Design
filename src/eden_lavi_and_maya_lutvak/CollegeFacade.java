package eden_lavi_and_maya_lutvak;
import java.util.Scanner;
public class CollegeFacade {
    private Scanner scanner;
    private College college;

    public CollegeFacade(Scanner scanner, College college) {
        this.scanner = scanner;
        this.college = college;
    }
    public void createNewCommittee()
    {
        boolean success = false;
        while(!success)
        {
            try {
                System.out.println("In all inputs write 0 to exit");
                System.out.println("Enter committee name: ");
                String name = scanner.nextLine();
                if(name.equals("0")) return;
                if (college.getCommitteesOfCollege().containsKey(name))
                    throw new CustomException("This name is already taken.");

            }
            catch(CustomException e)
            {

            }
        }
    }
}