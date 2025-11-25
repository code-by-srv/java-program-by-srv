package program96;

public class TestEnum {
    public static void main(String[] args) {
        System.out.println(Day.MONDAY); //You can individually print all constants.
        System.out.println(Day.TUESDAY);
        System.out.println(Day.WEDNESDAY);
        System.out.println(Day.THURSDAY);
        System.out.println(Day.FRIDAY);
        System.out.println(Day.SATURDAY);
        System.out.println(Day.SUNDAY);

        for (Day day : Day.values()) { // Day.values().for
            System.out.println(day);
        }
    }
}
/*
 You can individually print all the constants using dot operator.
 ex- System.out.println(EnumName.constant).
 Or you can use for-each loop to print all the constants declared in the enum.
 ex- Day.values().for

 */