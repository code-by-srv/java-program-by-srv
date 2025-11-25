package CollectionInterface.List;

import java.util.ArrayList;
import java.util.List;

public class AddMethod2 {
    public static void main(String[] args) {
        List strList = new ArrayList();
        strList.add("srv");
        strList.add("Kumar");
        strList.add(1,"Saurav"); //Can add at any specific position.

        System.out.println(strList);

        System.out.println(strList.get(2)); //print element at a specific position

        for (int i = 0; i<strList.size();i++ ){
        System.out.print(strList.get(i));   // print all elements using 'for' loop
        }
    }
}
/*
 For declaration of list, first make object of the ArrayList Class. As the
 Arraylist class is child of List class so we can write List in place of ArrayList.
 Using add() method we can add elements in a sequence, but if we have to add certain
 element at a specific position then, we pass indexNumber & element in the
 argument of the add() method.
 get(index) method returns the element at the specified position, so using this
 we can print element at any specified position. Or we can print all the stored
 element using for loop.
 */