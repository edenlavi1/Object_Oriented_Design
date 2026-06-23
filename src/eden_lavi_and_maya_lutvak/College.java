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
    public void createLecturer(String lecturerName, int lectuereId, DegreeLevel degreeLevel, String degreeName, double wage, HashSet<String> essays, String collegeName) throws CustomException {
        Lecturer lecturer = Lecturer.create(lecturerName, lectuereId, degreeLevel, degreeName, wage, essays, collegeName);
        try {
            addLecturer(lecturer);
        } catch (Exception e) {
            throw new CustomException(e.getMessage());
        }
    }
//    public void createLecturer(String lecturerName, int lectuereId, DegreeLevel degreeLevel, String degreeName, double wage, HashSet<String> essays, String collegeName) throws CustomException {
//        Lecturer lecturer = null;
//        if (degreeLevel.getRank() >= 3) {
//            if (degreeLevel.name().equals("PROFESSOR"))
//                lecturer = new Professor(lecturerName, lectuereId, degreeLevel, degreeName, wage, essays, collegeName);
//            else
//                lecturer = new Doctor(lecturerName, lectuereId, degreeLevel, degreeName, wage, essays);
//        }
//        else
//            lecturer = new Lecturer(lecturerName, lectuereId, degreeLevel, degreeName, wage);
//        try {
//            addLecturer(lecturer);
//        } catch (Exception e) {
//            throw new CustomException(e.getMessage());
//        }
//    }

    public void addLecturer(Lecturer lecturer) throws CustomException {
        if (lecturer != null && !getLecturersOfCollege().containsKey(lecturer.getName())) {
            HashMap<String, Lecturer> lecturers = getLecturersOfCollege();
            lecturers.put(lecturer.getName(), lecturer);
            setLecturersOfCollege(lecturers);
        } else if (getLecturersOfCollege().containsKey(lecturer.getName())) {
            throw new CustomException("Lecturer already exists in this college.");
        }
    }
    public Committee createCommittee(String committeeName, String headName, DegreeLevel degreeLevel) throws CustomException {
        Lecturer head = getLecturersOfCollege().get(headName);
        if (head == null) {
            throw new CustomException("The head of committee does not exist in this college.");
        }
        Committee committee = new Committee(committeeName, head, degreeLevel);
        return committee;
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

    public boolean canBeAHeadOfTheCommittee(CommitteeMember member, Committee committee) {
        if (member.getDegreeLevel().getRank()>=committee.HeadOfCommitteeRankCheck()) {
            return !committee.getMembers().containsKey(member.getName());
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
        if (!foundLecturer.getDegreeLevel().name().equals(foundCommitte.getCommitteeDegreeLevel().name()))
            throw new CustomException("The lecturer degree doesn't match the committee degree level.");
        if (!foundCommitte.addMember(foundLecturer))
            throw new CustomException("The lecturer already exists in this committee or is head of it.");
        foundLecturer.addCommittee(foundCommitte);
    }

    public void removeLecturerFromCommittee(String committeeName, String lecturerName) throws CustomException {
        if (getCommitteesOfCollege().containsKey(committeeName)) {
            if (!getLecturersOfCollege().containsKey(lecturerName))
                throw new CustomException("The lecturer does not exist in this college.");
            if (getCommitteesOfCollege().get(committeeName).getHeadOfCommittee().getName().equals(lecturerName) || !getCommitteesOfCollege().get(committeeName).getMembers().containsKey(lecturerName))
                throw new CustomException("The lecturer does not exist in this committee or he is head of it.");
            getCommitteesOfCollege().get(committeeName).removeMember(getLecturersOfCollege().get(lecturerName));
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
        if (!foundDepartment.addMember(foundLecturer))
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
                sum += lect.getWage();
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
                return dep.getAveregeWageOfMembers();
            }
        }
        throw new CustomException("The department does not exist in this college.");
    }

//    public Comparator<Lecturer> byWhatToSortLecturer(int choice) {
//        Comparator<Lecturer> chosenSort;
//        if (choice == 1)
//            chosenSort = (p1, p2) -> p1.getName().compareTo(p2.getName());
//        else if (choice == 2)
//            chosenSort = (p1, p2) -> Integer.compare(p1.getLecturerId(), p2.getLecturerId());
//        else if (choice == 3)
//            chosenSort = (p1, p2) -> Integer.compare(p1.getDegreeLevel().getRank(), p2.getDegreeLevel().getRank());
//        else if (choice == 4)
//            chosenSort = (p1, p2) -> p1.getDegreeName().compareTo(p2.getDegreeName());
//        else if (choice == 5)
//            chosenSort = (p1, p2) -> Double.compare(p1.getWage(), p2.getWage());
//        else
//            chosenSort = null;
//        if (choice != 1) {
//            chosenSort = chosenSort.thenComparing(p -> p.getName());
//        }
//        return chosenSort;
//    }
//
//
//    public Comparator<Committee> byWhatToSortCommit(int choiceCommit) {
//        Comparator<Committee> chosenSort;
//        if (choiceCommit == 1)
//            chosenSort = (p1, p2) -> p1.getCommitteeName().compareTo(p2.getCommitteeName());
//        else if(choiceCommit == 2)
//            chosenSort = (p1,p2) -> p1.getHeadOfCommittee().getName().compareTo(p2.getHeadOfCommittee().getName());
//        else if (choiceCommit == 3)
//            chosenSort = (p1, p2) -> Integer.compare(p1.getCommitteeDegreeLevel().getRank(), p2.getCommitteeDegreeLevel().getRank());
//        else
//            chosenSort = null;
//        if (choiceCommit != 1) {
//            chosenSort = chosenSort.thenComparing(p -> p.getCommitteeName());
//        }
//        return chosenSort;
//
//    }

    public String printAllLecturers(int choice){
        Comparator<Lecturer> chosenSort;
        String msgToPrint = "";
        msgToPrint += "////////////////////////////////////////////////////";
        if (getLecturersOfCollege().isEmpty()) {
            msgToPrint += "\nNo lecturers in this college.\n";
        }
        else{
            msgToPrint += "The details of the Lecturers in the college:\n";
            chosenSort = LecturerSortOption.fromChoice(choice).getComparator();
            //chosenSort = byWhatToSortLecturer(choice);
            TreeSet<Lecturer> sortedSet = new TreeSet<>(chosenSort);
            sortedSet.addAll(getLecturersOfCollege().values());
            Iterator<Lecturer> valueIterator = sortedSet.iterator();
            while (valueIterator.hasNext()) {
                Lecturer lec = valueIterator.next();
                msgToPrint += lec.getName() + "\n";
            }
        }
        msgToPrint += "////////////////////////////////////////////////////";
        return msgToPrint;
    }

    public String printAllCommittees(int choiceToSortBy) {
        Comparator<Committee> chosenSortCommit;
        String msgToPrint = "////////////////////////////////////////////////////";
        if (getCommitteesOfCollege().isEmpty()) {
            msgToPrint += "\nNo committees in this college.\n";
        }
        else {
            msgToPrint += "The details of the Committees in the college:\n";
            chosenSortCommit = CommitteeSortOption.fromChoice(choiceToSortBy).getComparator();
            //chosenSortCommit = byWhatToSortCommit(choiceToSortBy);
            TreeSet<Committee> sortedSet = new TreeSet<>(chosenSortCommit);
            sortedSet.addAll(getCommitteesOfCollege().values());
            Iterator<Committee> valueIterator = sortedSet.iterator();
            while (valueIterator.hasNext()) {
                Committee commit = valueIterator.next();
                msgToPrint += commit.toString() + "\n";
            }
        }
        msgToPrint += "////////////////////////////////////////////////////";
        return msgToPrint;
    }

    public void replaceHeadOfCommittee(String committeeName, String lecturerName) throws CustomException {
        Lecturer lecturer = getLecturersOfCollege().get(lecturerName);
        Committee committee = getCommitteesOfCollege().get(committeeName);
        try {
            if (!lecturer.equals(committee.getHeadOfCommittee())) {
                committee.removeMember(lecturer);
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
            if (l1.getDegreeLevel().getRank() >= 3 && l2.getDegreeLevel().getRank() >= 3) {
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
                for (CommitteeMember lect : cloneCommittee.getMembers().values()){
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
    public String isValidDLInput(String input) throws CustomException {
        String normalized = input.toUpperCase().trim();
        for (DegreeLevel degreeLevel : DegreeLevel.values()) {
            if (degreeLevel.name().toUpperCase().trim().equals(input.toUpperCase().trim())) {
                return degreeLevel.name().trim().toUpperCase();
            }
        }
        switch (normalized) {
            case "DOC":
                return "DOCTOR";
            case "PROF":
                return "PROFESSOR";
            case "FIRST":
                return "FIRST_DIPLOMA";
            case "SECOND":
                return "SECOND_DIPLOMA";
            case "FIRST DIPLOMA":
                return "FIRST_DIPLOMA";
            case "SECOND DIPLOMA":
                return "SECOND_DIPLOMA";
            case "1":
                return "FIRST_DIPLOMA";
            case "2":
                return "SECOND_DIPLOMA";
            case "3":
                return "DOCTOR";
            case "4":
                return "PROFESSOR";
            default:
                throw new CustomException("\nYour input isn't a valid degree level, please choose another one: ");
        }
    }
}