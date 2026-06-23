//עדן לביא 216113621, מאיה לוטואק 328203112
package eden_lavi_and_maya_lutvak;

import java.io.Serializable;
import java.util.Comparator;

public class LecturerEssaysCompare implements Comparator<Lecturer>, Serializable {
    public int compare(Lecturer lecturer1, Lecturer lecturer2){
        return Integer.compare(lecturer1.getPublishedEssaysCount(),lecturer2.getPublishedEssaysCount());
    }
}