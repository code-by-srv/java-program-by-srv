import java.util.Scanner;

class Sumofdigit {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("Enter your number");
         int num = input.nextInt();
         int Odd = isSumofDigit(num);
         System.out.println("Sum of digit is: " + Odd);
     }
     public static int isSumofDigit(int num1) {
         int sum = 0;
         while (num1>0) {

             sum = sum + num1 % 10;
             num1 = num1/10;

         }
         return sum;



     }
}
