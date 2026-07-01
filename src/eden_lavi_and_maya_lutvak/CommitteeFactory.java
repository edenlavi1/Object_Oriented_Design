package eden_lavi_and_maya_lutvak;

public class CommitteeFactory {
    public static Committee createCommittee(String committeeName, CommitteeMember head, DegreeLevel degreeLevel)  {
        Committee committee = new Committee(committeeName, head, degreeLevel);
        return committee;
    }
}