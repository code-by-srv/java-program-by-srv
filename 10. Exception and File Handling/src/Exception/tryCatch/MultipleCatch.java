package Exception.tryCatch;

import java.util.Scanner;

public class MultipleCatch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter 1st number");
        int num1 = input.nextInt();
        System.out.println("Enter 2nd number");
        int num2 = input.nextInt();

        try {
            int[] a = new int[5];
            a[6] = num1 / num2;
            System.out.println("Result is: " + a[6]);
        }catch (ArithmeticException excp) {
            System.out.printf("%s, enter a valid value",excp.getMessage());
        }catch (ArrayIndexOutOfBoundsException aiobe){
            System.out.println("Array index is out of bound");
        }
    }
}
/*
 If you think your 'try code block can throw' multiple exceptions, then to handle
 these exception you can write multiple catch block that handle different types
  of exception
 */