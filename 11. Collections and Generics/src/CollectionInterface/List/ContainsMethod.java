package CollectionInterface.List;

import java.util.ArrayList;
import java.util.List;

public class ContainsMethod {
    public static void main(String[] args) {
        List strList = new ArrayList();

        strList.add("Saurav");
        strList.add("Kumar");
        strList.add("Sharma");

        if (strList.contains("Sharma")){
            System.out.println("List contains this element");
        }
    }
}
