package Lambda;

import java.util.function.BinaryOperator;

public class Multiplication {
    public static void main(String[] args) {

//        int mult = (a, b) -> a * b; //Incorrect approach
//        System.out.println(mult);

        // Lambda stored inside a functional interface reference
        BinaryOperator<Integer> mult = (a, b) -> a * b;  // Lambda can be stored in variable
        // Call the lambda using apply()
        System.out.println(mult.apply(5, 3)); // Output: 15

    }
}

/*
 In Java, a lambda expression cannot be directly assigned to a primitive type
 like int, string,chr etc. A lambda must be assigned to a functional interface
 (an interface with exactly one abstract method).
 Lambda is implementation of functional interfaces so we can store
 lambda in functional interfaces reference.
 BinaryOperator<Integer> is a built-in functional interface representing a
 function (T, T) -> T. To execute the lambda, use mult.apply(x, y).
 */