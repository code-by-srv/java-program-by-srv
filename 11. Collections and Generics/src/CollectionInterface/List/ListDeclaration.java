package CollectionInterface.List;

import java.util.ArrayList;
import java.util.List;

public class ListDeclaration {
    public static void main(String[] args) {
        List<Integer> intlist = new ArrayList<>(); //Only integer can be added to this list

        intlist.add(1);
        intlist.add(2);
        intlist.add(3);

        for (int i = 0; i < intlist.size(); i++) {  //For loop
            System.out.print(intlist.get(i));
        }

        for (Integer list : intlist) {  //For-each loop
            System.out.print(list);
        }

    }
}
/*
 If you are giving data type of the list in generics<> or diamond operator
 then that list can only contain element of that data type only.
 But if you are not giving data type of your list then your list can contain the
 elements having different data type.
 For loop and For-each loop both can be used to print the element of the list.
 */