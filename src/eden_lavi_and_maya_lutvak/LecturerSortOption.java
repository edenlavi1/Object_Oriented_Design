//עדן לביא 216113621, מאיה לוטואק 328203112
package eden_lavi_and_maya_lutvak;

import java.util.Comparator;

public enum LecturerSortOption {
    BY_NAME((l1, l2) -> l1.getName().compareTo(l2.getName())),
    BY_ID((l1, l2) -> Integer.compare(l1.getLecturerId(), l2.getLecturerId())),
    BY_RANK((l1, l2) -> Integer.compare(l1.getDegreeLevel().getRank(), l2.getDegreeLevel().getRank())),
    BY_DEGREE_NAME((l1, l2) -> l1.getDegreeName().compareTo(l2.getDegreeName())),
    BY_WAGE((l1, l2) -> Double.compare(l1.getWage(), l2.getWage()));

    private final Comparator<Lecturer> comparator;

    LecturerSortOption(Comparator<Lecturer> comparator) {
        // הוספת תנאי הגיבוי שביקשתן בקוד: אם המדד שווה, ממיינים לפי השם
        this.comparator = comparator.thenComparing(l -> l.getName());
    }

    public Comparator<Lecturer> getComparator() {
        return this.comparator;
    }

    public static LecturerSortOption fromChoice(int choice){
        switch (choice) {
            case 1: return BY_NAME;
            case 2: return BY_ID;
            case 3: return BY_RANK;
            case 4: return BY_DEGREE_NAME;
            case 5: return BY_WAGE;
            default: return BY_NAME;
        }
    }
}