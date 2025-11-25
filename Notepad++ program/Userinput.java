import java.util.Scanner;

public class Userinput
{
   public static void main(String[] args)
   {
      
       Scanner input = new Scanner(System.in);
	   System.out.println("Enter your Age ");
	   int age = input.nextInt();
	   input.nextLine();
       
       
	   System.out.println("Enter your Name ");
       String name = input.nextLine(); 	  
       System.out.println("Your Name is " + name);   
       System.out.println("My age is " + age);
   }
}
