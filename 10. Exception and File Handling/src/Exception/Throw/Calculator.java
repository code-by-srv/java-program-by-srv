package Exception.Throw;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter 1st number");
        int num1 = input.nextInt();
        System.out.println("Enter your second number");
        int num2 = input.nextInt();

        try {
            int[] arr = new int[5];
            int result = num1/num2;
            System.out.println(arr[6]+"Result is:"+result);
        }catch (ArithmeticException excp){
            System.out.println("Enter a valid value");
        }catch (Throwable th){
            System.out.println("General Exception");

            throw th;  // Here we are rethrowing the object 'th' to the calling method
        }
    }
}
/*
 If we don't want to handle the exception thrown at us then we can throw this
 exception further to the calling method
 */