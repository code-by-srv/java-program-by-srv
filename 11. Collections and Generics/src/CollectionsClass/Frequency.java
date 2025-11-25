package CollectionsClass;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Frequency {
    public static void main(String[] args) {
        List<String> strList = Arrays.asList("Ram","Tom","Ram","Ram","som");
        System.out.println(strList);

        System.out.println( frequency(strList));

    }
    public static int frequency(List<String> stringList){
        return Collections.frequency(stringList,"Ram");
    }
}
