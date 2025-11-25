import java.util.Scanner;

class Fibonacci {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("enter the number up to which you want to print fibonacci series");
         int num1 =  input.nextInt();
         isFibonacci(num1);
     }
     public static void isFibonacci(int num) {
         if (num<0) return;
         System.out.print("0" + " ");
         if (num==0) return;
         System.out.print("1" + " ");

         int first=0, second=1;
         while (first+second<=num) {
           int third = first + second;
             System.out.print(third + " ");
             first = second;
             second =third;
         }


     }

}

/* we have already printed 0 and 1, now we are just printing third in a loop in a single line
   only the third value is changing as sum of first and second.*/