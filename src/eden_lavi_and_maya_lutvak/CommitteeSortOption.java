//עדן לביא 216113621, מאיה לוטואק 328203112
package eden_lavi_and_maya_lutvak;

import java.util.Comparator;

public enum CommitteeSortOption {
    BY_NAME((c1, c2) -> c1.getCommitteeName().compareTo(c2.getCommitteeName())),
    BY_HEAD_NAME((c1, c2) -> c1.getHeadOfCommittee().getName().compareTo(c2.getHeadOfCommittee().getName())),
    BY_RANK((c1, c2) -> Integer.compare(c1.getCommitteeDegreeLevel().getRank(), c2.getCommitteeDegreeLevel().getRank()));

    private final Comparator<Committee> comparator;

    CommitteeSortOption(Comparator<Committee> comparator) {
        // תנאי הגיבוי שלכן מהקוד המקורי: אם המדד שווה, ממיינים לפי שם הועדה
        this.comparator = comparator.thenComparing(c -> c.getCommitteeName());
    }

    public Comparator<Committee> getComparator() {
        return this.comparator;
    }

    public static CommitteeSortOption fromChoice(int choice){
        switch (choice) {
            case 1: return BY_NAME;
            case 2: return BY_HEAD_NAME;
            case 3: return BY_RANK;
            default: return BY_NAME;
        }
    }
}