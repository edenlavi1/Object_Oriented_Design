//עדן לביא 216113621, מאיה לוטואק 328203112
package eden_lavi_and_maya_lutvak;

import java.io.Serializable;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeSet;

public class Committee implements Serializable {
    private String CommitteeName;
    private HashMap<String,CommitteeMember> members;
    private CommitteeMember headOfCommittee;
    private static int HOC_rank = 3; //head of committee minimum rank
    private DegreeLevel CommitteeDegreeLevel;

    protected Committee(String CommitteeName,CommitteeMember headOfCommittee,DegreeLevel committeeDegreeLevel) {
        this.CommitteeName = CommitteeName;
        this.members = new HashMap<String,CommitteeMember>();
        this.headOfCommittee = headOfCommittee;
        this.CommitteeDegreeLevel = committeeDegreeLevel;
    }
    public Committee(Committee committee) {
        this.CommitteeName = committee.CommitteeName+"-new";
        this.headOfCommittee = committee.headOfCommittee;
        this.members = new HashMap<String,CommitteeMember>();
        for(CommitteeMember member : committee.getMembers().values())
            addMember(member);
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
    public HashMap<String,CommitteeMember> getMembers() {
        return this.members;
    }
    public void setMembers(HashMap<String,CommitteeMember> members) {
        this.members = members;
    }
    public CommitteeMember getHeadOfCommittee() {
        return this.headOfCommittee;
    }
    public void setHeadOfCommittee(CommitteeMember headOfCommittee) {
        this.headOfCommittee = headOfCommittee;
    }

    public boolean addMember(CommitteeMember member) {
        if (member!=null) {
            if (!isMemberInCommittee(member) && member!=headOfCommittee) {
                HashMap<String,CommitteeMember> members1=getMembers();
                members1.put(member.getName(),member);
                setMembers(members1);
                return true;
            }
        }
        return false;
    }
    public boolean isMemberInCommittee(CommitteeMember member) {
        if (member ==null) {
            return false;
        }
        return  getMembers().containsKey(member.getName());
    }
    public boolean removeMember(CommitteeMember member) {
        if(isMemberInCommittee(member)){
            member.removeCommittee(this);
            HashMap<String,CommitteeMember> members1=getMembers();
            members1.remove(member.getName());
            setMembers(members1);
            return true;
        }
        return false;
    }
    public int HeadOfCommitteeRankCheck() {
        return HOC_rank;
    }
    public String toString() {
        String strOfMembers = "";
        if (getMembers().isEmpty()) {
            strOfMembers = "has none";
        }
        else {
            TreeSet<CommitteeMember> allMembersIn = new TreeSet<>(Comparator.comparing(CommitteeMember::getName));
            allMembersIn.addAll(getMembers().values());
            Iterator<CommitteeMember> memberValIter = allMembersIn.iterator();
            while(memberValIter.hasNext())
            {
                CommitteeMember memb = memberValIter.next();
                strOfMembers += memb.getName();
            }
        }
        return "Committee Details:\n" +
                "  Name         : " + CommitteeName + "\n" +
                "  Members in the committee: " + strOfMembers + "\n" +
                "  Committee Level : " + CommitteeDegreeLevel.name() + "\n" +
                "  Head of Committee Details   : " +"\n"
                +headOfCommittee.toString();
    }
    @Override
    public boolean equals(Object obj){
        if (this == obj) return true; // Same reference
        if (obj == null || getClass() != obj.getClass()) return false;
        Committee other = (Committee) obj;
        if (this.members.size() != other.getMembers().size()) {
            return false;
        }
        for(CommitteeMember memb : this.members.values()) {
            if (!other.isMemberInCommittee(memb)){
                return false;
            }
        }
        if (!this.headOfCommittee.equals(other.headOfCommittee)){
            return false;
        }
        return true;
    }
}