package LectureNote.Constants;


public class EnumConstants {
    public enum Day {
        SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY
    }
}

    class EnumExample {
        public static void main(String[] args) {
            EnumConstants.Day today = EnumConstants.Day.MONDAY;
            System.out.println("Today is: " + today);
        }

}
