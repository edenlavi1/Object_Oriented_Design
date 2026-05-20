package eden_lavi_and_maya_lutvak;
//עדן לביא 216113621, מאיה לוטואק 328203112
import java.io.Serializable;
import java.util.HashMap;

public class Department implements Serializable {
    private String departmentName;
    private int numberOfStudents;
    private HashMap<String,Lecturer> lecturers;

    public Department(String departmentName, int numberOfStudents) {
        this.departmentName = departmentName;
        this.numberOfStudents = numberOfStudents;
        this.lecturers = new HashMap<String,Lecturer>();
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public int getNumberOfStudents() {
        return numberOfStudents;
    }

    public void setNumberOfStudents(int numberOfStudents) {
        this.numberOfStudents = numberOfStudents;
    }

    public HashMap<String,Lecturer> getLecturers() {
        return lecturers;
    }

    public void setLecturers(HashMap<String,Lecturer> lecturers) {
        this.lecturers = lecturers;
    }

    public boolean AddLecturer(Lecturer lecturer) {
        if (lecturer != null && !IsLecturerInDepartment(lecturer)) {
            HashMap<String,Lecturer> lecturers = getLecturers();
            lecturers.put(lecturer.getLecturerName(),lecturer);
            setLecturers(lecturers);
            return true;
        }
        return false;
    }

    public boolean IsLecturerInDepartment(Lecturer lecturer) {
        if (lecturer == null) {
            return false;
        }
        return getLecturers().containsKey(lecturer.getLecturerName());
    }
    public double GetAveregeWageOfLecturers() {
        double sum = 0;
        for (Lecturer lect : this.lecturers.values()) {
            if (lect != null) {
                sum += lect.getLecturerWage();
            }
        }
        if (!getLecturers().isEmpty()) {
            return (sum/getLecturers().size());
        }
        return 0;
    }
    public int CountEssaysInDepartment() {
        int count=0;
        for (Lecturer lect : this.lecturers.values()) {
            if (lect != null && lect.getLecturerDegree().getRank()>=3){
                count+=((Doctor)lect).CountNumberOfEssays();
            }
        }
        return count;
    }
    public int CountNumberLecturer(){
        return getLecturers().size();
    }
    @Override
    public String toString() {
        String strOfLecturers = "";
        if (getLecturers().isEmpty()) {
            strOfLecturers = "has none";
        }
        else {
            for (Lecturer lect : this.lecturers.values()) {
                if (lect!=null) {
                    strOfLecturers += lect.getLecturerName() + ",";
                }
            }
        }
        return "Committee Details:\n" +
                "  Name         : " + departmentName + "\n" +
                "  Number of students : " + numberOfStudents + "\n" +
                "  Lecturers in the committee: " + strOfLecturers + "\n";
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Department other = (Department) obj;
        if (departmentName.equals(other.getDepartmentName())) return false;
        if (numberOfStudents == other.getNumberOfStudents()) return false;
        boolean result=true;
        if (this.lecturers.size() != other.getLecturers().size()) {
            return false;
        }
        for (Lecturer lect : this.lecturers.values()) {
            if (lect!=null &&!other.IsLecturerInDepartment(lect)) {
                result = false;
            }
        }
        return result;
    }
}

