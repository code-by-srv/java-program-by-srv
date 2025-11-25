package CollectionInterface.Queue;

import java.util.LinkedList;
import java.util.Queue;

public class addMethod {
    public static void main(String[] args) {
        Queue<Integer> intList = new LinkedList<>();

        intList.add(1);
        intList.add(2);
        intList.add(3);

        for (Integer list : intList) {
            System.out.printf("%d ",list);
        }
    }
}
/*
 both add() and offer() methods are used to insert an element into the queue.
 add() method throw exception if element cannot be added.
 */