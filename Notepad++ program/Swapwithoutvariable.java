//wap to swap two numbers without using any variables.

import java.util.Scanner;

public class Swapwithoutvariable {

     public static void main(String[] args) {
	 
	 Scanner sc = new Scanner(System.in);
	 
	 System.out.println("Enter First Number ");
	 int num1 = sc.nextInt();
	
     System.out.println("Enter Second Number ");
     int num2 = sc.nextInt();
	 
	
	 
	 num1 = num1 + num2;
	 num2 = num1 - num2;
	 num1 = num1 - num2;
	 
	 System.out.println("Value of first number after swapping is " + num1 );
	 System.out.println("Value of second number after swapping is " + num2 );
	 
	 
	 

	 
	 
	 
	 
	 
	 }
}