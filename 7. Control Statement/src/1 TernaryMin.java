import java.util.Scanner;

class MinValue {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("Enter the first number");
         int num1 = input.nextInt();
         System.out.println("Enter the second number");
         int num2 = input.nextInt();
         MinValue min = new MinValue();
         int minimum = min.calculateMin(num1,num2);

         System.out.print("Minimum number is: "+minimum);
     }
      int calculateMin(int num1, int num2){
         int min = num1 < num2 ? num1 : num2;
         return min;
     }
}
