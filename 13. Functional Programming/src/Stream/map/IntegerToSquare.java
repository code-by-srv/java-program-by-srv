package Stream.map;

import java.util.List;
import java.util.stream.Collectors;

public class IntegerToSquare {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);

        List<Integer> squares = numbers.stream()  // create a stream
                .map(n -> n * n)  // mapping operation
                .collect(Collectors.toList());  // collect back to list

        System.out.println(squares);  // Output: [1, 4, 9, 16, 25]
    }
}
/*
  Here we cannot store the result into single integer(int squares)
  because here we are getting a list of the integers(collect(Collectors.toList())
   returns a List<Integer>, not a single int.) so stores it in an integer
  list as above.
 */