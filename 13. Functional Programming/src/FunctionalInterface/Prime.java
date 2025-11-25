package FunctionalInterface;

@FunctionalInterface

public interface Prime {
    boolean isPrime(int num);  // Abstract method

}
/*
 A functional interface in Java is an interface that contains exactly one
 abstract method.
 It can have multiple default or static methods, but only one abstract method.
 Functional interfaces are the foundation of lambda expressions and method
 references in Java.
 @FunctionalInterface annotation is optional to write it is just to advice to
 the compiler that it is a functional interface.
 */