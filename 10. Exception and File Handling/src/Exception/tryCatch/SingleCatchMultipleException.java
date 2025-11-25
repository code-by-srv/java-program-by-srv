package Exception.tryCatch;

import java.util.Scanner;

public class SingleCatchMultipleException {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter 1st number");
        int num1 = input.nextInt();
        System.out.println("Enter 2nd number");
        int num2 = input.nextInt();

        try{
            int[] a = new int[5];
            a[4] = 6;
            a[3] = 8;
            int result = num1/num2;
            System.out.printf(a[6]+"%d is the result",result);
        }catch (ArithmeticException | ArrayIndexOutOfBoundsException excep){
            System.out.println("his is a simple exception"+ excep.getMessage());
        }
    }
}
