import java.util.Scanner;

class Prime {
  public static void main(String[] args) {
   Scanner input = new Scanner(System.in);
   System.out.println("Enter a number");
   int num = input.nextInt();
   boolean prime = isPrime(num);
   if(prime) {
    System.out.println("your number is prime");
   }
   else {
    System.out.println("your number is not prime");
   }
  }
  public static boolean isPrime(int num1) {
   int i = 2;
   while (i<=num1-1) {
    if(num1 % i == 0) {
     return false;
    }
    i++;
   }
   return true;

  }
}
