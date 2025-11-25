import java.util.Scanner;

class Calculator {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("Enter the first number ");
         int num1 = input.nextInt();
         System.out.println("Enter the Second number");
         int num2 = input.nextInt();
         System.out.println("Enter the mathematical operator");
         String opr = input.next();
         Calculator obj = new Calculator();
         int result = obj.calculator(num1,num2,opr);
         System.out.println("Result is "+result);

     }
      int calculator(int a,int b,String opr){
         int output = switch (opr){
             case "+" -> a + b;
             case "-" -> a - b;
             case "*" -> a * b;
             case "/" -> a / b;
             default -> -1;
         };
         return output;

     }
}
