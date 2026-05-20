package eden_lavi_and_maya_lutvak;
//עדן לביא 216113621, מאיה לוטואק 328203112

import java.io.Serializable;
import java.util.Comparator;

public class DepartmentCompareByLecturers implements Comparator<Department>, Serializable {
    public int compare(Department d1, Department d2) {
        int d1Lecturers=d1.CountNumberLecturer();
        int d2Lecturers=d2.CountNumberLecturer();
        if (d1Lecturers>d2Lecturers){
            return 1;
        }
        else if (d1Lecturers<d2Lecturers){
            return -1;
        }
        return 0;
    }
}
