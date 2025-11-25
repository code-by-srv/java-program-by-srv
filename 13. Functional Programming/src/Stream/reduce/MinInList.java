package Stream.reduce;

import java.util.List;

public class MinInList {
    public static void main(String[] args) {
        List<Integer> intList = List.of(3,7,9,32,56,43);

        int min = intList.stream()
                         . reduce(Integer.MAX_VALUE,(a, b) -> a < b ? a : b);

        System.out.println(min);
    }
}
