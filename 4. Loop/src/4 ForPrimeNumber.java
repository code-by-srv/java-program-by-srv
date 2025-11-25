import java.util.Scanner;

class ForPrimeNumber {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("Enter your number");
         int num = input.nextInt();
         ForPrimeNumber prime = new ForPrimeNumber();
         System.out.println("Your number is "+ (prime.isPrime(num)?"prime":"Not Prime"));
     }
     boolean isPrime(int num){
         for (int i=2; i<num;i++){
             if (num % i== 0){
                 return false;
             }
         }
         return true;
     }
}
