package CollectionInterface.Set;

import java.util.HashSet;
import java.util.Set;

public class addMethod {
    public static void main(String[] args) {
        Set<String> name = new HashSet<>();

        System.out.println(name.add("saurav"));
        System.out.println(name.add("kumar"));
        System.out.println(name.add("sharma"));
        System.out.println(name.size()); //Size before adding duplicate element

        System.out.println(name.add("kumar"));
        System.out.println(name.size()); //Size after adding duplicate element

        for (String str : name) {
            System.out.printf("%s ",str);
        }
    }
}
/*
 add() method of Set interface returns boolean i.e. true or false.
 Set interface does not allow duplication or repetition of element, and
 it also does not guarantee to maintain any specific order of element.
 If you try to add any existing element then add() method will throw false.
 */