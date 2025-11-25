package program97;

public enum Day {
    MONDAY(true),
    TUESDAY(true),
    WEDNESDAY(true),
    THURSDAY(true),
    FRIDAY(true),
    SATURDAY(false),
    SUNDAY(false);

    private final boolean isWeekdays;

    Day(boolean isWeekdays) {
        this.isWeekdays = isWeekdays;
    }

    public String getType(){    //getType() is an instance method.
        return isWeekdays ? "Weekday" : "Weekend";
    }
}
/*
 you’ve to use a semicolon (;) after the last constant because you’re
 declaring extra fields (Weekdays), a constructor, and a method.
 */