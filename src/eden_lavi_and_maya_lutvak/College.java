//עדן לביא 216113621, מאיה לוטואק 328203112
package eden_lavi_and_maya_lutvak;

import java.io.*;
import java.util.*;

public class College implements Serializable {
    private String collegeName;
    private HashMap<String, Lecturer> lecturersOfCollege;
    private HashMap<String, Committee> committeesOfCollege;
    private HashMap<String, Department> departmentsOfCollege;

    public College(String collegeName) {
        this.collegeName = collegeName;
        lecturersOfCollege = new HashMap<String, Lecturer>();
        committeesOfCollege = new HashMap<String, Committee>();
        departmentsOfCollege = new HashMap<String, Department>();
    }

    public String getCollegeName() {
        return collegeName;
    }

    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }

    public HashMap<String, Lecturer> getLecturersOfCollege() {
        return lecturersOfCollege;
    }

    public void setLecturersOfCollege(HashMap<String, Lecturer> lecturersOfCollege) {
        this.lecturersOfCollege = lecturersOfCollege;
    }

    public HashMap<String, Committee> getCommitteesOfCollege() {
        return committeesOfCollege;
    }

    public void setCommitteesOfCollege(HashMap<String, Committee> committeesOfCollege) {
        this.committeesOfCollege = committeesOfCollege;
    }

    public HashMap<String, Department> getDepartmentsOfCollege() {
        return departmentsOfCollege;
    }

    public void setDepartmentsOfCollege(HashMap<String, Department> departmentsOfCollege) {
        this.departmentsOfCollege = departmentsOfCollege;
    }

    public static College GetCollege(String collegeName) {
        File folder = new File("src/eden_lavi_and_maya_lutvak/College_Files");
        File file = new File(folder, collegeName);
        if (file.exists()) {
            try {
                FileInputStream fis = new FileInputStream(file);
                ObjectInputStream ois = new ObjectInputStream(fis);
                return (College) ois.readObject();
            } catch (Exception e) {
                System.out.println("Error not found");
            }
        }
        College college = new College(collegeName);
        return college;
    }

    public void createLecturer(String lecturerName, int lectuereId, DegreeLevel degreeLevel, String degreeName, double wage) throws CustomException {
        Scanner scanner = new Scanner(System.in);
        Lecturer lecturer = null;
        if (degreeLevel.name().equals("DOCTOR") || degreeLevel.name().equals("PROFESSOR")) {
            System.out.print("Enter number of essays : ");
            int numberOfEssays = scanner.nextInt();
            scanner.nextLine();
            HashSet<String> essays = new HashSet<>();
            for (int i = 0; i < numberOfEssays; i++) {
                System.out.print("Enter the name of the " + (i + 1) + " essay : ");
                String essay = scanner.nextLine();
                essays.add(essay);
            }
            if (degreeLevel.name().equals("PROFESSOR")) {
                System.out.print("Enter the name of the college that gave the degree : ");
                String collegeName = scanner.nextLine();
                lecturer = new Professor(lecturerName, lectuereId, degreeLevel, degreeName, wage, essays, collegeName);
            } else {
                lecturer = new Doctor(lecturerName, lectuereId, degreeLevel, degreeName, wage, essays);
            }
        } else {
            lecturer = new Lecturer(lecturerName, lectuereId, degreeLevel, degreeName, wage);
        }
        try {
            addLecturer(lecturer);
        } catch (Exception e) {
            throw new CustomException(e.getMessage());
        }
    }

    public void addLecturer(Lecturer lecturer) throws CustomException {
        if (lecturer != null && !getLecturersOfCollege().containsKey(lecturer.getLecturerName())) {
            HashMap<String, Lecturer> lecturers = getLecturersOfCollege();
            lecturers.put(lecturer.getLecturerName(), lecturer);
            setLecturersOfCollege(lecturers);
        } else if (getLecturersOfCollege().containsKey(lecturer.getLecturerName())) {
            throw new CustomException("Lecturer already exists in this college.");
        }
    }

    public void addCommittee(Committee committee) throws CustomException {
        if (committee != null && committee.getHeadOfCommittee() != null) {
            if (!getCommitteesOfCollege().containsKey(committee.getCommitteeName()) && canBeAHeadOfTheCommittee(committee.getHeadOfCommittee(), committee)) {
                HashMap<String, Committee> committees = getCommitteesOfCollege();
                committees.put(committee.getCommitteeName(), committee);
                setCommitteesOfCollege(committees);
                committee.getHeadOfCommittee().addCommittee(committee);
            } else if (getCommitteesOfCollege().containsKey(committee.getCommitteeName())) {
                throw new CustomException("Committee already exists in this college.");
            } else {
                throw new CustomException("The head of committee does not meet the criteria.");
            }
        } else if (committee.getHeadOfCommittee() == null) {
            throw new CustomException("The head of committee does not exist in this college.");
        }
    }

    public boolean canBeAHeadOfTheCommittee(Lecturer lecturer, Committee committee) {
        if (lecturer.getLecturerDegree().HeadOfCommitteeRankCheck()) {
            return !committee.getLecturers().containsKey(lecturer.getLecturerName());
        }
        return false;
    }

    public void addLecturerToCommittee(String committeeName, String lecturerName) throws CustomException {
        if (!getLecturersOfCollege().containsKey(lecturerName))
            throw new CustomException("The lecturer does not exist in this college.");
        if (!getCommitteesOfCollege().containsKey(committeeName))
            throw new CustomException("The committee does not exist in this college.");
        Lecturer foundLecturer = getLecturersOfCollege().get(lecturerName);
        Committee foundCommitte = getCommitteesOfCollege().get(committeeName);
        if (!foundLecturer.getLecturerDegree().name().equals(foundCommitte.getCommitteeDegreeLevel().name()))
            throw new CustomException("The lecturer degree doesn't match the committee degree level.");
        if (!foundCommitte.addLecturer(foundLecturer))
            throw new CustomException("The lecturer already exists in this committee or is head of it.");
        foundLecturer.addCommittee(foundCommitte);
    }

    public void removeLecturerFromCommittee(String committeeName, String lecturerName) throws CustomException {
        if (getCommitteesOfCollege().containsKey(committeeName)) {
            if (!getLecturersOfCollege().containsKey(lecturerName))
                throw new CustomException("The lecturer does not exist in this college.");
            if (getCommitteesOfCollege().get(committeeName).getHeadOfCommittee().getLecturerName().equals(lecturerName) || !getCommitteesOfCollege().get(committeeName).getLecturers().containsKey(lecturerName))
                throw new CustomException("The lecturer does not exist in this committee or he is head of it.");
            getCommitteesOfCollege().get(committeeName).removeLecturer(getLecturersOfCollege().get(lecturerName));
        } else
            throw new CustomException("The committee does not exist in this college.");
    }


    public void addLecturerToDepartment(String departmentName, String lecturerName) throws CustomException {
        Lecturer foundLecturer = getLecturersOfCollege().get(lecturerName);
        if (foundLecturer == null)
            throw new CustomException("The lecturer does not exist in this college.");
        Department foundDepartment = getDepartmentsOfCollege().get(departmentName);
        if (foundDepartment == null)
            throw new CustomException("The department does not exist in this college.");
        if (!foundDepartment.addLecturer(foundLecturer))
            throw new CustomException("The lecturer already exists in this department.");
        foundLecturer.setLecturerDepartment(foundDepartment);
    }

    public void addDepartment(Department department) throws CustomException {
        if (department == null)
            return;
        if (getDepartmentsOfCollege().containsKey(department.getDepartmentName()))
            throw new CustomException("The name of department already exists.");
        if (department.getNumberOfStudents() < 0)
            throw new CustomException("The number of students isn't valid.");
        HashMap<String, Department> tempDep = getDepartmentsOfCollege();
        tempDep.put(department.getDepartmentName(), department);
        setDepartmentsOfCollege(tempDep);
    }

    public double getAverageWageOfLecturersInCollege() {
        double sum = 0;
        for (Lecturer lect : getLecturersOfCollege().values()) {
            if (lect != null) {
                sum += lect.getLecturerWage();
            }
        }
        if (!getLecturersOfCollege().isEmpty()) {
            return (sum / getLecturersOfCollege().size());
        }
        return 0;
    }

    public double getAverageWageOfLecturersInSpecificDepartment(String DepartmentName) throws CustomException {
        for (Department dep : getDepartmentsOfCollege().values()) {
            if (dep != null && dep.getDepartmentName().equals(DepartmentName)) {
                return dep.getAveregeWageOfLecturers();
            }
        }
        throw new CustomException("The department does not exist in this college.");
    }

    public Comparator<Lecturer> byWhatToSortLecturer(int choice) {
        Comparator<Lecturer> chosenSort;
        if (choice == 1)
            chosenSort = (p1, p2) -> p1.getLecturerName().compareTo(p2.getLecturerName());
        else if (choice == 2)
            chosenSort = (p1, p2) -> Integer.compare(p1.getLecturerId(), p2.getLecturerId());
        else if (choice == 3)
            chosenSort = (p1, p2) -> Integer.compare(p1.getLecturerDegree().getRank(), p2.getLecturerDegree().getRank());
        else if (choice == 4)
            chosenSort = (p1, p2) -> p1.getDegreeName().compareTo(p2.getDegreeName());
        else if (choice == 5)
            chosenSort = (p1, p2) -> Double.compare(p1.getLecturerWage(), p2.getLecturerWage());
        else
            chosenSort = null;
        return chosenSort;
    }


    public Comparator<Committee> byWhatToSortCommit(int choiceCommit) {
        Comparator<Committee> chosenSort;
        if (choiceCommit == 1)
            chosenSort = (p1, p2) -> p1.getCommitteeName().compareTo(p2.getCommitteeName());
        else if(choiceCommit == 2)
            chosenSort = (p1,p2) -> p1.getHeadOfCommittee().getLecturerName().compareTo(p2.getHeadOfCommittee().getLecturerName());
        else if (choiceCommit == 3)
            chosenSort = (p1, p2) -> Integer.compare(p1.getCommitteeDegreeLevel().getRank(), p2.getCommitteeDegreeLevel().getRank());
        else
            chosenSort = null;
        return chosenSort;

    }

    public void printAllLecturers() {
        Scanner input = new Scanner(System.in);
        Comparator<Lecturer> chosenSort;
        Comparator<Department> chosenSortDep;
        System.out.println("////////////////////////////////////////////////////");
        if (getLecturersOfCollege().isEmpty()) {
            System.out.println("No lecturers in this college.");
            System.out.println();
            System.out.println("////////////////////////////////////////////////////");
            return;
        }
        System.out.println("Choose by what you would like to display:");
        System.out.println("1- Name \n 2 - id \n 3- degree \n 4- nameOfDegree \n 5- wage");
        System.out.println("To leave write '0'");
        int choice = input.nextInt();
        if (choice == 0)
            return;
        if (!(choice <= 5 && choice >= 1)) {
            while (!(choice <= 5 && choice >= 1)) {
                System.out.println("Input invalid, write a new choice or '0' to leave");
                choice = input.nextInt();
                if (choice == 0)
                    return;
            }
        }
        System.out.println("The details of the Lecturers in the college:");
        chosenSort = byWhatToSortLecturer(choice);
        TreeSet<Lecturer> sortedSet = new TreeSet<>(chosenSort);
        sortedSet.addAll(getLecturersOfCollege().values());
        Iterator<Lecturer> valueIterator = sortedSet.iterator();
        while (valueIterator.hasNext()) {
            Lecturer lec = valueIterator.next();
            System.out.println(lec);
        }
        System.out.println("////////////////////////////////////////////////////");
    }

    public void printAllCommittees() {
        Scanner input = new Scanner(System.in);
        Comparator<Committee> chosenSortCommit;
        System.out.println("////////////////////////////////////////////////////");
        System.out.println("The details of the Committees in the college:");
        if (getCommitteesOfCollege().isEmpty()) {
            System.out.println("No committees in this college.");
            System.out.println("////////////////////////////////////////////////////");
            return;
        }
        System.out.println("Choose by what parameter to print:");
        System.out.println(" \n 1- name, \n 2- name of head of committee, \n 3- minimum degree to join committee");
        System.out.println("To leave write '0'");
         int choiceToSortBy = input.nextInt();
         if(choiceToSortBy == 0)
             return;
         if(!(choiceToSortBy >= 1 && choiceToSortBy<=3))
         {
             while(!(choiceToSortBy >= 1 && choiceToSortBy<=3))
             {
                 System.out.println("Invalid input, choose again by one of those options:");
                 System.out.println(" \n 1- name, \n 2- name of head of committee, \n 3- minimum degree to join committee");
                 System.out.println("To leave write '0'");
                 choiceToSortBy = input.nextInt();
                 if(choiceToSortBy ==0)
                     return;
             }
         }
        chosenSortCommit = byWhatToSortCommit(choiceToSortBy);
        TreeSet<Committee> sortedSet = new TreeSet<>(chosenSortCommit);
        sortedSet.addAll(getCommitteesOfCollege().values());
        Iterator<Committee> valueIterator = sortedSet.iterator();
        while (valueIterator.hasNext()) {
            Committee commit = valueIterator.next();
            System.out.println(commit);
        }
    }

    public void replaceHeadOfCommittee(String committeeName, String lecturerName) throws CustomException {
        Lecturer lecturer = getLecturersOfCollege().get(lecturerName);
        Committee committee = getCommitteesOfCollege().get(committeeName);
        try {
            if (!lecturer.equals(committee.getHeadOfCommittee())) {
                committee.removeLecturer(lecturer);
                if (canBeAHeadOfTheCommittee(lecturer, committee)) {
                    lecturer.addCommittee(committee);
                    committee.getHeadOfCommittee().removeCommittee(committee);
                    committee.setHeadOfCommittee(lecturer);
                } else {
                    throw new CustomException("The lecturer does not meet the criteria.");
                }
            } else {
                throw new CustomException("The lecturer is already head of this committee.");
            }
        } catch (NullPointerException e) {
            throw new CustomException("The committee/Lecturer is not in the college.");
        }
    }

    public int compareBetweenHigherLectures(String lecturerName1, String lecturerName2) throws CustomException {
        Lecturer l1 = getLecturersOfCollege().get(lecturerName1);
        Lecturer l2 = getLecturersOfCollege().get(lecturerName2);
        try {
            if (l1.getLecturerDegree().getRank() >= 3 && l2.getLecturerDegree().getRank() >= 3) {
                LecturerEssaysCompare compare = new LecturerEssaysCompare();
                return compare.compare(l1, l2);
            } else {
                throw new CustomException("One or more of the lecturers are not doctor/professor.");
            }
        } catch (NullPointerException e) {
            throw new CustomException("One of the lecturers doesn't exist in this college.");
        }
    }

    public String compareBetweenDepartments(String departmentName1, String departmentName2) throws CustomException {
        Department d1 = getDepartmentsOfCollege().get(departmentName1);
        Department d2 = getDepartmentsOfCollege().get(departmentName2);
        String str = "";
        if (d1!=null && d2!=null) {
            switch (compareEssaysOfDepartments(d1, d2)) {
                case 1:
                    str += "The first department has more essays then the second department and ";
                    break;
                case 0:
                    str += "Equal number of essays and ";
                    break;
                case (-1):
                    str += "The second department has more essays then the first department and ";
                    break;
            }
            str += "\n";
            switch (compareNumLecturersOfDepartments(d1, d2)) {
                case 1:
                    str += "the first department has more lecturers then the second department.";
                    break;
                case 0:
                    str += "equal number of lecturers.";
                    break;
                case (-1):
                    str += "the second department has more lecturers then the first department.";
                    break;
            }
            return str;
        }
        throw new CustomException("One of the departments doesn't exist in this college.");
    }
    public int compareEssaysOfDepartments(Department d1, Department d2) {
        DepartmentCompareByEssays compare=new DepartmentCompareByEssays();
        return compare.compare(d1, d2);
    }
    public int compareNumLecturersOfDepartments(Department d1, Department d2){
        DepartmentCompareByLecturers compare=new DepartmentCompareByLecturers();
        return compare.compare(d1, d2);
    }
    public void cloneCommittee(String committeeName) throws CustomException {
        Committee committee=getCommitteesOfCollege().get(committeeName);
        if (committee!=null){
            Committee cloneCommittee = new Committee(committee);
            try{
                addCommittee(cloneCommittee);
                for (Lecturer lect : cloneCommittee.getLecturers().values()){
                    if (lect!=null) {
                        lect.addCommittee(cloneCommittee);
                    }
                }
                cloneCommittee.setCommitteeDegreeLevel(committee.getCommitteeDegreeLevel());
            }
            catch (CustomException e){
                throw new CustomException(e.getMessage());
            }
        }
        else {
            throw new CustomException("Committee doesn't exist.");
        }
    }
}