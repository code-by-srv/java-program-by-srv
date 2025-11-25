package CollectionsClass;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Sorting {
    public static void main(String[] args) {
        List<Integer> intList = new ArrayList<>();
        intList.add(1);
        intList.add(41);
        intList.add(34);
        intList.add(-32);

        System.out.println(intList);

        Collections.sort(intList);
        System.out.println(intList);

    }
}

