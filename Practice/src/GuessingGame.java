import java.util.Scanner;

class GuessingGame {
    int random;

     public GuessingGame() {
         random = (int) Math.ceil(Math.random()*100);
     }
     int guess(int guessnumber){
         return guessnumber - random;
     }
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         GuessingGame ggs = new GuessingGame();

         int result;
         int guess;

         System.out.println("Guess a number between 1 to 100 ");
         do {
             guess = input.nextInt();
             result =ggs.guess(guess);
             if (result == 0){
                 System.out.println("Your guess is right");
             }
             else if (result > 0){
                 System.out.println("Guess a lower value");
             }
             else {
                 System.out.println("Guess a higher value");
             }
         }
         while (result != 0);

     }
 }
