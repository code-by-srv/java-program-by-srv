import java.util.function.BinaryOperator;

class LambdaMultiplication {
     public static void main(String[] args) {

         BinaryOperator<Integer> mult = (a, b) -> a * b;
         int result = mult.apply(5,6);
         System.out.println(result);

     }
}
/*
 In Java, a lambda expression cannot be directly assigned to a primitive type
 like int. A lambda must be assigned to a functional interface (an interface
 with exactly one abstract method).
 Lambda is implementation of functional interfaces so we can store
 lambda in functional interfaces reference.
 BinaryOperator<Integer> is a built-in functional interface representing a
 function (T, T) -> T. To execute the lambda, use mult.apply(x, y).
 */
