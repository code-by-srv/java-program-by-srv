package Stream.reduce;

import java.util.List;

public class MaxInList {
    public static void main(String[] args) {
        List<Integer> intList = List.of(4,8,12,6,3,21);

        int max = intList.stream()   //Converts the list into a Stream of integers.
                         .reduce(Integer.MIN_VALUE,(a, b) -> a > b ? a :b);
        System.out.println(max);
    }
}
/*
 intList.stream() → Converts the list into a Stream of integers.

 reduce(identity, accumulator):
   Identity = Integer.MIN_VALUE (a starting value so the reduction always has
   a valid comparison base).
   Accumulator = (a, b) -> a > b ? a : b → For each pair of numbers, it keeps
   the larger one.
 */