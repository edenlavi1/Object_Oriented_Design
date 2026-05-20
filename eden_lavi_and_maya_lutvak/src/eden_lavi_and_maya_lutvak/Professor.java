package eden_lavi_and_maya_lutvak;
//עדן לביא 216113621, מאיה לוטואק 328203112

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

public class Professor extends Doctor implements Serializable {
    private String TheCollegeProfessor;

    public Professor(String lecturerName, int lecturerId, DegreeLevel lecturerDegree, String degreeName, double lecturerWage, HashSet<String> essays, String theCollegeProfessor) {
        super(lecturerName,lecturerId,lecturerDegree,degreeName,lecturerWage,essays);
        this.TheCollegeProfessor=theCollegeProfessor;
    }
    public String getTheCollegeProfessor() {
        return TheCollegeProfessor;
    }
    public void setTheCollegeProfessor(String theCollegeProfessor) {
        this.TheCollegeProfessor = theCollegeProfessor;
    }
    @Override
    public String toString() {
        return super.toString()+"\n"+
                "  The college that gave the degree: "+getTheCollegeProfessor()+"\n";
    }
}
