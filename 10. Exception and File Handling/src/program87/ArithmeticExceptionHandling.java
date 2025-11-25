package program87;

import java.util.Scanner;

public class ArithmeticExceptionHandling {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter 1st number");
        int num1 = input.nextInt();
        System.out.println("Enter 2nd number");
        int num2 = input.nextInt();

        try {
            int result = num1/num2;
            System.out.println("Result is:"+result);
        }catch (ArithmeticException ae){
            if (ae.getMessage().equals("/ by zero")){
            System.out.println("Divided by zero occurred");
            }
            else{
                throw ae;
            }
        }catch (Exception e){
            System.out.println("General exception");
        }finally {
            System.out.println("Finally");
        }
    }
}
