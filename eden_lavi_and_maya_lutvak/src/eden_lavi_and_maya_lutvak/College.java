//עדן לביא 216113621, מאיה לוטואק 328203112
package eden_lavi_and_maya_lutvak;

import java.io.*;
import java.util.Scanner;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class College implements Serializable {
    private String collegeName;
    private HashMap<String,Lecturer> lecturersOfCollege;
    private HashMap<String, Committee> committeesOfCollege;
    private HashMap<String, Department> departmentsOfCollege;

    public College(String collegeName) {
        this.collegeName = collegeName;
        lecturersOfCollege = new HashMap<String,Lecturer>();
        committeesOfCollege = new HashMap<String, Committee>();
        departmentsOfCollege = new HashMap<String, Department>();
    }

    public String getCollegeName() {
        return collegeName;
    }

    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }

    public HashMap<String,Lecturer> getLecturersOfCollege() {
        return lecturersOfCollege;
    }

    public void setLecturersOfCollege(HashMap<String,Lecturer> lecturersOfCollege) {
        this.lecturersOfCollege = lecturersOfCollege;
    }

    public HashMap<String,Committee> getCommitteesOfCollege() {
        return committeesOfCollege;
    }

    public void setCommitteesOfCollege(HashMap<String,Committee> committeesOfCollege) {
        this.committeesOfCollege = committeesOfCollege;
    }

    public HashMap<String,Department> getDepartmentsOfCollege() {
        return departmentsOfCollege;
    }

    public void setDepartmentsOfCollege(HashMap<String,Department> departmentsOfCollege) {
        this.departmentsOfCollege = departmentsOfCollege;
    }
    public static College GetCollege(String collegeName) {
        File folder = new File("src/eden_lavi_and_maya_lutvak/College_Files");
        File file = new File(folder,collegeName);
        if (file.exists()) {
            try {
                FileInputStream fis = new FileInputStream(file);
                ObjectInputStream ois = new ObjectInputStream(fis);
                return (College) ois.readObject();
            }
            catch (Exception e){
               System.out.println("Error not found");
            }
        }
        College college = new College(collegeName);
        return college;
    }
    public void CreateLecturer(String lecturerName, int lectuereId, DegreeLevel degreeLevel, String degreeName, double wage) throws CustomException {
        Scanner scanner = new Scanner(System.in);
        Lecturer lecturer = null;
        if (degreeLevel.name().equals("DOCTOR") || degreeLevel.name().equals("PROFESSOR")) {
            System.out.print("Enter number of essays : ");
            int numberOfEssays = scanner.nextInt();
            scanner.nextLine();
            HashSet<String> essays = new HashSet<>();
            for (int i = 0; i < numberOfEssays; i++) {
                System.out.print("Enter the name of the "+(i+1)+" essay : ");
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
            AddLecturer(lecturer);
        } catch (Exception e) {
            throw new CustomException(e.getMessage());
        }
    }

    public void AddLecturer(Lecturer lecturer) throws CustomException {
        if (lecturer != null && !IsLectureInCollege(lecturer)) {
            HashMap<String,Lecturer> lecturers= getLecturersOfCollege();
            lecturers.put(lecturer.getLecturerName(),lecturer);
            setLecturersOfCollege(lecturers);
        } else if (IsLectureInCollege(lecturer)) {
            throw new CustomException("Lecturer already exists in this college.");
        }
    }

    public void AddCommittee(Committee committee) throws CustomException {
        if (committee != null && committee.getHeadOfCommittee() != null) {
            if (!IsCommitteeInCollege(committee.getCommitteeName()) && CanBeAHeadOfTheCommittee(committee.getHeadOfCommittee(), committee)) {
                HashMap<String,Committee> committees= getCommitteesOfCollege();
                committees.put(committee.getCommitteeName(),committee);
                setCommitteesOfCollege(committees);
                committee.getHeadOfCommittee().AddCommittee(committee);
            } else if (IsCommitteeInCollege(committee.getCommitteeName())) {
                throw new CustomException("Committee already exists in this college.");
            } else {
                throw new CustomException("The head of committee does not meet the criteria.");
            }
        } else if (committee.getHeadOfCommittee() == null) {
            throw new CustomException("The head of committee does not exist in this college.");
        }
    }

    public boolean IsLectureInCollege(Lecturer lecturer) {
        if (lecturer == null) {
            return false;
        }
        return getLecturersOfCollege().containsKey(lecturer.getLecturerName());
    }
    public boolean IsLectureInCollege(String lecturerName) throws CustomException {
        for (Lecturer lecturer : getLecturersOfCollege().values()) {
            if (lecturer.getLecturerName().equals(lecturerName)) {
                return true;
            }
        }
        return false;
    }

    //public boolean IsCommitteeInCollege(Committee committee) {
      //  return  getCommitteesOfCollege().containsKey(committee.getCommitteeName());
    //}
    public boolean IsCommitteeInCollege(String committeeName) throws CustomException {
        for (Committee committee : getCommitteesOfCollege().values()) {
            if (committee.getCommitteeName().equals(committeeName)) {
                return true;
            }
        }
        return false;
    }
    public boolean CanBeAHeadOfTheCommittee(Lecturer lecturer, Committee committee) {
        if (lecturer.getLecturerDegree().HeadOfCommitteeRankCheck()) {
            return !committee.getLecturers().containsKey(lecturer.getLecturerName());
        }
        return false;
    }

    public void AddLecturerToCommittee(String committeeName, String lecturerName) throws CustomException {
        Lecturer foundLecturer = getLecturersOfCollege().get(lecturerName);
        boolean found = false;
        if (foundLecturer != null) {
                for (Committee commit : getCommitteesOfCollege().values()) {
                    if (commit != null && commit.getCommitteeName().equals(committeeName)) {
                        found = true;
                        if (foundLecturer.getLecturerDegree().name().equals(commit.getCommitteeDegreeLevel().name())) {
                            if(commit.AddLecturer(foundLecturer)) {
                                foundLecturer.AddCommittee(commit);
                            }
                            else
                                throw new CustomException("The lecturer already exists in this committee or is head of it.");
                        }
                        else {
                            throw new CustomException("The lecturer degree doesn't match the committee degree level.");
                        }
                    }
            }
            if (!found) {
                throw new CustomException("The committee does not exist in this college.");
            }
        } else {
            throw new CustomException("The lecturer does not exist in this college.");
        }
    }

    public void RemoveLecturerFromCommittee(String committeeName, String lecturerName) throws CustomException {
        if(getCommitteesOfCollege().containsKey(committeeName))
        {
            if(!getLecturersOfCollege().containsKey(lecturerName))
                throw new CustomException("The lecturer does not exist in this college.");
            if(getCommitteesOfCollege().get(committeeName).getHeadOfCommittee().getLecturerName().equals(lecturerName) || !getCommitteesOfCollege().get(committeeName).getLecturers().containsKey(lecturerName))
                throw new CustomException("The lecturer does not exist in this committee or he is head of it.");
            getCommitteesOfCollege().get(committeeName).RemoveLecturer(getLecturersOfCollege().get(lecturerName));
        }
        else
            throw new CustomException("The committee does not exist in this college.");
    }



    public void AddLecturerToDepartment(String DepartmentName, String lecturerName) throws CustomException {
        Lecturer foundLecturer = getLecturersOfCollege().get(lecturerName);
        boolean found = false;
        if (foundLecturer != null) {
            for (Department dept : getDepartmentsOfCollege().values()) {
                if (dept != null && dept.getDepartmentName().equals(DepartmentName)) {
                    found = true;
                    if (dept.AddLecturer(foundLecturer)) {
                        foundLecturer.setLecturerDepartment(dept);
                    } else {
                        throw new CustomException("The lecturer already exists in this department.");
                    }
                }
            }
            if (!found) {
                throw new CustomException("The department does not exist in this college.");
            }
        } else {
            throw new CustomException("The lecturer does not exist in this college.");
        }
    }

    public void AddDepartment(Department department) throws CustomException {
        if (department != null && !IsDepartmentInCollege(department)) {
            if (department.getNumberOfStudents() >= 0) {
                HashMap<String, Department> dep = getDepartmentsOfCollege();
                dep.put(department.getDepartmentName(),department);
                setDepartmentsOfCollege(dep);
            } else {
                throw new CustomException("The number of students isn't valid.");
            }
        } else if (IsDepartmentInCollege(department)) {
            throw new CustomException("The name of department already exists.");
        }
    }

    public boolean IsDepartmentInCollege(Department department) {
        if (department == null) {
            return false;
        }
        return getDepartmentsOfCollege().containsKey(department.getDepartmentName());
    }
    public boolean IsDepartmentInCollege(String departmentName) throws CustomException {
        for (Department department : getDepartmentsOfCollege().values()) {
            if (department.getDepartmentName().equals(departmentName)) {
                return true;
            }
        }
        return false;
    }
    public double GetAverageWageOfLecturersInCollege() {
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

    public double GetAverageWageOfLecturersInSpecificDepartment(String DepartmentName) throws CustomException {
        for (Department dep : getDepartmentsOfCollege().values()) {
            if (dep != null && dep.getDepartmentName().equals(DepartmentName)) {
                return dep.GetAveregeWageOfLecturers();
            }
        }
        throw new CustomException("The department does not exist in this college.");
    }

    public void PrintAllLecturers() {
        System.out.println("////////////////////////////////////////////////////");
        System.out.println("The details of the Lecturers in the college:");
        System.out.println();
        if (getLecturersOfCollege().isEmpty()) {
            System.out.println("No lecturers in this college.");
        } else {
            for (Lecturer lect : getLecturersOfCollege().values()) {
                if (lect != null) {
                    System.out.println(lect);
                    System.out.println();
                }
            }
        }
        System.out.println("////////////////////////////////////////////////////");
    }

    public void PrintAllCommittees() {
        System.out.println("////////////////////////////////////////////////////");
        System.out.println("The details of the Committees in the college:");
        System.out.println();
        if (getCommitteesOfCollege().isEmpty()) {
            System.out.println("No committees in this college.");
        } else {
            for (Committee commit : getCommitteesOfCollege().values()) {
                if (commit != null) {
                    System.out.println(commit);
                    System.out.println();
                }
            }
        }
        System.out.println("////////////////////////////////////////////////////");
    }

    public void ReplaceHeadOfCommittee(String committeeName, String lecturerName) throws CustomException {
        Lecturer lecturer = getLecturersOfCollege().get(lecturerName);
        Committee committee = getCommitteesOfCollege().get(committeeName);
        try {
            if (!lecturer.equals(committee.getHeadOfCommittee())) {
                committee.RemoveLecturer(lecturer);
                if (CanBeAHeadOfTheCommittee(lecturer, committee)) {
                    lecturer.AddCommittee(committee);
                    committee.getHeadOfCommittee().RemoveCommittee(committee);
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

    public int CompareBetweenHigherLectures(String lecturerName1, String lecturerName2) throws CustomException {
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

    public String CompareBetweenDepartments(String departmentName1, String departmentName2) throws CustomException {
        Department d1 = getDepartmentsOfCollege().get(departmentName1);
        Department d2 = getDepartmentsOfCollege().get(departmentName2);
        String str = "";
        if (d1!=null && d2!=null) {
            switch (CompareEssaysOfDepartments(d1, d2)) {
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
            switch (CompareNumLecturersOfDepartments(d1, d2)) {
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
    public int CompareEssaysOfDepartments(Department d1,Department d2) {
        DepartmentCompareByEssays compare=new DepartmentCompareByEssays();
        return compare.compare(d1, d2);
    }
    public int CompareNumLecturersOfDepartments(Department d1,Department d2){
        DepartmentCompareByLecturers compare=new DepartmentCompareByLecturers();
        return compare.compare(d1, d2);
    }
    public void CloneCommittee(String committeeName) throws CustomException {
        Committee committee=getCommitteesOfCollege().get(committeeName);
        if (committee!=null){
            Committee cloneCommittee = new Committee(committee);
            try{
                AddCommittee(cloneCommittee);
                for (Lecturer lect : cloneCommittee.getLecturers().values()){
                    if (lect!=null) {
                        lect.AddCommittee(cloneCommittee);
                    }
                }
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
