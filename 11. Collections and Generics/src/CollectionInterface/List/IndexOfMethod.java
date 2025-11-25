package CollectionInterface.List;

import java.util.ArrayList;
import java.util.List;

public class IndexOfMethod {
    public static void main(String[] args) {
        List strList = new ArrayList();

        strList.add("saurav");
        strList.add("kumar");
        strList.add("sharma");

        if (strList.contains("kumar")){
            System.out.println(strList.indexOf("kumar")); //tells the index of the element.
        }


    }
}
/*
 indexOf tells about index of the element and it returns integer.
 Indexing in Java strings starts from 0.
 If the character/substring is not found, it returns -1.
 */