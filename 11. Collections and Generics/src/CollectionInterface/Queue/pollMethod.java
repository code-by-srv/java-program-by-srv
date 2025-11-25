package CollectionInterface.Queue;

import java.util.LinkedList;
import java.util.Queue;

public class pollMethod {
    public static void main(String[] args) {
        Queue<Integer> intList = new LinkedList<>();

        intList.offer(1);
        intList.offer(2);
        intList.offer(3);
        intList.offer(4);

        intList.poll();

        for (Integer queue : intList) {
            System.out.printf("%d ",queue);
        }
    }
}
/*
 poll() method retrieve and remove the head of the queue and it returns
 null if the que is empty.
 */