package Stream.reduce;

import java.util.List;
import java.util.function.BinaryOperator;

public class ReduceSumList {
    public static void main(String[] args) {
        List<Integer> intList = List.of(3,5,2,8,9);

      int sum =  intList.stream()
                .reduce(0,(new BinaryOperator<Integer>() {
                    @Override
                    public Integer apply(Integer integer, Integer integer2) {
                        return integer+integer2;
                    }
                }));
        System.out.println(sum);

        //it can be written using lambda expression.

        int summation = intList.stream()
                .reduce(0,(a, b) -> a+b);  // Lambda can be passed as the argument
        System.out.println(summation);
    }
}
/*
 Lambda can't be used independently,you can return the lambda directly,
 or you can pass lambda as the argument of the method, or you can store lambda
 in a variable(but variable must be of functional interfaces).
 */