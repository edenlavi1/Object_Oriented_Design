//עדן לביא 216113621, מאיה לוטואק 328203112
package eden_lavi_and_maya_lutvak;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Iterator;

public class Doctor extends Lecturer implements Serializable, Researcher {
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
    @Override
    public int getPublishedEssaysCount() {
        return this.essays.size();
    }
    public boolean isEssayInLecturer(String essayName){
        return getEssays().contains(essayName);
    }
    @Override
    public String toString() {
        String essays="";
        if (getEssays().isEmpty()){
            essays="has none";
        }
        else {
            Iterator<String> valueIterator = getEssays().iterator();
            while(valueIterator.hasNext())
            {
                String ess = valueIterator.next();
                essays+=ess+",";
            }
        }
        return super.toString()+"\n"
                +"  Esaays: "+essays;
    }
}