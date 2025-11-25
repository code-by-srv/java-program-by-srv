import java.util.Scanner;

class OddEven {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("Enter your number");
         int num = input.nextInt();

         OddEven evenOdd = new OddEven();
         String result = evenOdd.calculatemin(num);
         System.out.println("your number is "+result);

     }
      String calculatemin(int num){

         String result = num % 2== 0?"even" :"odd";
         return result;

     }


}
