package eden_lavi_and_maya_lutvak;
//עדן לביא 216113621, מאיה לוטואק 328203112

import java.io.Serializable;
import java.util.Comparator;

public class DepartmentCompareByEssays implements Comparator<Department>, Serializable {
    public int compare(Department d1, Department d2) {
        int d1Essays=d1.CountEssaysInDepartment();
        int d2Essays=d2.CountEssaysInDepartment();
        if (d1Essays>d2Essays){
            return 1;
        }
        else if (d1Essays<d2Essays){
            return -1;
        }
        return 0;
    }
}
