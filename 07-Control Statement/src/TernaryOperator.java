import java.util.Scanner;

class TernaryOperator {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("Enter the first Number");
         int num1 = input.nextInt();
         System.out.println("Enter the second Number");
         int num2 = input.nextInt();

         int graterNumber = num1>num2 ? num1:num2;
         System.out.println("Greater number is "+ graterNumber);
     }
}
