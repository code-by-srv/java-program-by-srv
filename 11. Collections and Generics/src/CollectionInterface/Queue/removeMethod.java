package CollectionInterface.Queue;

import java.util.LinkedList;
import java.util.Queue;

public class removeMethod {
    public static void main(String[] args) {
        Queue<Integer> intList = new LinkedList<>();

        intList.add(1);
        intList.offer(2);
        intList.offer(3);
        intList.offer(4);

        intList.remove();


        for (Integer list : intList) {
            System.out.print(list);
        }
    }
}
/*
 remove() method is used to remove head of the queue, and it throws exception if
 queue is empty.
 Using remove() method we can remove head of the queue. remove() method can also
 be used to remove a specific element from the queue, for that you have to pass
 element in remove() method as argument, and it will remove that particular element.
 */