package CollectionInterface.Set;

import java.util.HashSet;
import java.util.Set;

public class removeMethod {
    public static void main(String[] args) {
        Set<String> name = new HashSet<>();
        name.add("saurav");
        name.add("kumar");
        name.add("sharma");

        name.remove("kumar");
        System.out.println(name.remove("circle"));

        for (String str : name) {
            System.out.printf("%s ",str);
        }
    }
}
/*
 As Set does not follow any definite order so it does not support indexing based
 access . It returns boolean i.e. true or false.
 For removing an element using remove() method, we pass name of the element we
 want remove as argument of the remove() method.
 */