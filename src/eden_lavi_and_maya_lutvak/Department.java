//עדן לביא 216113621, מאיה לוטואק 328203112
package eden_lavi_and_maya_lutvak;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeSet;

public class Department implements Serializable {
    private String departmentName;
    private int numberOfStudents;
    private HashMap<String,DepartmentMember> members;

    public Department(String departmentName, int numberOfStudents) {
        this.departmentName = departmentName;
        this.numberOfStudents = numberOfStudents;
        this.members = new HashMap<String,DepartmentMember>();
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

    public HashMap<String,DepartmentMember> getMembers() {
        return members;
    }

    public void setMembers(HashMap<String,DepartmentMember> members) {
        this.members = members;
    }

    public boolean addMember(DepartmentMember member) {
        if (member != null && !getMembers().containsKey(member.getName())) {
            HashMap<String,DepartmentMember> members1 = getMembers();
            members1.put(member.getName(),member);
            setMembers(members1);
            return true;
        }
        return false;
    }
    public double getAveregeWageOfMembers() {
        double sum = 0;
        for (DepartmentMember memb : this.members.values()) {
            if (memb != null) {
                sum += memb.getWage();
            }
        }
        if (!getMembers().isEmpty()) {
            return (sum/getMembers().size());
        }
        return 0;
    }
    public int countEssaysInDepartment() {
        int count=0;
        for (DepartmentMember memb : this.members.values()) {
            if (memb instanceof Researcher){
                count += ((Researcher )memb).getPublishedEssaysCount();
            }
        }
        return count;
    }
    public int countNumberMembers() {
        return getMembers().size();
    }
    @Override
    public String toString() {
        String strOfMembers = "";
        if (getMembers().isEmpty()) {
            strOfMembers = "has none";
        }
        else {
            TreeSet<DepartmentMember> allMembersInDept = new TreeSet<>(getMembers().values());
            Iterator<DepartmentMember> memberValIter = allMembersInDept.iterator();
            while(memberValIter.hasNext())
            {
                DepartmentMember memb = memberValIter.next();
                System.out.println(memb.getName());
            }
        }
        return "Department Details:\n" +
                "  Name         : " + departmentName + "\n" +
                "  Number of students : " + numberOfStudents + "\n" +
                "  Members in the Department: " + strOfMembers + "\n";
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Department other = (Department) obj;
        if (!departmentName.equals(other.getDepartmentName())) return false;
        if (numberOfStudents != other.getNumberOfStudents()) return false;
        boolean result=true;
        if (this.members.size() != other.getMembers().size()) {
            return false;
        }
        for (DepartmentMember memb : this.members.values()) {
            if (memb!=null &&!other.getMembers().containsKey(memb.getName()))
                result = false;
        }
        return result;
    }
}
