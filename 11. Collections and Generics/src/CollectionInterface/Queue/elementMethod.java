package CollectionInterface.Queue;

import java.util.LinkedList;
import java.util.Queue;

public class elementMethod {
    public static void main(String[] args) {
        Queue<Integer> intList = new LinkedList<>();

        intList.offer(1);
        intList.offer(2);
        intList.offer(3);

        System.out.println(intList.element());

    }
}
/*
 element() method retrieve but not remove the head of the queue. It throws
 exception if queue is empty.
 */