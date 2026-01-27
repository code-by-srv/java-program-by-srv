import java.util.Scanner;

class Recursion {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("Enter the number");
         int num = input.nextInt();

         long result = recursion(num);
         System.out.println("Factorial of the number is "+result);


     }
     public static long recursion(int num){
         if (num == 1){
             return 1;
         }
         long fact = num*recursion(num-1);
         return fact;

     }
}
