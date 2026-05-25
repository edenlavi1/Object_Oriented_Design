//עדן לביא 216113621, מאיה לוטואק 328203112
package eden_lavi_and_maya_lutvak;

import java.io.Serializable;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeSet;

public class Committee implements Serializable {
    private String CommitteeName;
    private HashMap<String,Lecturer> lecturers;
    private Lecturer headOfCommittee;
    private DegreeLevel CommitteeDegreeLevel;

    public Committee(String CommitteeName,Lecturer headOfCommittee,DegreeLevel committeeDegreeLevel) {
        this.CommitteeName = CommitteeName;
        this.lecturers = new HashMap<String,Lecturer>();
        this.headOfCommittee = headOfCommittee;
        this.CommitteeDegreeLevel = committeeDegreeLevel;
    }
    public Committee(Committee committee) {
        this.CommitteeName = committee.CommitteeName+"-new";
        this.headOfCommittee = committee.headOfCommittee;
        this.lecturers = new HashMap<String,Lecturer>();
        for(Lecturer lect : committee.getLecturers().values())
            addLecturer(lect);
    }
    public DegreeLevel getCommitteeDegreeLevel(){
        return this.CommitteeDegreeLevel;
    }
    public void setCommitteeDegreeLevel(DegreeLevel CommitteeDegreeLevel){
        this.CommitteeDegreeLevel = CommitteeDegreeLevel;
    }
    public String getCommitteeName() {
        return this.CommitteeName;
    }
    public void setCommitteeName(String committeeName) {
        this.CommitteeName = committeeName;
    }
    public HashMap<String,Lecturer> getLecturers() {
        return this.lecturers;
    }
    public void setLecturers(HashMap<String,Lecturer> lecturers) {
        this.lecturers = lecturers;
    }
    public Lecturer getHeadOfCommittee() {
        return this.headOfCommittee;
    }
    public void setHeadOfCommittee(Lecturer headOfCommittee) {
        this.headOfCommittee = headOfCommittee;
    }

    public boolean addLecturer(Lecturer lecturer) {
        if (lecturer!=null) {
            if (!isLecturerInCommittee(lecturer) && lecturer!=headOfCommittee) {
                HashMap<String,Lecturer> lecturers=getLecturers();
                lecturers.put(lecturer.getLecturerName(),lecturer);
                setLecturers(lecturers);
                return true;
            }
        }
        return false;
    }
    public boolean isLecturerInCommittee(Lecturer lecturer) {
        if (lecturer ==null) {
            return false;
        }
        return  getLecturers().containsKey(lecturer.getLecturerName());
    }
    public boolean removeLecturer(Lecturer lecturer) {
        if(isLecturerInCommittee(lecturer)){
            lecturer.removeCommittee(this);
            HashMap<String,Lecturer> lecturers=getLecturers();
            lecturers.remove(lecturer.getLecturerName());
            setLecturers(lecturers);
            return true;
        }
        return false;
    }
    public String toString() {
        String strOfLecturers = "";
        if (getLecturers().isEmpty()) {
            strOfLecturers = "has none";
        }
        else {
            TreeSet<Lecturer> allLectuersIn = new TreeSet<>(Comparator.comparing(Lecturer::getLecturerName));
            allLectuersIn.addAll(getLecturers().values());
            Iterator<Lecturer> lecturerValIter = allLectuersIn.iterator();
            while(lecturerValIter.hasNext())
            {
                    Lecturer lect = lecturerValIter.next();
                strOfLecturers += lect.getLecturerName();
            }
        }
        return "Committee Details:\n" +
                "  Name         : " + CommitteeName + "\n" +
                "  Lecturers in the committee: " + strOfLecturers + "\n" +
                "  Committee Level : " + CommitteeDegreeLevel.name() + "\n" +
                "  Head of Committee Details   : " +"\n"
                +headOfCommittee.toString();
    }
    @Override
    public boolean equals(Object obj){
        if (this == obj) return true; // Same reference
        if (obj == null || getClass() != obj.getClass()) return false;
        Committee other = (Committee) obj;
        if (this.lecturers.size() != other.getLecturers().size()) {
            return false;
        }
        for(Lecturer lect : this.lecturers.values()) {
            if (!other.isLecturerInCommittee(lect)){
                return false;
            }
        }
        if (!this.headOfCommittee.equals(other.headOfCommittee)){
            return false;
        }
        return true;
    }
}