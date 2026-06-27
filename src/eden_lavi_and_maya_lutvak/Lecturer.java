//עדן לביא 216113621, מאיה לוטואק 328203112
package eden_lavi_and_maya_lutvak;
import java.io.Serializable;
import java.util.*;

public class Lecturer implements Serializable, CommitteeMember, DepartmentMember {
    private String lecturerName;
    private int lecturerId;
    private DegreeLevel lecturerDegree;
    private String degreeName;
    private double lecturerWage;
    private Department lecturerDepartment;
    private HashMap<String, Committee> lecturerCommittees;

    public Lecturer(String lecturerName,int lecturerId,DegreeLevel lecturerDegree,String degreeName,double lecturerWage) {
        this.lecturerName=lecturerName;
        this.lecturerId=lecturerId;
        this.lecturerDegree=lecturerDegree;
        this.degreeName=degreeName;
        this.lecturerWage=lecturerWage;
        this.lecturerDepartment=null;
        this.lecturerCommittees=new HashMap<String,Committee>();
    }
    public static Lecturer create(String name, int id, DegreeLevel level, String degreeName, double wage, HashSet<String> essays, String grantingCollege) {
        return level.createInstance(name, id, degreeName, wage, essays, grantingCollege);
    }
    public HashMap<String,Committee> getLecturerCommittees() {
        return lecturerCommittees;
    }
    public void setLecturerCommittees(HashMap<String,Committee> lecturerCommittees) {
        this.lecturerCommittees = lecturerCommittees;
    }

    public String getName() {
        return lecturerName;
    }
    public void setLecturerName(String lecturerName) {
        this.lecturerName = lecturerName;
    }
    public int getLecturerId() {
        return lecturerId;
    }
    public void setLecturerId(int lecturerId) {
        this.lecturerId = lecturerId;
    }
    public DegreeLevel getDegreeLevel() {
        return lecturerDegree;
    }
    public void setLecturerDegree(DegreeLevel lecturerDegree) {
        this.lecturerDegree = lecturerDegree;
    }
    public String getDegreeName() {
        return degreeName;
    }
    public void setDegreeName(String degreeName) {
        this.degreeName = degreeName;
    }
    public double getWage() {
        return lecturerWage;
    }
    public void setLecturerWage(double lecturerWage) {
        this.lecturerWage = lecturerWage;
    }
    public Department getLecturerDepartment() {
        return lecturerDepartment;
    }
    public void setLecturerDepartment(Department lecturerDepartment) {
        this.lecturerDepartment = lecturerDepartment;
    }

    public boolean addCommittee(Committee committee) {
        if (committee!=null) {
            HashMap<String,Committee> committees = getLecturerCommittees();
            committees.put(committee.getCommitteeName(),committee);
            setLecturerCommittees(committees);
            return true;
        }
        return false;
    }
    public void removeCommittee(Committee committee) {
        HashMap<String,Committee> committees = getLecturerCommittees();
        committees.remove(committee.getCommitteeName());
        setLecturerCommittees(committees);
    }
    public String toString() {
        String strCommittes="";
        if (getLecturerCommittees().isEmpty()) {
            strCommittes = "has none";
        }
        else {
            TreeSet<Committee> allCommitteesLectuerIn = new TreeSet<>(Comparator.comparing(Committee::getCommitteeName));
            allCommitteesLectuerIn.addAll(getLecturerCommittees().values());
            Iterator<Committee> lecturerValIter = allCommitteesLectuerIn.iterator();
            while (lecturerValIter.hasNext()) {
                Committee commit = lecturerValIter.next();
                strCommittes += commit.getCommitteeName() + ',';
            }
        }
        String departmentName="";
        if (lecturerDepartment==null){
            departmentName="has none";
        }
        else {
            departmentName=lecturerDepartment.getDepartmentName();
        }
        return "Lecturer Details:\n" +
                "  Name         : " + lecturerName + "\n" +
                "  ID           : " + lecturerId + "\n" +
                "  Degree level    : " + lecturerDegree.name() + "\n" +
                "  Degree Name  : " + degreeName + "\n" +
                "  Wage         : $" + lecturerWage+"\n"+
                "  Lecturer Department : " + departmentName + "\n"+
                "  Lecturer Committees : " + strCommittes ;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Lecturer lecturer = (Lecturer) obj;

        if (lecturerId != lecturer.lecturerId) return false;
        if (lecturerDegree != lecturer.lecturerDegree) return false;
        if (degreeName.equals(lecturer.degreeName)) return false;
        if (lecturerWage != lecturer.lecturerWage) return false;
        if (!lecturerDepartment.equals(lecturer.lecturerDepartment)) return false;
        if (this.lecturerCommittees.size() != lecturer.getLecturerCommittees().size()) return false;
        return(this.lecturerCommittees.equals(lecturer.lecturerCommittees));
    }
}
enum DegreeLevel implements Serializable{
    FIRST_DIPLOMA(1) {
        @Override
        public Lecturer createInstance(String name, int id, String degreeName, double wage, HashSet<String> essays, String grantingCollege) {
            return new Lecturer(name, id, this, degreeName, wage);
        }
    },
    SECOND_DIPLOMA(2) {
        @Override
        public Lecturer createInstance(String name, int id, String degreeName, double wage, HashSet<String> essays, String grantingCollege) {
            return new Lecturer(name, id, this, degreeName, wage);
        }
    },
    DOCTOR(3) {
        @Override
        public Lecturer createInstance(String name, int id, String degreeName, double wage, HashSet<String> essays, String grantingCollege) {
            return new Doctor(name, id, this, degreeName, wage, essays);
        }
    },
    PROFESSOR(4) {
        @Override
        public Lecturer createInstance(String name, int id, String degreeName, double wage, HashSet<String> essays, String grantingCollege) {
            return new Professor(name, id, this, degreeName, wage, essays, grantingCollege);
        }
    };
    private int rank;

    DegreeLevel(int rank) {
        this.rank = rank;
    }
    public int getRank() {
        return rank;
    }
    public abstract Lecturer createInstance(String name, int id, String degreeName, double wage, HashSet<String> essays, String grantingCollege);
}
