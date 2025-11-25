package Exception.Throw;

import java.util.Scanner;

public class ExceptionStack {
    public static void main(String[] args) {
        a();

    }
    private static void a(){
        b();
    }

    private static void b(){
        c();
    }
    private static void c(){
         d();
    }
    private static void d(){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter 1st number");
        int num1 = input.nextInt();
        System.out.println("Enter 2nd number");
        int num2= input.nextInt();

        try {
            int[] arr = new int[4];
            arr[6] = 8;
            int result = num1/num2;
            System.out.println(arr[6]+"Result is: "+result);
        }catch(ArithmeticException excp){
            System.out.println("Dont divide by zero");
        }catch (Throwable th){
            System.out.println("General exception");

            throw th;
        }

    }
}
/*
This is how we trace the exception, means how exception is flowing as method
is being called one after another.
 */