import java.util.Scanner;

class WhileExitOnExit {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);

         while (true){
             System.out.println("Enter your command");
             String command = input.nextLine();
             if (command.equals("exit")){
                 break;
             }
         }
         System.out.println("You have successfully exited");
     }
}
