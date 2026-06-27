//עדן לביא 216113621, מאיה לוטואק 328203112
package eden_lavi_and_maya_lutvak;

import java.io.Serializable;
import java.util.Comparator;

public class LecturerEssaysCompare implements Comparator<Researcher>, Serializable  {
    public int compare(Researcher researcher1, Researcher researcher2){
        return Integer.compare(researcher1.getPublishedEssaysCount(),researcher2.getPublishedEssaysCount());
    }
}