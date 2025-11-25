import java.util.Scanner;

class PalindromeNumber {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("Enter the string ");
         String myStrr = input.next();

         System.out.println("Your string is "+(isPalindrome(myStrr) ? "Palindrom" : "Not palindrome") );


     }
     public static boolean isPalindrome(String myStrr){
         if (myStrr.length() <=1){
             return true;
         }
         int lastPosition = myStrr.length() - 1;
         if (myStrr.charAt(0) != myStrr.charAt(lastPosition)){
             return false;
         }
         String newStr = myStrr.substring(1,lastPosition);
         return isPalindrome(newStr);
     }
}
