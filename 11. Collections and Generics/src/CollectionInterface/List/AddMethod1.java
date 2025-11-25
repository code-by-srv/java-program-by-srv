package CollectionInterface.List;

import java.util.ArrayList;
import java.util.List;

public class AddMethod1 {
    public static void main(String[] args) {
        List intList = new ArrayList();

        intList.add(1); //Add element in a sequence
        intList.add(2);
        intList.add(3);
        intList.add(1,5); //Can add an element at any specific position.

        System.out.println(intList);

        System.out.println(intList.get(0)); //print element at a specific position
        System.out.println(intList.get(1));
        System.out.println(intList.get(2));

        for (int i=0; i<intList.size();i++){
            System.out.print(intList.get(i)); //print all elements using 'for' loop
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