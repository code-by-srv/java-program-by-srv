package CollectionsClass;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class Reversing {
    public static void main(String[] args) {
        List<Integer> intList = new ArrayList<>();
        intList.add(4);
        intList.add(32);
        intList.add(-12);
        intList.add(-45);

        System.out.println(intList);

        Collections.sort(intList);
        System.out.println(intList);

        Collections.reverse(intList);
        System.out.println(intList);

    }


}