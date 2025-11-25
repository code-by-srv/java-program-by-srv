package program97;

public class TestEnum {
    public static void main(String[] args) {
        for (Day day : Day.values()) {  //day is just a loop variable holding a reference to one constant at a time.
            System.out.printf("%s : %s\n",day, day.getType());
        }
    }
}

/*
 Day.values() returns an array of all enum constants:

 In Enum, Instance methods are called on constants (day.getType()
 or Day.MONDAY.getType()).

 */