import java.util.Scanner;

class GuessingGame {
    int random;

    GuessingGame(){   /*no argument is passed, cause we are not taking input
                        from the user but computer is generating a random number */
        random =  (int) Math.ceil(Math.random()*100);
    }

     /**
      *
      * @param guessNumber is taken from the user.
      * @return
      *  0 - if the guessNumber is correct
      *  -ve - if guessNumber is lower
      *  +ve - if guessNumber is higher
      */
    int guess(int guessNumber){
        return guessNumber - random;
    }

     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         GuessingGame game = new GuessingGame();
         System.out.println("Guess the number between 1 to 100 ");


         int guess;
         int result;

         do {
             guess = input.nextInt();
             result = game.guess(guess);

             if (result==0){
                 System.out.println("Your guess is correct");
             }
             else if (result>0){
                 System.out.println("Guess a lower number");
             }
             else{
                 System.out.println("Guess a higher number");
             }

         }
         while (result != 0);


     }


}
