package CollectionInterface.List;

import java.util.ArrayList;
import java.util.List;

public class SetMethod {
    public static void main(String[] args) {
        List intList = new ArrayList();
        intList.add(1);
        intList.add(2);
        intList.add(3);

        intList.set(1,5); //Replace element at 1st position with 5

        System.out.println(intList);

        System.out.println(intList.get(1));

        for (int i = 0; i < intList.size(); i++) {
            System.out.print(intList.get(i));
        }
    }
}
/*
 set() method replace the element at a specific position with any desired element
 */