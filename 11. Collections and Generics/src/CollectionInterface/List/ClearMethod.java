package CollectionInterface.List;

import java.util.ArrayList;
import java.util.List;

public class ClearMethod {
    public static void main(String[] args) {
        List intList = new ArrayList();

        intList.add(1);
        intList.add(2);
        intList.add(3);

        intList.clear();

        System.out.println(intList);

        for (int i = 0; i < intList.size(); i++) {
            System.out.print(i);
        }
    }

}
