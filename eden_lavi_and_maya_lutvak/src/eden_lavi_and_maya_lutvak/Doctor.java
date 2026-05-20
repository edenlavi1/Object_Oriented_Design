package eden_lavi_and_maya_lutvak;
//עדן לביא 216113621, מאיה לוטואק 328203112

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

public class Doctor extends Lecturer implements Serializable {
    private HashSet<String> essays;
    public Doctor(String lecturerName,int lecturerId,DegreeLevel lecturerDegree,String degreeName,double lecturerWage,HashSet<String>essays)
    {
        super(lecturerName,lecturerId,lecturerDegree,degreeName,lecturerWage);
        this.essays=essays;
    }
    public HashSet<String> getEssays() {
        return essays;
    }
    public void setEssays(HashSet<String> essays) {
        this.essays = essays;
    }
    public int CountNumberOfEssays(){
        return getEssays().size();
    }
    public boolean IsEssayInLecturer(String essayName){
        return getEssays().contains(essayName);
    }
    @Override
    public String toString() {
        String essays="";
        if (getEssays().isEmpty()){
            essays="has none";
        }
        else {
            for (String essay : this.essays) {
                essays+=essay+",";
            }
        }
        return super.toString()+"\n"
                +"  Esaays: "+essays;


    }
}
