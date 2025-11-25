import java.util.Scanner;

class Lcm1 {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("Enter first number");
         int num1 = input.nextInt();
         System.out.println("Enter second number");
         int num2 = input.nextInt();
         int lcm = isLcm(num1, num2);
         System.out.println("LCM is: "+ lcm);
     }
     public static int isLcm(int first,int second) {
         int val = isBigger(first,second);

         int mult = first*second;
         while (val <=mult) {
             if(val % first == 0 && val % second == 0) {
                 return val;

             }
             val++;
         }
         return 0;


     }
     public static int isBigger(int a, int b) {

         if(a>b) {
             return a;
         }
         else {
             return b;
         }
     }
}
