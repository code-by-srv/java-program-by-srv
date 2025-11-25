package CollectionInterface.List;

import java.util.ArrayList;
import java.util.List;

public class RemoveMethod {
    public static void main(String[] args) {
        List strList = new ArrayList();

        strList.add("Saurav");
        strList.add("Kumar");
        strList.add("Sharma");

        strList.remove(1);

        System.out.println(strList);

        System.out.println(strList.get(1));

        for (int i = 0; i < strList.size(); i++) {
            System.out.print(strList.get(i));
        }
    }
}
/*
 Earlier "kumar" was at 1st position but when we remove 1st position element
 from the list then the 2nd position element(i.e. Sharma) moved to vacant 1st
 position.
 */