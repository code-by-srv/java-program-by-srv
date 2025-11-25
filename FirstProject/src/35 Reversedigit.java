import java.util.Scanner;

class Reversedigit {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("Enter a number");
         int num = input.nextInt();
         int digit = reverse(num);
         System.out.println("Number after reversing the digit is: " + digit);
     }
     public static int reverse(int num1) {

         int sum = 0;
         while (num1>0)  {
             int rem = num1 % 10;
             sum = sum*10 + rem;
             num1 = num1/10;

         }
         return sum;

    }
}
