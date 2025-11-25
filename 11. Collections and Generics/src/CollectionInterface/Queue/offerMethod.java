package CollectionInterface.Queue;

import java.util.LinkedList;
import java.util.Queue;

public class offerMethod {
    public static void main(String[] args) {
        Queue<Integer> intList = new LinkedList<>();

        intList.offer(1);
        intList.offer(2);
        intList.offer(3);

        for (Integer queue : intList) {
            System.out.printf("%d ",queue);
        }
    }
}
