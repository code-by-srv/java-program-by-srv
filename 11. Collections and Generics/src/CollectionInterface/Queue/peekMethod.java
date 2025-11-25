package CollectionInterface.Queue;

import java.util.LinkedList;
import java.util.Queue;

public class peekMethod {
    public static void main(String[] args) {
        Queue<Integer> intList = new LinkedList<>();

        intList.offer(1);
        intList.offer(2);
        intList.offer(3);

        System.out.println(intList.peek());
    }
}
/*
 peek() method retrieve but not remove the head of the queue. It returns
 null if queue is empty.
 */