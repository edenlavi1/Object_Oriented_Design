//עדן לביא 216113621, מאיה לוטואק 328203112
package eden_lavi_and_maya_lutvak;

public interface CommitteeMember {
    String getName();
    DegreeLevel getDegreeLevel();
    void removeCommittee(Committee committee);
    boolean addCommittee(Committee committee);
}
