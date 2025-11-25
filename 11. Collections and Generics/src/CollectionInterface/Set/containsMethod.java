package CollectionInterface.Set;

import java.util.HashSet;
import java.util.Set;

public class containsMethod {
    public static void main(String[] args) {
        Set<Integer> intColl = new HashSet<>();
        intColl.add(4);
        intColl.add(7);
        intColl.add(9);

        System.out.println(intColl.contains(4));
        System.out.println(intColl.contains(8));

    }
}
/*
 Since Set interface does not support index based accessed so we have to check
 element presence in the set by directly by the name in contains() method.
 It returns boolean i.e. true or false.
 */