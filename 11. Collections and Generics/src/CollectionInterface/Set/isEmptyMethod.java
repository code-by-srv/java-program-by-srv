package CollectionInterface.Set;

import java.util.HashSet;
import java.util.Set;

public class isEmptyMethod {
    public static void main(String[] args) {
        Set<Integer> intColl = new HashSet<>();
       // intColl.add(3);

        System.out.println(intColl.isEmpty());
    }
}

/*
It returns boolean i.e. true or false.
 */