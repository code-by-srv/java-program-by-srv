import java.util.Scanner;

class AbsoluteValue {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("Enter your number");
         int num = input.nextInt();
         AbsoluteValue abs = new AbsoluteValue();
         int absolute = abs.calculateAbs(num);
         System.out.println("Absolute value of entered number is: "+absolute);


     }
     public int calculateAbs(int num){
         int result = num > 0 ? num : -num;
         return result;
     }
}
