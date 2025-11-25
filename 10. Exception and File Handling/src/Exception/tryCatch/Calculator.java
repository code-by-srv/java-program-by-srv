package Exception.tryCatch;

import java.util.Scanner;

//Example of Single catch block

public class Calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a first number");
        int num1 = input.nextInt();
        System.out.println("Enter the second number");
        int num2 = input.nextInt();

        try{
            int result = num1/num2;
            System.out.println("Result is: "+result);
        }catch (ArithmeticException excp) {
            System.out.println(excp.getMessage());
            System.out.println("Dont divide by zero");
        }
    }
}