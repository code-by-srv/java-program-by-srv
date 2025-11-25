package Exception.Finally;

import java.util.Scanner;

public class Finally {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the 1st number");
        int num1 = input.nextInt();
        System.out.println("Enter 2nd number");
        int num2 = input.nextInt();

        try {
            int[] arr = new int[4];
            arr[4] = num2/num2;

            System.out.println("Rsult is: "+arr[4]);
        }catch (ArithmeticException excp){
            System.out.println("don't divide by zero");
        }catch (Throwable th){
            System.out.println("General exception");
            throw th;
        }finally {
            System.out.println("I am in finally");
        }
    }
}
/*
 Finally code block always runs whether your exception is thrown or caught in the
 try-catch block.
 Before printing exception trace(exception stack) finally code clock will run first.
 */