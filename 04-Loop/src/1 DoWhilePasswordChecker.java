import java.util.Scanner;

class PasswordChecker {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         String password;
         do {
             System.out.println("Enter your password");
             password = input.next();
         }
         while (!isValidPassword(password));
             System.out.println("Thanks for Entering valid password");


     }
     public static boolean isValidPassword(String password){
         boolean length = password.length()>6;
         return length;

     }
}
